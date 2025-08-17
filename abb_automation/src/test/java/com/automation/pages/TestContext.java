package com.automation.pages;

import com.automation.config.PageProvider;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Test context class for managing page objects and browser resources. This
 * class provides a centralized way to access the Playwright Page instance and
 * share data between step definitions.
 * 
 * IMPROVED: Singleton pattern with thread safety for consistent data sharing
 */
public class TestContext {
	private static final Logger logger = LogManager.getLogger(TestContext.class);
	private static final ThreadLocal<TestContext> instance = new ThreadLocal<>();
	private final Page page;
	private final PageProvider pageProvider;
	public String workspaceName;

	// Data sharing map for step definitions - using ConcurrentHashMap for thread
	// safety
	private final Map<String, Object> sharedData = new ConcurrentHashMap<>();

	/**
	 * Public constructor for PicoContainer dependency injection. This constructor
	 * is used by PicoContainer but maintains singleton behavior per thread.
	 * 
	 * @param pageProvider The page provider instance
	 */
	public TestContext(PageProvider pageProvider) {
		// Check if an instance already exists for this thread
		TestContext existingInstance = instance.get();
		if (existingInstance != null) {
			// Return the existing instance's data but keep the new page provider
			this.pageProvider = pageProvider;
			this.page = pageProvider.get();
			// Copy shared data from existing instance
			this.sharedData.putAll(existingInstance.sharedData);
			logger.info("Reusing existing TestContext instance for thread: {}", Thread.currentThread().getId());
		} else {
			// Create new instance
			this.pageProvider = pageProvider;
			this.page = pageProvider.get();
			instance.set(this);
			logger.info("Created new TestContext instance for thread: {}", Thread.currentThread().getId());
		}
	}

	/**
	 * Factory method for PicoContainer dependency injection. This method creates or
	 * returns the existing TestContext instance.
	 * 
	 * @param pageProvider The page provider instance
	 * @return The TestContext instance for the current thread
	 */
	public static TestContext createInstance(PageProvider pageProvider) {
		return getInstance(pageProvider);
	}

	/**
	 * Get or create the TestContext instance for the current thread. This ensures
	 * singleton behavior per thread.
	 * 
	 * @param pageProvider The page provider instance
	 * @return The TestContext instance for the current thread
	 */
	public static TestContext getInstance(PageProvider pageProvider) {
		TestContext context = instance.get();
		if (context == null) {
			context = new TestContext(pageProvider);
			instance.set(context);
			logger.info("Created new TestContext instance for thread: {}", Thread.currentThread().getId());
		}
		return context;
	}

	/**
	 * Get the current TestContext instance for the current thread.
	 * 
	 * @return The TestContext instance for the current thread
	 */
	public static TestContext getCurrentInstance() {
		TestContext context = instance.get();
		if (context == null) {
			logger.warn("No TestContext instance found for thread: {}. Creating new instance.",
					Thread.currentThread().getId());
			PageProvider pageProvider = new PageProvider();
			context = new TestContext(pageProvider);
			instance.set(context);
		}
		return context;
	}

	/**
	 * Gets the current Playwright Page instance.
	 * 
	 * @return The Page instance
	 */
	public Page getPage() {
		return page;
	}

	/**
	 * Store a value that can be shared between step definitions
	 * 
	 * @param key   The key to store the value under
	 * @param value The value to store
	 */
	public void setSharedData(String key, Object value) {
		logger.info("Storing shared data with key: {} and value: {} in thread: {}", key, value,
				Thread.currentThread().getId());
		sharedData.put(key, value);
	}

	/**
	 * Retrieve a shared value from step definitions
	 * 
	 * @param key The key to retrieve the value for
	 * @return The stored value, or null if not found
	 */
	public Object getSharedData(String key) {
		Object value = sharedData.get(key);
		logger.info("Retrieved shared data with key: {} and value: {} from thread: {}", key, value,
				Thread.currentThread().getId());
		return value;
	}

	/**
	 * Retrieve a shared value with type casting
	 * 
	 * @param key   The key to retrieve the value for
	 * @param clazz The class to cast the value to
	 * @return The stored value cast to the specified type, or null if not found
	 */
	@SuppressWarnings("unchecked")
	public <T> T getSharedData(String key, Class<T> clazz) {
		Object value = sharedData.get(key);
		if (value != null && clazz.isInstance(value)) {
			logger.info("Retrieved shared data with key: {} and value: {} of type {} from thread: {}", key, value,
					clazz.getSimpleName(), Thread.currentThread().getId());
			return (T) value;
		}
		logger.warn("No shared data found for key: {} or value is not of type {} in thread: {}", key,
				clazz.getSimpleName(), Thread.currentThread().getId());
		return null;
	}

	/**
	 * Clear all shared data
	 */
	public void clearSharedData() {
		logger.info("Clearing all shared data for thread: {}", Thread.currentThread().getId());
		sharedData.clear();
	}

	/**
	 * Remove a specific shared data entry
	 * 
	 * @param key The key to remove
	 */
	public void removeSharedData(String key) {
		logger.info("Removing shared data with key: {} from thread: {}", key, Thread.currentThread().getId());
		sharedData.remove(key);
	}

	/**
	 * Check if a key exists in shared data
	 * 
	 * @param key The key to check
	 * @return true if the key exists, false otherwise
	 */
	public boolean hasSharedData(String key) {
		boolean exists = sharedData.containsKey(key);
		logger.info("Checking shared data key: {} exists: {} in thread: {}", key, exists,
				Thread.currentThread().getId());
		return exists;
	}

	/**
	 * Get all shared data keys for debugging
	 * 
	 * @return Set of all shared data keys
	 */
	public java.util.Set<String> getAllSharedDataKeys() {
		return sharedData.keySet();
	}

	/**
	 * Debug method to print current TestContext state Useful for troubleshooting
	 * data sharing issues
	 */
	public void debugTestContextState() {
		logger.info("=== TestContext Debug Information ===");
		logger.info("Thread ID: {}", Thread.currentThread().getId());
		logger.info("TestContext instance: {}", this);
		logger.info("Page instance: {}", page);
		logger.info("PageProvider instance: {}", pageProvider);
		logger.info("Shared data keys: {}", getAllSharedDataKeys());
		logger.info("Shared data size: {}", sharedData.size());
		logger.info("ThreadLocal instance: {}", instance.get());
		logger.info("=== End TestContext Debug Information ===");
	}

	/**
	 * Cleanup method for test resources. Ensures proper browser closure and
	 * resource cleanup.
	 */
	public void cleanup() {
		try {
			logger.info("Cleaning up TestContext resources for thread: {}", Thread.currentThread().getId());

			// Clear shared data
			clearSharedData();

			// Close browser using BrowserManager
			BrowserManager.closeBrowser();
			logger.info("Browser closed via TestContext cleanup");

			// Also close via PageProvider for additional cleanup
			if (pageProvider != null) {
				pageProvider.close();
				logger.info("PageProvider closed via TestContext cleanup");
			}

			// Remove the thread-local instance
			instance.remove();
			logger.info("TestContext instance removed for thread: {}", Thread.currentThread().getId());

		} catch (Exception e) {
			logger.error("Error during TestContext cleanup", e);
		}
	}

	/**
	 * Reset the TestContext instance for the current thread. Useful for test
	 * isolation.
	 */
	public static void reset() {
		TestContext context = instance.get();
		if (context != null) {
			context.cleanup();
		}
		instance.remove();
		logger.info("TestContext reset for thread: {}", Thread.currentThread().getId());
	}
}

package com.automation.pages;

import com.automation.config.PageProvider;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

/**
 * Test context class for managing page objects and browser resources.
 * This class provides a centralized way to access the Playwright Page instance
 * and share data between step definitions.
 */
public class TestContext {
	private static final Logger logger = LogManager.getLogger(TestContext.class);
	private final Page page;
	private final PageProvider pageProvider;
	
	// Data sharing map for step definitions
	private final Map<String, Object> sharedData = new HashMap<>();

	/**
	 * Constructor for dependency injection.
	 * PicoContainer will inject the PageProvider instance.
	 * 
	 * @param pageProvider The page provider instance
	 */
	public TestContext(PageProvider pageProvider) {
		this.pageProvider = pageProvider;
		this.page = pageProvider.get();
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
	 * @param key The key to store the value under
	 * @param value The value to store
	 */
	public void setSharedData(String key, Object value) {
		logger.info("Storing shared data with key: {} and value: {}", key, value);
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
		logger.info("Retrieved shared data with key: {} and value: {}", key, value);
		return value;
	}

	/**
	 * Retrieve a shared value with type casting
	 * 
	 * @param key The key to retrieve the value for
	 * @param clazz The class to cast the value to
	 * @return The stored value cast to the specified type, or null if not found
	 */
	@SuppressWarnings("unchecked")
	public <T> T getSharedData(String key, Class<T> clazz) {
		Object value = sharedData.get(key);
		if (value != null && clazz.isInstance(value)) {
			logger.info("Retrieved shared data with key: {} and value: {} of type {}", key, value, clazz.getSimpleName());
			return (T) value;
		}
		logger.warn("No shared data found for key: {} or value is not of type {}", key, clazz.getSimpleName());
		return null;
	}

	/**
	 * Clear all shared data
	 */
	public void clearSharedData() {
		logger.info("Clearing all shared data");
		sharedData.clear();
	}

	/**
	 * Remove a specific shared data entry
	 * 
	 * @param key The key to remove
	 */
	public void removeSharedData(String key) {
		logger.info("Removing shared data with key: {}", key);
		sharedData.remove(key);
	}

	/**
	 * Check if a key exists in shared data
	 * 
	 * @param key The key to check
	 * @return true if the key exists, false otherwise
	 */
	public boolean hasSharedData(String key) {
		return sharedData.containsKey(key);
	}

	/**
	 * Cleanup method for test resources.
	 * Ensures proper browser closure and resource cleanup.
	 */
	public void cleanup() {
		try {
			logger.info("Cleaning up TestContext resources");
			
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
			
		} catch (Exception e) {
			logger.error("Error during TestContext cleanup", e);
		}
	}
}

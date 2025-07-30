package com.automation.utils;

import com.automation.pages.TestContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class for managing TestContext instances and data sharing.
 * Provides helper methods to ensure consistent TestContext usage across the framework.
 */
public class TestContextManager {
    private static final Logger logger = LogManager.getLogger(TestContextManager.class);

    /**
     * Get the current TestContext instance for the current thread.
     * 
     * @return The TestContext instance for the current thread
     */
    public static TestContext getCurrentContext() {
        return TestContext.getCurrentInstance();
    }

    /**
     * Store a value in the current TestContext's shared data.
     * 
     * @param key The key to store the value under
     * @param value The value to store
     */
    public static void setSharedData(String key, Object value) {
        TestContext context = getCurrentContext();
        if (context != null) {
            context.setSharedData(key, value);
            logger.info("Stored shared data: {} = {} in thread: {}", key, value, Thread.currentThread().getId());
        } else {
            logger.error("Cannot store shared data: TestContext is null");
        }
    }

    /**
     * Retrieve a value from the current TestContext's shared data.
     * 
     * @param key The key to retrieve the value for
     * @return The stored value, or null if not found
     */
    public static Object getSharedData(String key) {
        TestContext context = getCurrentContext();
        if (context != null) {
            Object value = context.getSharedData(key);
            logger.info("Retrieved shared data: {} = {} from thread: {}", key, value, Thread.currentThread().getId());
            return value;
        } else {
            logger.error("Cannot retrieve shared data: TestContext is null");
            return null;
        }
    }

    /**
     * Retrieve a value with type casting from the current TestContext's shared data.
     * 
     * @param key The key to retrieve the value for
     * @param clazz The class to cast the value to
     * @return The stored value cast to the specified type, or null if not found
     */
    public static <T> T getSharedData(String key, Class<T> clazz) {
        TestContext context = getCurrentContext();
        if (context != null) {
            T value = context.getSharedData(key, clazz);
            logger.info("Retrieved shared data: {} = {} of type {} from thread: {}", 
                key, value, clazz.getSimpleName(), Thread.currentThread().getId());
            return value;
        } else {
            logger.error("Cannot retrieve shared data: TestContext is null");
            return null;
        }
    }

    /**
     * Check if a key exists in the current TestContext's shared data.
     * 
     * @param key The key to check
     * @return true if the key exists, false otherwise
     */
    public static boolean hasSharedData(String key) {
        TestContext context = getCurrentContext();
        if (context != null) {
            return context.hasSharedData(key);
        } else {
            logger.error("Cannot check shared data: TestContext is null");
            return false;
        }
    }

    /**
     * Remove a specific shared data entry from the current TestContext.
     * 
     * @param key The key to remove
     */
    public static void removeSharedData(String key) {
        TestContext context = getCurrentContext();
        if (context != null) {
            context.removeSharedData(key);
            logger.info("Removed shared data: {} from thread: {}", key, Thread.currentThread().getId());
        } else {
            logger.error("Cannot remove shared data: TestContext is null");
        }
    }

    /**
     * Clear all shared data from the current TestContext.
     */
    public static void clearSharedData() {
        TestContext context = getCurrentContext();
        if (context != null) {
            context.clearSharedData();
            logger.info("Cleared all shared data for thread: {}", Thread.currentThread().getId());
        } else {
            logger.error("Cannot clear shared data: TestContext is null");
        }
    }

    /**
     * Get all shared data keys from the current TestContext for debugging.
     * 
     * @return Set of all shared data keys
     */
    public static java.util.Set<String> getAllSharedDataKeys() {
        TestContext context = getCurrentContext();
        if (context != null) {
            return context.getAllSharedDataKeys();
        } else {
            logger.error("Cannot get shared data keys: TestContext is null");
            return java.util.Collections.emptySet();
        }
    }

    /**
     * Reset the TestContext for the current thread.
     * Useful for test isolation.
     */
    public static void reset() {
        TestContext.reset();
        logger.info("TestContext reset for thread: {}", Thread.currentThread().getId());
    }

    /**
     * Validate that TestContext is properly initialized and accessible.
     * 
     * @return true if TestContext is properly initialized, false otherwise
     */
    public static boolean isTestContextValid() {
        try {
            TestContext context = getCurrentContext();
            return context != null && context.getPage() != null;
        } catch (Exception e) {
            logger.error("TestContext validation failed", e);
            return false;
        }
    }
} 
package com.automation.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Centralized retry configuration for the automation framework
 * Provides consistent retry settings across all components
 */
public class RetryConfig {
    private static final Logger logger = LoggerFactory.getLogger(RetryConfig.class);
    
    // Retry configuration constants
    public static final int MAX_RETRY_COUNT = 2;
    public static final int RETRY_DELAY_MS = 1000;
    public static final boolean ENABLE_RETRY = true;
    public static final boolean LOG_RETRY_ATTEMPTS = true;
    public static final boolean LOG_FAILURE_DETAILS = true;
    
    // Retry behavior configuration
    public static final boolean RETRY_ON_ASSERTION_ERRORS = true;
    public static final boolean RETRY_ON_TIMEOUT_ERRORS = true;
    public static final boolean RETRY_ON_UI_ELEMENT_NOT_FOUND = true;
    public static final boolean RETRY_ON_NETWORK_ERRORS = true;
    public static final boolean RETRY_ON_NAVIGATION_ERRORS = true;
    
    // UI-specific retry settings
    public static final int UI_ELEMENT_TIMEOUT_MS = 15000;
    public static final int NAVIGATION_TIMEOUT_MS = 10000;
    public static final int CLICK_RETRY_COUNT = 3;
    public static final int VISIBILITY_RETRY_COUNT = 2;
    
    // Error patterns that should trigger retry
    public static final String[] RETRYABLE_ERROR_PATTERNS = {
        "Failed to navigate to",
        "element not found",
        "Element not visible",
        "Timeout waiting for",
        "Network error",
        "Connection refused",
        "Element not clickable",
        "Stale element reference",
        "No such element",
        "Element not interactable",
        "AI Admin menu",
        "side menu",
        "navigation failed"
    };
    
    // Error patterns that should NOT trigger retry (permanent failures)
    public static final String[] NON_RETRYABLE_ERROR_PATTERNS = {
        "Invalid credentials",
        "Authentication failed",
        "Permission denied",
        "Feature not available",
        "License expired",
        "Account suspended"
    };
    
    /**
     * Gets the maximum retry count for test scenarios
     * @return maximum retry count
     */
    public static int getMaxRetryCount() {
        return MAX_RETRY_COUNT;
    }
    
    /**
     * Gets the retry delay in milliseconds
     * @return retry delay in ms
     */
    public static int getRetryDelayMs() {
        return RETRY_DELAY_MS;
    }
    
    /**
     * Checks if retry is enabled globally
     * @return true if retry is enabled
     */
    public static boolean isRetryEnabled() {
        return ENABLE_RETRY;
    }
    
    /**
     * Checks if logging of retry attempts is enabled
     * @return true if retry logging is enabled
     */
    public static boolean isRetryLoggingEnabled() {
        return LOG_RETRY_ATTEMPTS;
    }
    
    /**
     * Checks if detailed failure logging is enabled
     * @return true if detailed failure logging is enabled
     */
    public static boolean isFailureLoggingEnabled() {
        return LOG_FAILURE_DETAILS;
    }
    
    /**
     * Determines if an error should trigger a retry based on error message
     * @param errorMessage the error message to check
     * @return true if the error should trigger a retry
     */
    public static boolean shouldRetryOnError(String errorMessage) {
        if (errorMessage == null) {
            return false;
        }
        
        String lowerCaseMessage = errorMessage.toLowerCase();
        
        // Check for non-retryable errors first
        for (String pattern : NON_RETRYABLE_ERROR_PATTERNS) {
            if (lowerCaseMessage.contains(pattern.toLowerCase())) {
                logger.debug("❌ Non-retryable error detected: {}", pattern);
                return false;
            }
        }
        
        // Check for retryable errors
        for (String pattern : RETRYABLE_ERROR_PATTERNS) {
            if (lowerCaseMessage.contains(pattern.toLowerCase())) {
                logger.debug("🔄 Retryable error detected: {}", pattern);
                return true;
            }
        }
        
        // Default behavior: retry on unknown errors
        logger.debug("🔄 Unknown error type, defaulting to retry: {}", errorMessage);
        return true;
    }
    
    /**
     * Gets the timeout for UI element operations
     * @return timeout in milliseconds
     */
    public static int getUiElementTimeoutMs() {
        return UI_ELEMENT_TIMEOUT_MS;
    }
    
    /**
     * Gets the timeout for navigation operations
     * @return timeout in milliseconds
     */
    public static int getNavigationTimeoutMs() {
        return NAVIGATION_TIMEOUT_MS;
    }
    
    /**
     * Gets the number of retries for click operations
     * @return click retry count
     */
    public static int getClickRetryCount() {
        return CLICK_RETRY_COUNT;
    }
    
    /**
     * Gets the number of retries for visibility checks
     * @return visibility retry count
     */
    public static int getVisibilityRetryCount() {
        return VISIBILITY_RETRY_COUNT;
    }
    
    /**
     * Logs retry configuration for debugging
     */
    public static void logRetryConfiguration() {
        logger.info("🔄 Retry Configuration:");
        logger.info("   Max Retry Count: {}", MAX_RETRY_COUNT);
        logger.info("   Retry Delay: {}ms", RETRY_DELAY_MS);
        logger.info("   Retry Enabled: {}", ENABLE_RETRY);
        logger.info("   UI Element Timeout: {}ms", UI_ELEMENT_TIMEOUT_MS);
        logger.info("   Navigation Timeout: {}ms", NAVIGATION_TIMEOUT_MS);
        logger.info("   Click Retry Count: {}", CLICK_RETRY_COUNT);
        logger.info("   Visibility Retry Count: {}", VISIBILITY_RETRY_COUNT);
    }
} 
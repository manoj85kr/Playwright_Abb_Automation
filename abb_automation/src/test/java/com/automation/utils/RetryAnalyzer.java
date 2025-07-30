package com.automation.utils;

import com.automation.config.RetryConfig;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Retry analyzer for failed test scenarios
 * Provides automatic retry mechanism for failed Cucumber scenarios
 * Works in coordination with CucumberRetryHooks
 * Uses centralized RetryConfig for consistent behavior
 */
public class RetryAnalyzer implements IRetryAnalyzer {
    private static final Logger logger = LoggerFactory.getLogger(RetryAnalyzer.class);
    
    // Thread-safe retry counters for each test method
    private static final ConcurrentHashMap<String, AtomicInteger> retryCounters = new ConcurrentHashMap<>();

    /**
     * Determines if a test should be retried based on the test result
     * @param result the test result to analyze
     * @return true if the test should be retried
     */
    @Override
    public boolean retry(ITestResult result) {
        logger.info("🔄 RetryAnalyzer.retry() called for test: {}", result.getName());
        
        if (!RetryConfig.isRetryEnabled()) {
            logger.debug("🔄 Retry is disabled globally");
            return false;
        }
        
        // For Cucumber scenarios, use the actual scenario name instead of method name
        String testName = getActualTestName(result);
        logger.info("🔄 Using test name: {} for retry analysis", testName);
        
        AtomicInteger retryCount = retryCounters.computeIfAbsent(testName, k -> new AtomicInteger(0));
        int currentRetryCount = retryCount.get();
        
        logger.info("🔄 Current retry count for {}: {}", testName, currentRetryCount);
        
        if (currentRetryCount >= RetryConfig.getMaxRetryCount()) {
            logger.info("❌ Max retry count ({}) reached for test: {}", RetryConfig.getMaxRetryCount(), testName);
            return false;
        }
        
        // Get the exception that caused the failure
        Throwable throwable = result.getThrowable();
        if (throwable == null) {
            logger.debug("🔄 No exception found for test: {}", testName);
            return false;
        }
        
        String errorMessage = throwable.getMessage();
        String errorClassName = throwable.getClass().getSimpleName();
        
        logger.info("🔄 Error message: {}", errorMessage);
        logger.info("🔄 Error class: {}", errorClassName);
        
        // Check if this error should trigger a retry
        boolean shouldRetry = RetryConfig.shouldRetryOnError(errorMessage);
        
        logger.info("🔄 Should retry: {} for error: {}", shouldRetry, errorMessage);
        
        if (shouldRetry) {
            currentRetryCount = retryCount.incrementAndGet();
            logger.info("🔄 Retry attempt {}/{} for test: {} - Error: {} ({})", 
                currentRetryCount, RetryConfig.getMaxRetryCount() + 1, testName, errorMessage, errorClassName);
            
            // Log specific retry reasons
            if (errorMessage != null) {
                if (errorMessage.contains("Failed to navigate to")) {
                    logger.info("🔄 Retrying due to navigation failure: {}", errorMessage);
                } else if (errorMessage.contains("element not found") || errorMessage.contains("Element not visible")) {
                    logger.info("🔄 Retrying due to UI element not found: {}", errorMessage);
                } else if (errorMessage.contains("timeout") || errorMessage.contains("Timeout")) {
                    logger.info("🔄 Retrying due to timeout: {}", errorMessage);
                } else if (errorMessage.contains("network") || errorMessage.contains("connection")) {
                    logger.info("🔄 Retrying due to network issue: {}", errorMessage);
                } else {
                    logger.info("🔄 Retrying due to general error: {}", errorMessage);
                }
            }
            
            // Add delay before retry
            try {
                logger.info("🔄 Waiting {}ms before retry", RetryConfig.getRetryDelayMs());
                Thread.sleep(RetryConfig.getRetryDelayMs());
            } catch (InterruptedException e) {
                logger.warn("⚠️ Interrupted while waiting for retry delay");
                Thread.currentThread().interrupt();
            }
            
            return true;
        } else {
            logger.info("❌ Test will not be retried - Non-retryable error: {} ({})", errorMessage, errorClassName);
            return false;
        }
    }
    
    /**
     * Log detailed error information for debugging
     */
    private void logDetailedErrorInfo(Throwable error) {
        if (error.getStackTrace() != null && error.getStackTrace().length > 0) {
            logger.warn("Failure stack trace: {}", error.getStackTrace()[0]);
        }
        
        // Log cause if available
        if (error.getCause() != null) {
            logger.warn("Failure cause: {}", error.getCause().getMessage());
        }
    }
    
    /**
     * Get a unique key for the test method
     * Enhanced to handle Cucumber scenarios better
     */
    private String getTestKey(ITestResult result) {
        String className = result.getTestClass().getName();
        String methodName = result.getMethod().getMethodName();
        String testName = result.getName();
        
        // For Cucumber scenarios, use the scenario name as key
        if (testName != null && !testName.equals(methodName)) {
            return className + "." + testName;
        }
        
        return className + "." + methodName;
    }
    
    /**
     * Get the actual test name for Cucumber scenarios
     * For Cucumber, the actual scenario name is in the test result parameters
     */
    private String getActualTestName(ITestResult result) {
        // For Cucumber scenarios, the actual scenario name is passed as a parameter
        Object[] parameters = result.getParameters();
        if (parameters != null && parameters.length > 0) {
            // The first parameter is usually the scenario name for Cucumber
            String scenarioName = parameters[0].toString();
            if (scenarioName != null && !scenarioName.isEmpty()) {
                return scenarioName;
            }
        }
        
        // Fallback to the test name
        return result.getName();
    }
    
    /**
     * Reset retry counters (useful for cleanup)
     */
    public static void resetRetryCounters() {
        retryCounters.clear();
        logger.info("🔄 RetryAnalyzer: Retry counters reset");
    }
    
    /**
     * Get current retry count for a test
     */
    public static int getCurrentRetryCount(String testKey) {
        AtomicInteger counter = retryCounters.get(testKey);
        return counter != null ? counter.get() : 0;
    }
    
    /**
     * Get maximum retry count
     */
    public static int getMaxRetryCount() {
        return RetryConfig.getMaxRetryCount();
    }
    
    /**
     * Check if a test has been retried
     */
    public static boolean hasBeenRetried(String testKey) {
        return getCurrentRetryCount(testKey) > 0;
    }
    
    /**
     * Get retry statistics
     */
    public static String getRetryStatistics() {
        StringBuilder stats = new StringBuilder();
        stats.append("=== RETRY ANALYZER STATISTICS ===\n");
        stats.append("Total tests with retry counters: ").append(retryCounters.size()).append("\n");
        
        long totalRetries = retryCounters.values().stream()
            .mapToInt(AtomicInteger::get)
            .sum();
        stats.append("Total retry attempts: ").append(totalRetries).append("\n");
        
        if (!retryCounters.isEmpty()) {
            stats.append("Tests with retry attempts:\n");
            retryCounters.forEach((key, counter) -> {
                stats.append("  - ").append(key).append(": ").append(counter.get()).append(" attempts\n");
            });
        }
        
        stats.append("==================================");
        return stats.toString();
    }
    
    /**
     * Initialize retry configuration
     */
    public static void initializeRetryConfig() {
        RetryConfig.logRetryConfiguration();
        logger.info("RetryAnalyzer initialized with configuration");
    }
} 
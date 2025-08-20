package com.automation.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Cucumber Retry Hooks
 * Implements retry mechanism for Cucumber scenarios
 * Works in conjunction with TestNG's RetryAnalyzer
 */
public class CucumberRetryHooks {
    private static final Logger logger = LoggerFactory.getLogger(CucumberRetryHooks.class);
    private static final int maxRetryCount = 0;
    
    // Thread-safe retry counters for each scenario
    private static final ConcurrentHashMap<String, AtomicInteger> scenarioRetryCounters = new ConcurrentHashMap<>();
    
    @Before
    public void beforeScenario(Scenario scenario) {
        String scenarioKey = getScenarioKey(scenario);
        AtomicInteger retryCounter = scenarioRetryCounters.computeIfAbsent(scenarioKey, k -> new AtomicInteger(0));
        int currentRetryCount = retryCounter.get();
        
        if (currentRetryCount > 0) {
            logger.info("🔄 Retrying scenario: {} (Attempt {}/{})", 
                       scenario.getName(), currentRetryCount + 1, maxRetryCount + 1);
        } else {
            logger.info("🚀 Starting scenario: {}", scenario.getName());
        }
    }
    
    @After
    public void afterScenario(Scenario scenario) {
        String scenarioKey = getScenarioKey(scenario);
        AtomicInteger retryCounter = scenarioRetryCounters.get(scenarioKey);
        
        if (scenario.isFailed() && retryCounter != null) {
            int currentRetryCount = retryCounter.get();
            
            if (currentRetryCount < maxRetryCount) {
                retryCounter.incrementAndGet();
                logger.warn("❌ Scenario failed, will retry: {} (Attempt {}/{})", 
                           scenario.getName(), currentRetryCount + 1, maxRetryCount + 1);
                
                // Log the failure reason for debugging
                if (scenario.getStatus() != null) {
                    logger.warn("Failure status: {}", scenario.getStatus());
                }
                
                // Don't throw exception - let TestNG handle the retry
                // The RetryAnalyzer will handle the actual retry logic
                
            } else {
                logger.error("❌ Scenario: {} has reached maximum retry attempts ({})", 
                           scenario.getName(), maxRetryCount);
                // Clean up retry counter for this scenario
                scenarioRetryCounters.remove(scenarioKey);
            }
        } else if (scenario.isFailed()) {
            logger.warn("❌ Scenario failed but no retry counter found: {}", scenario.getName());
        } else {
            // Scenario passed, clean up retry counter
            scenarioRetryCounters.remove(scenarioKey);
            logger.info("✅ Scenario passed: {}", scenario.getName());
        }
    }
    
    /**
     * Get a unique key for the scenario
     */
    private String getScenarioKey(Scenario scenario) {
        return scenario.getId() + "_" + scenario.getName();
    }
    
    /**
     * Reset retry counters (useful for cleanup)
     */
    public static void resetRetryCounters() {
        scenarioRetryCounters.clear();
        logger.info("🔄 Cucumber retry counters reset");
    }
    
    /**
     * Get current retry count for a scenario
     */
    public static int getCurrentRetryCount(String scenarioKey) {
        AtomicInteger counter = scenarioRetryCounters.get(scenarioKey);
        return counter != null ? counter.get() : 0;
    }
    
    /**
     * Get maximum retry count
     */
    public static int getMaxRetryCount() {
        return maxRetryCount;
    }
    
    /**
     * Check if a scenario has been retried
     */
    public static boolean hasBeenRetried(String scenarioKey) {
        return getCurrentRetryCount(scenarioKey) > 0;
    }
} 
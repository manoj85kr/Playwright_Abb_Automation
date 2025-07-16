package com.automation.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Comprehensive retry management utility for Cucumber scenarios
 * Provides functionality to track, manage, and rerun failed scenarios
 */
public class RetryManager {
    private static final Logger logger = LoggerFactory.getLogger(RetryManager.class);
    private static final String FAILED_SCENARIOS_FILE = "target/failed_scenarios.txt";
    private static final String RERUN_REPORT_FILE = "target/rerun-report.txt";
    
    private static final Set<String> failedScenarios = new HashSet<>();
    private static final Map<String, Integer> retryAttempts = new HashMap<>();
    
    /**
     * Add a failed scenario to the retry list
     */
    public static void addFailedScenario(String scenarioName) {
        failedScenarios.add(scenarioName);
        logger.info("Added failed scenario to retry list: {}", scenarioName);
    }
    
    /**
     * Get all failed scenarios
     */
    public static Set<String> getFailedScenarios() {
        return new HashSet<>(failedScenarios);
    }
    
    /**
     * Check if a scenario has failed
     */
    public static boolean isScenarioFailed(String scenarioName) {
        return failedScenarios.contains(scenarioName);
    }
    
    /**
     * Get the number of failed scenarios
     */
    public static int getFailedScenarioCount() {
        return failedScenarios.size();
    }
    
    /**
     * Clear all failed scenarios
     */
    public static void clearFailedScenarios() {
        failedScenarios.clear();
        retryAttempts.clear();
        logger.info("Cleared all failed scenarios and retry attempts");
    }
    
    /**
     * Write failed scenarios to file
     */
    public static void writeFailedScenariosToFile() {
        if (failedScenarios.isEmpty()) {
            logger.info("No failed scenarios to write to file");
            return;
        }
        
        try {
            // Ensure target directory exists
            Files.createDirectories(Paths.get("target"));
            
            // Write failed scenarios to file
            try (PrintWriter writer = new PrintWriter(new FileWriter(FAILED_SCENARIOS_FILE))) {
                for (String scenario : failedScenarios) {
                    writer.println(scenario);
                }
            }
            
            logger.info("Written {} failed scenarios to {}", failedScenarios.size(), FAILED_SCENARIOS_FILE);
            
        } catch (IOException e) {
            logger.error("Failed to write failed scenarios to file: {}", e.getMessage());
        }
    }
    
    /**
     * Read failed scenarios from file
     */
    public static List<String> readFailedScenariosFromFile() {
        List<String> scenarios = new ArrayList<>();
        
        try {
            if (!Files.exists(Paths.get(FAILED_SCENARIOS_FILE))) {
                logger.info("Failed scenarios file not found: {}", FAILED_SCENARIOS_FILE);
                return scenarios;
            }
            
            scenarios = Files.readAllLines(Paths.get(FAILED_SCENARIOS_FILE))
                .stream()
                .filter(line -> !line.trim().isEmpty())
                .collect(Collectors.toList());
                
            logger.info("Read {} failed scenarios from file", scenarios.size());
            
        } catch (IOException e) {
            logger.error("Failed to read failed scenarios from file: {}", e.getMessage());
        }
        
        return scenarios;
    }
    
    /**
     * Check if failed scenarios file exists and has content
     */
    public static boolean hasFailedScenariosFile() {
        try {
            return Files.exists(Paths.get(FAILED_SCENARIOS_FILE)) && 
                   Files.size(Paths.get(FAILED_SCENARIOS_FILE)) > 0;
        } catch (IOException e) {
            logger.error("Error checking failed scenarios file: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Get retry attempt count for a scenario
     */
    public static int getRetryAttemptCount(String scenarioName) {
        return retryAttempts.getOrDefault(scenarioName, 0);
    }
    
    /**
     * Increment retry attempt count for a scenario
     */
    public static void incrementRetryAttempt(String scenarioName) {
        int currentAttempts = retryAttempts.getOrDefault(scenarioName, 0);
        retryAttempts.put(scenarioName, currentAttempts + 1);
        logger.info("Incremented retry attempt for {}: {}", scenarioName, currentAttempts + 1);
    }
    
    /**
     * Check if scenario has reached max retry attempts
     */
    public static boolean hasReachedMaxRetries(String scenarioName) {
        int maxRetries = RetryAnalyzer.getMaxRetryCount();
        int currentAttempts = getRetryAttemptCount(scenarioName);
        return currentAttempts >= maxRetries;
    }
    
    /**
     * Generate retry report
     */
    public static void generateRetryReport() {
        try {
            Files.createDirectories(Paths.get("target"));
            
            try (PrintWriter writer = new PrintWriter(new FileWriter(RERUN_REPORT_FILE))) {
                writer.println("=== RETRY REPORT ===");
                writer.println("Generated: " + new Date());
                writer.println();
                
                writer.println("Failed Scenarios: " + failedScenarios.size());
                for (String scenario : failedScenarios) {
                    int attempts = getRetryAttemptCount(scenario);
                    writer.println("- " + scenario + " (Retry attempts: " + attempts + ")");
                }
                
                writer.println();
                writer.println("Retry Statistics:");
                writer.println("- Total failed scenarios: " + failedScenarios.size());
                writer.println("- Scenarios with retry attempts: " + retryAttempts.size());
                
                long scenariosWithRetries = retryAttempts.values().stream()
                    .mapToInt(Integer::intValue)
                    .sum();
                writer.println("- Total retry attempts: " + scenariosWithRetries);
            }
            
            logger.info("Generated retry report: {}", RERUN_REPORT_FILE);
            
        } catch (IOException e) {
            logger.error("Failed to generate retry report: {}", e.getMessage());
        }
    }
    
    /**
     * Print retry statistics to console
     */
    public static void printRetryStatistics() {
        logger.info("=== RETRY STATISTICS ===");
        logger.info("Failed scenarios: {}", failedScenarios.size());
        logger.info("Scenarios with retry attempts: {}", retryAttempts.size());
        
        if (!failedScenarios.isEmpty()) {
            logger.info("Failed scenarios:");
            for (String scenario : failedScenarios) {
                int attempts = getRetryAttemptCount(scenario);
                logger.info("  - {} (Retry attempts: {})", scenario, attempts);
            }
        }
        
        long totalRetries = retryAttempts.values().stream()
            .mapToInt(Integer::intValue)
            .sum();
        logger.info("Total retry attempts: {}", totalRetries);
        logger.info("========================");
    }
    
    /**
     * Clean up retry files
     */
    public static void cleanupRetryFiles() {
        try {
            Files.deleteIfExists(Paths.get(FAILED_SCENARIOS_FILE));
            Files.deleteIfExists(Paths.get(RERUN_REPORT_FILE));
            logger.info("Cleaned up retry files");
        } catch (IOException e) {
            logger.error("Failed to cleanup retry files: {}", e.getMessage());
        }
    }
} 
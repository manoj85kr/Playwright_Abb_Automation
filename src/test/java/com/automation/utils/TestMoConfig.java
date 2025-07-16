package com.automation.utils;

import com.automation.config.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TestMo Configuration Utility
 * Handles TestMo cookie configuration and setup
 */
public class TestMoConfig {
    private static final Logger logger = LoggerFactory.getLogger(TestMoConfig.class);
    private static Configuration config = Configuration.getInstance();
    
    /**
     * Initialize TestMo configuration with cookies from properties
     */
    public static void initializeTestMo() {
        try {
            String cookies = config.getProperty("testmo.cookies");
            if (cookies != null && !cookies.trim().isEmpty()) {
                // Set system property for TestMo cookies
                System.setProperty("testmo.cookies", cookies);
                
                // Also set the cookie property that TestMo utility expects
                System.setProperty("com.testMo.TestMo.cookie", cookies);
                
                logger.info("TestMo cookies configured successfully");
                logger.debug("TestMo cookies set: {}", cookies.substring(0, Math.min(100, cookies.length())) + "...");
            } else {
                logger.warn("TestMo cookies not found in configuration");
            }
        } catch (Exception e) {
            logger.error("Failed to initialize TestMo configuration: {}", e.getMessage());
        }
    }
    
    /**
     * Check if TestMo is enabled
     */
    public static boolean isTestMoEnabled() {
        try {
            String enabled = config.getProperty("testmo.enabled");
            return "true".equalsIgnoreCase(enabled);
        } catch (Exception e) {
            logger.warn("TestMo enabled property not found, defaulting to false");
            return false;
        }
    }
    
    /**
     * Get TestMo cookies for direct use
     */
    public static String getTestMoCookies() {
        try {
            return config.getProperty("testmo.cookies");
        } catch (Exception e) {
            logger.error("Failed to get TestMo cookies: {}", e.getMessage());
            return null;
        }
    }
} 
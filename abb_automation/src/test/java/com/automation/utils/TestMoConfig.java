package com.automation.utils;

import com.automation.config.Configuration;
import com.testMo.TestMo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TestMo Configuration Utility
 * Handles TestMo setup and configuration with enable/disable functionality
 * 
 * Features:
 * - Enable/disable TestMo integration via config
 * - Automatic cookie configuration from config file
 * - Environment variable override support
 * - Graceful handling when TestMo is disabled
 */
public class TestMoConfig {
    private static final Logger logger = LoggerFactory.getLogger(TestMoConfig.class);
    private static TestMo testMoInstance;
    private static boolean isInitialized = false;
    private static Configuration config = Configuration.getInstance();
    
    /**
     * Initialize TestMo configuration
     * Checks if TestMo is enabled and configures cookies if available
     */
    public static void initializeTestMo() {
        if (isInitialized) {
            logger.debug("TestMo already initialized, skipping...");
            return;
        }
        
        try {
            // Check if TestMo is enabled in configuration
            if (!config.isTestMoEnabled()) {
                logger.info("🔄 TestMo is disabled in configuration (testmo.enabled=false)");
                isInitialized = true;
                return;
            }
            
            logger.info("🔄 Initializing TestMo configuration...");
            
            // Create TestMo instance
            testMoInstance = new TestMo();
            logger.info("✅ TestMo instance created successfully");
            
            // Configure cookies if available
            configureTestMoCookies();
            
            isInitialized = true;
            logger.info("✅ TestMo configuration completed successfully");
            
        } catch (Exception e) {
            logger.error("❌ Failed to initialize TestMo: {}", e.getMessage());
            testMoInstance = null;
            isInitialized = true;
        }
    }
    
    /**
     * Configure TestMo cookies from configuration or environment variables
     */
    private static void configureTestMoCookies() {
        try {
            // First try to get cookies from environment variable (highest priority)
            String cookies = System.getenv("TESTMO_COOKIES");
            
            if (cookies == null || cookies.trim().isEmpty()) {
                // Fallback to configuration file
                cookies = config.getTestMoCookies();
            }
            
            if (cookies != null && !cookies.trim().isEmpty()) {
                // Set cookies using reflection since cookie field is private
                try {
                    java.lang.reflect.Field cookieField = TestMo.class.getDeclaredField("cookie");
                    cookieField.setAccessible(true);
                    cookieField.set(testMoInstance, cookies);
                    logger.info("✅ TestMo cookies configured successfully");
                    logger.debug("TestMo cookies length: {} characters", cookies.length());
                } catch (Exception e) {
                    logger.warn("⚠️ Could not set TestMo cookies via reflection: {}", e.getMessage());
                }
            } else {
                logger.warn("⚠️ No TestMo cookies found in configuration or environment variables");
            }
            
        } catch (Exception e) {
            logger.error("❌ Failed to configure TestMo cookies: {}", e.getMessage());
        }
    }
    
    /**
     * Get the TestMo instance
     * @return TestMo instance or null if disabled/failed
     */
    public static TestMo getTestMoInstance() {
        if (!isInitialized) {
            initializeTestMo();
        }
        return testMoInstance;
    }
    
    /**
     * Check if TestMo is enabled and available
     * @return true if TestMo is enabled and initialized, false otherwise
     */
    public static boolean isTestMoEnabled() {
        if (!isInitialized) {
            initializeTestMo();
        }
        return testMoInstance != null && config.isTestMoEnabled();
    }
    
    /**
     * Check if TestMo is properly configured with cookies
     * @return true if TestMo has cookies configured, false otherwise
     */
    public static boolean isTestMoConfigured() {
        if (!isTestMoEnabled()) {
            return false;
        }
        
        try {
            if (testMoInstance != null) {
                // Check cookies using reflection
                java.lang.reflect.Field cookieField = TestMo.class.getDeclaredField("cookie");
                cookieField.setAccessible(true);
                String cookies = (String) cookieField.get(testMoInstance);
                return cookies != null && !cookies.trim().isEmpty();
            }
            return false;
        } catch (Exception e) {
            logger.debug("TestMo configuration check failed: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Reset TestMo configuration (useful for testing)
     */
    public static void reset() {
        testMoInstance = null;
        isInitialized = false;
        logger.info("🔄 TestMo configuration reset");
    }
    
    /**
     * Get TestMo status information
     * @return Status string with configuration details
     */
    public static String getStatus() {
        if (!isInitialized) {
            initializeTestMo();
        }
        
        StringBuilder status = new StringBuilder();
        status.append("TestMo Status:\n");
        status.append("  • Enabled in config: ").append(config.isTestMoEnabled()).append("\n");
        status.append("  • Initialized: ").append(isInitialized).append("\n");
        status.append("  • Instance available: ").append(testMoInstance != null).append("\n");
        status.append("  • Cookies configured: ").append(isTestMoConfigured()).append("\n");
        
        if (config.hasTestMoCookies()) {
            status.append("  • Config cookies length: ").append(config.getTestMoCookies().length()).append(" chars\n");
        }
        
        String envCookies = System.getenv("TESTMO_COOKIES");
        if (envCookies != null && !envCookies.trim().isEmpty()) {
            status.append("  • Env cookies length: ").append(envCookies.length()).append(" chars\n");
        }
        
        return status.toString();
    }
} 
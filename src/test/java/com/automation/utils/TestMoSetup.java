package com.automation.utils;

import com.testMo.TestMoScenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TestMo Setup Utility
 * Configures TestMo utility with proper cookie settings
 */
public class TestMoSetup {
    private static final Logger logger = LoggerFactory.getLogger(TestMoSetup.class);
    
    /**
     * Initialize TestMo with proper cookie configuration
     */
    public static void setupTestMo() {
        try {
            String cookies = TestMoConfig.getTestMoCookies();
            if (cookies != null && !cookies.trim().isEmpty()) {
                // Set the cookie property that TestMo utility expects
                System.setProperty("com.testMo.TestMo.cookie", cookies);
                
                // Also try to set it as a field if possible
                try {
                    // Use reflection to set the cookie field if it exists
                    Class<?> testMoClass = Class.forName("com.testMo.TestMo");
                    java.lang.reflect.Field cookieField = testMoClass.getDeclaredField("cookie");
                    cookieField.setAccessible(true);
                    cookieField.set(null, cookies);
                    logger.info("TestMo cookie field set successfully via reflection");
                } catch (Exception e) {
                    logger.debug("Could not set TestMo cookie via reflection: {}", e.getMessage());
                }
                
                logger.info("TestMo setup completed successfully");
            } else {
                logger.warn("TestMo cookies not available for setup");
            }
        } catch (Exception e) {
            logger.error("Failed to setup TestMo: {}", e.getMessage());
        }
    }
    
    /**
     * Create a configured TestMoScenario instance
     */
    public static TestMoScenario createTestMoScenario() {
        setupTestMo();
        return new TestMoScenario();
    }
} 
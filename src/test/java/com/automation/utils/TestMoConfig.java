package com.automation.utils;

import com.testMo.TestMo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TestMo Configuration Utility
 * Handles TestMo setup and configuration
 */
public class TestMoConfig {
    private static final Logger logger = LoggerFactory.getLogger(TestMoConfig.class);
    private static TestMo testMoInstance;
    
    /**
     * Initialize TestMo configuration
     */
    public static void initializeTestMo() {
        try {
            logger.info("🔄 Initializing TestMo configuration...");
            
            // Create TestMo instance
            testMoInstance = new TestMo();
            logger.info("✅ TestMo instance created successfully");
            
            // Additional configuration can be added here
            // e.g., setting API keys, environment variables, etc.
            
        } catch (Exception e) {
            logger.error("❌ Failed to initialize TestMo: {}", e.getMessage());
        }
    }
    
    /**
     * Get the TestMo instance
     * @return TestMo instance
     */
    public static TestMo getTestMoInstance() {
        if (testMoInstance == null) {
            initializeTestMo();
        }
        return testMoInstance;
    }
} 
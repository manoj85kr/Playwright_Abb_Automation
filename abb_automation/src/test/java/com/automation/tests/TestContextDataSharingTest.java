package com.automation.tests;

import com.automation.config.PageProvider;
import com.automation.pages.TestContext;
import com.automation.utils.TestContextManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Test class to validate TestContext data sharing functionality
 */
public class TestContextDataSharingTest {
    private static final Logger logger = LogManager.getLogger(TestContextDataSharingTest.class);
    private PageProvider pageProvider;
    private TestContext testContext;

    @BeforeMethod
    public void setUp() {
        logger.info("Setting up TestContext data sharing test");
        pageProvider = new PageProvider();
        testContext = TestContext.getInstance(pageProvider);
    }

    @Test(description = "Test TestContext singleton pattern and data sharing")
    public void testTestContextSingletonAndDataSharing() {
        logger.info("Running TestContext singleton and data sharing test");
        
        // Test 1: Verify singleton pattern
        TestContext context1 = TestContext.getCurrentInstance();
        TestContext context2 = TestContext.getCurrentInstance();
        Assert.assertSame(context1, context2, "TestContext instances should be the same (singleton)");
        
        // Test 2: Store data using TestContextManager
        String testKey = "AIAgenticWorkspaceName";
        String testValue = "TestWorkspace_123";
        
        TestContextManager.setSharedData(testKey, testValue);
        
        // Test 3: Verify data was stored
        Assert.assertTrue(TestContextManager.hasSharedData(testKey), 
            "Should have stored data for key: " + testKey);
        
        // Test 4: Retrieve data using TestContextManager
        String retrievedValue = TestContextManager.getSharedData(testKey, String.class);
        Assert.assertEquals(retrievedValue, testValue, 
            "Retrieved value should match stored value");
        
        // Test 5: Verify data is accessible from different methods
        verifyDataAccessibility(testKey, testValue);
        
        logger.info("TestContext singleton and data sharing test completed successfully");
    }

    @Test(description = "Test TestContext data persistence across method calls")
    public void testTestContextDataPersistence() {
        logger.info("Running TestContext data persistence test");
        
        String testKey = "workspaceName";
        String testValue = "PersistentWorkspace_456";
        
        // Store data
        TestContextManager.setSharedData(testKey, testValue);
        
        // Verify data persists
        Assert.assertTrue(TestContextManager.hasSharedData(testKey), 
            "Data should persist after storage");
        
        // Simulate method call that uses the data
        boolean dataAccessible = simulateMethodCall(testKey, testValue);
        Assert.assertTrue(dataAccessible, "Data should be accessible in method calls");
        
        logger.info("TestContext data persistence test completed successfully");
    }

    @Test(description = "Test TestContext cleanup and reset functionality")
    public void testTestContextCleanupAndReset() {
        logger.info("Running TestContext cleanup and reset test");
        
        // Store some data
        TestContextManager.setSharedData("key1", "value1");
        TestContextManager.setSharedData("key2", "value2");
        
        // Verify data exists
        Assert.assertTrue(TestContextManager.hasSharedData("key1"), "Data should exist before cleanup");
        Assert.assertTrue(TestContextManager.hasSharedData("key2"), "Data should exist before cleanup");
        
        // Test reset functionality
        TestContextManager.reset();
        
        // Verify data is cleared
        Assert.assertFalse(TestContextManager.hasSharedData("key1"), "Data should be cleared after reset");
        Assert.assertFalse(TestContextManager.hasSharedData("key2"), "Data should be cleared after reset");
        
        logger.info("TestContext cleanup and reset test completed successfully");
    }

    @Test(description = "Test TestContext validation functionality")
    public void testTestContextValidation() {
        logger.info("Running TestContext validation test");
        
        // Test validation when TestContext is properly initialized
        boolean isValid = TestContextManager.isTestContextValid();
        Assert.assertTrue(isValid, "TestContext should be valid when properly initialized");
        
        // Test that we can get all shared data keys
        java.util.Set<String> keys = TestContextManager.getAllSharedDataKeys();
        Assert.assertNotNull(keys, "Should be able to get shared data keys");
        
        logger.info("TestContext validation test completed successfully");
    }

    /**
     * Helper method to verify data accessibility from different contexts
     */
    private void verifyDataAccessibility(String key, String expectedValue) {
        logger.info("Verifying data accessibility for key: {}", key);
        
        // Test direct TestContext access
        TestContext context = TestContext.getCurrentInstance();
        String directValue = context.getSharedData(key, String.class);
        Assert.assertEquals(directValue, expectedValue, 
            "Direct TestContext access should return correct value");
        
        // Test TestContextManager access
        String managerValue = TestContextManager.getSharedData(key, String.class);
        Assert.assertEquals(managerValue, expectedValue, 
            "TestContextManager access should return correct value");
        
        logger.info("Data accessibility verification completed successfully");
    }

    /**
     * Helper method to simulate a method call that uses shared data
     */
    private boolean simulateMethodCall(String key, String expectedValue) {
        logger.info("Simulating method call for key: {}", key);
        
        try {
            // Simulate the AIAgenticPage.searchAgenticWorkspace() scenario
            if (!TestContextManager.hasSharedData(key)) {
                logger.error("Key {} not found in shared data", key);
                return false;
            }
            
            String retrievedValue = TestContextManager.getSharedData(key, String.class);
            if (retrievedValue == null || retrievedValue.trim().isEmpty()) {
                logger.error("Retrieved value is null or empty for key: {}", key);
                return false;
            }
            
            if (!retrievedValue.equals(expectedValue)) {
                logger.error("Retrieved value {} does not match expected value {} for key: {}", 
                    retrievedValue, expectedValue, key);
                return false;
            }
            
            logger.info("Method call simulation completed successfully");
            return true;
            
        } catch (Exception e) {
            logger.error("Exception during method call simulation", e);
            return false;
        }
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down TestContext data sharing test");
        
        try {
            // Clean up using TestContextManager
            TestContextManager.reset();
            
            // Also clean up using PageProvider
            if (pageProvider != null) {
                pageProvider.close();
            }
            
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        }
        
        logger.info("TestContext data sharing test teardown completed");
    }
} 
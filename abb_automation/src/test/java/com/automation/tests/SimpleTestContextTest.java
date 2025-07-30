package com.automation.tests;

import com.automation.config.PageProvider;
import com.automation.pages.TestContext;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Simple test to validate TestContext data sharing functionality
 */
public class SimpleTestContextTest {
    private static final Logger logger = LogManager.getLogger(SimpleTestContextTest.class);
    private PageProvider pageProvider;
    private TestContext testContext;

    @BeforeMethod
    public void setUp() {
        logger.info("Setting up SimpleTestContextTest");
        pageProvider = new PageProvider();
        testContext = TestContext.createInstance(pageProvider);
    }

    @Test(description = "Test basic TestContext data sharing")
    public void testBasicDataSharing() {
        logger.info("Running basic data sharing test");
        
        // Test 1: Store data
        String testKey = "AIAgenticWorkspaceName";
        String testValue = "TestWorkspace_123";
        
        testContext.setSharedData(testKey, testValue);
        logger.info("Stored data: {} = {}", testKey, testValue);
        
        // Test 2: Verify data was stored
        Assert.assertTrue(testContext.hasSharedData(testKey), 
            "Should have stored data for key: " + testKey);
        
        // Test 3: Retrieve data
        String retrievedValue = testContext.getSharedData(testKey, String.class);
        Assert.assertEquals(retrievedValue, testValue, 
            "Retrieved value should match stored value");
        
        // Test 4: Log all keys
        logger.info("All shared data keys: {}", testContext.getAllSharedDataKeys());
        
        logger.info("Basic data sharing test completed successfully");
    }

    @Test(description = "Test TestContext singleton behavior")
    public void testSingletonBehavior() {
        logger.info("Running singleton behavior test");
        
        // Get another instance
        TestContext context2 = TestContext.getCurrentInstance();
        
        // Store data in first instance
        testContext.setSharedData("testKey", "testValue");
        
        // Verify data is accessible from second instance
        Assert.assertTrue(context2.hasSharedData("testKey"), 
            "Data should be accessible from different instance");
        
        String value = context2.getSharedData("testKey", String.class);
        Assert.assertEquals(value, "testValue", 
            "Value should be accessible from different instance");
        
        logger.info("Singleton behavior test completed successfully");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down SimpleTestContextTest");
        
        try {
            // Clean up
            TestContext.reset();
            
            // Also clean up using PageProvider
            if (pageProvider != null) {
                pageProvider.close();
            }
            
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        }
        
        logger.info("SimpleTestContextTest teardown completed");
    }
} 
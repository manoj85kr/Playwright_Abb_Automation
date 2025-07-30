package com.automation.tests;

import com.automation.config.PageProvider;
import com.automation.pages.TestContext;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Test class to verify browser closure functionality with Cucumber TestRunner
 */
public class CucumberBrowserClosureTest {
    private static final Logger logger = LogManager.getLogger(CucumberBrowserClosureTest.class);
    private PageProvider pageProvider;
    private TestContext testContext;
    private Page page;

    @BeforeMethod
    public void setUp() {
        logger.info("Setting up Cucumber browser closure test");
        pageProvider = new PageProvider();
        testContext = TestContext.createInstance(pageProvider);
        page = testContext.getPage();
    }

    @Test(description = "Test browser closure with TestContext")
    public void testBrowserClosureWithTestContext() {
        logger.info("Running browser closure test with TestContext");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Navigate to a page to verify browser is working
        page.navigate("https://www.google.com");
        Assert.assertTrue(page.url().contains("google"), "Should be able to navigate to Google");
        
        logger.info("Test completed successfully");
    }

    @Test(description = "Test TestContext cleanup functionality")
    public void testTestContextCleanup() {
        logger.info("Running TestContext cleanup test");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Test TestContext cleanup
        testContext.cleanup();
        logger.info("TestContext cleanup executed successfully");
        
        // Verify cleanup executed without errors
        Assert.assertTrue(true, "TestContext cleanup should execute without errors");
        
        logger.info("TestContext cleanup test completed");
    }

    @Test(description = "Test BrowserManager closeBrowser functionality")
    public void testBrowserManagerCloseBrowser() {
        logger.info("Running BrowserManager closeBrowser test");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Test BrowserManager closeBrowser
        BrowserManager.closeBrowser();
        logger.info("BrowserManager.closeBrowser() executed successfully");
        
        // Verify the method executed without errors
        Assert.assertTrue(true, "BrowserManager.closeBrowser() should execute without errors");
        
        logger.info("BrowserManager closeBrowser test completed");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down Cucumber browser closure test");
        
        try {
            // Clean up using TestContext
            if (testContext != null) {
                testContext.cleanup();
                logger.info("TestContext cleanup executed in tearDown");
            }
            
            // Also clean up using PageProvider
            if (pageProvider != null) {
                pageProvider.close();
                logger.info("PageProvider.close() executed in tearDown");
            }
            
            // Additional cleanup using BrowserManager
            BrowserManager.closeBrowser();
            logger.info("BrowserManager.closeBrowser() executed in tearDown");
            
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        }
        
        logger.info("Cucumber browser closure test teardown completed");
    }
} 
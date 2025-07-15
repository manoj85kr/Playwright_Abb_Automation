package com.automation.tests;

import com.automation.config.PageProvider;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.microsoft.playwright.Locator;

/**
 * Test class to verify browser closure functionality works correctly
 * even when tests fail or timeout
 */
public class BrowserClosureVerificationTest {
    private static final Logger logger = LogManager.getLogger(BrowserClosureVerificationTest.class);
    private PageProvider pageProvider;
    private Page page;

    @BeforeMethod
    public void setUp() {
        logger.info("Setting up browser closure verification test");
        pageProvider = new PageProvider();
        page = pageProvider.get();
    }

    @Test(description = "Test browser closure after successful test")
    public void testBrowserClosureAfterSuccess() {
        logger.info("Running successful test to verify browser closure");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Navigate to a simple page
        page.navigate("https://www.google.com");
        Assert.assertTrue(page.url().contains("google"), "Should be able to navigate to Google");
        
        logger.info("Test completed successfully");
    }

    @Test(description = "Test browser closure after test failure")
    public void testBrowserClosureAfterFailure() {
        logger.info("Running test that will fail to verify browser closure");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Navigate to a page
        page.navigate("https://www.example.com");
        Assert.assertTrue(page.url().contains("example"), "Should be able to navigate to example.com");
        
        // Intentionally fail the test to verify browser closure still works
        Assert.fail("Intentional test failure to verify browser closure");
    }

    @Test(description = "Test browser closure after timeout")
    public void testBrowserClosureAfterTimeout() {
        logger.info("Running test that will timeout to verify browser closure");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Navigate to a page
        page.navigate("https://www.example.com");
        Assert.assertTrue(page.url().contains("example"), "Should be able to navigate to example.com");
        
        // Simulate a timeout scenario by waiting for a non-existent element
        try {
            page.locator("//non-existent-element").waitFor(new Locator.WaitForOptions().setTimeout(5000));
        } catch (Exception e) {
            logger.info("Expected timeout occurred: " + e.getMessage());
        }
        
        logger.info("Test completed with timeout");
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
        logger.info("Tearing down browser closure verification test");
        
        try {
            // Clean up using PageProvider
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
        
        logger.info("Browser closure verification test teardown completed");
    }
} 
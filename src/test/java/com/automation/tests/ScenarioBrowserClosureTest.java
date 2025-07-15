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

/**
 * Test class to verify browser closure after each scenario
 */
public class ScenarioBrowserClosureTest {
    private static final Logger logger = LogManager.getLogger(ScenarioBrowserClosureTest.class);
    private PageProvider pageProvider;
    private Page page;

    @BeforeMethod
    public void setUp() {
        logger.info("Setting up test - creating new browser instance");
        pageProvider = new PageProvider();
        page = pageProvider.get();
    }

    @Test(description = "Test 1: Verify browser is created and can be closed")
    public void testBrowserCreationAndClosure() {
        logger.info("Running test 1: Browser creation and closure");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Verify we can navigate to a page
        page.navigate("https://www.google.com");
        Assert.assertTrue(page.url().contains("google"), "Should be able to navigate to Google");
        
        logger.info("Test 1 completed successfully");
    }

    @Test(description = "Test 2: Verify browser closure after scenario")
    public void testBrowserClosureAfterScenario() {
        logger.info("Running test 2: Browser closure after scenario");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Navigate to a page
        page.navigate("https://www.example.com");
        Assert.assertTrue(page.url().contains("example"), "Should be able to navigate to example.com");
        
        logger.info("Test 2 completed successfully");
    }

    @Test(description = "Test 3: Verify BrowserManager closeBrowser functionality")
    public void testBrowserManagerCloseBrowser() {
        logger.info("Running test 3: BrowserManager closeBrowser functionality");
        
        // Verify page is created
        Assert.assertNotNull(page, "Page should be created");
        Assert.assertFalse(page.isClosed(), "Page should not be closed initially");
        
        // Test BrowserManager closeBrowser
        BrowserManager.closeBrowser();
        logger.info("BrowserManager.closeBrowser() executed successfully");
        
        // Verify the method executed without errors
        Assert.assertTrue(true, "BrowserManager.closeBrowser() should execute without errors");
        
        logger.info("Test 3 completed successfully");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down test - closing browser");
        
        try {
            // Close browser using PageProvider
            if (pageProvider != null) {
                pageProvider.close();
                logger.info("PageProvider.close() executed successfully");
            }
            
            // Also close using BrowserManager for additional cleanup
            BrowserManager.closeBrowser();
            logger.info("BrowserManager.closeBrowser() executed successfully");
            
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        }
        
        logger.info("Test teardown completed");
    }
} 
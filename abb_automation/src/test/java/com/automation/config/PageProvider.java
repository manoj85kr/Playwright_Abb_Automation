package com.automation.config;

import com.microsoft.playwright.Page;
import com.automation.utils.BrowserManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * This class provides a Page instance for PicoContainer dependency injection.
 * It ensures that a single Page instance is created and shared across all step definitions.
 * 
 * IMPROVED: Works with singleton TestContext pattern
 */
public class PageProvider {
    private static final Logger logger = LogManager.getLogger(PageProvider.class);
    private final PlaywrightFactory playwrightFactory;
    private final Page page;

    /**
     * Default constructor that creates a Page instance.
     * PicoContainer will use this constructor to create a singleton instance.
     */
    public PageProvider() {
        logger.info("Creating Page instance for dependency injection");
        this.playwrightFactory = new PlaywrightFactory();
        this.page = playwrightFactory.initializePage("chromium", false);
    }

    /**
     * Returns the Page instance.
     * This method will be called by PicoContainer to get the Page object.
     * 
     * @return The Page instance
     */
    public Page get() {
        return page;
    }
    
    /**
     * Creates a TestContext instance using the singleton pattern.
     * This ensures consistent TestContext usage across the framework.
     * 
     * @return The TestContext instance for the current thread
     */
    public com.automation.pages.TestContext createTestContext() {
        return com.automation.pages.TestContext.createInstance(this);
    }
    
    /**
     * Closes all Playwright resources.
     * This method should be called during test teardown.
     */
    public void close() {
        try {
            // Close browser using BrowserManager for consistent cleanup
            BrowserManager.closeBrowser();
            logger.info("Browser closed via BrowserManager");
        } catch (Exception e) {
            logger.error("Error closing browser via BrowserManager", e);
        }
        
        // Also close via PlaywrightFactory for additional cleanup
        try {
            playwrightFactory.closePlaywright();
            logger.info("Playwright resources closed via PlaywrightFactory");
        } catch (Exception e) {
            logger.error("Error closing Playwright resources", e);
        }
    }
}

package com.automation.config;

import com.microsoft.playwright.Page;

/**
 * Page object binder for dependency injection.
 * This class provides a centralized way to access the Playwright Page instance.
 */
public class PageObjectBinder {
    private final Page page;

    /**
     * Constructor for dependency injection.
     * PicoContainer will inject the PageProvider instance.
     * 
     * @param pageProvider The page provider instance
     */
    public PageObjectBinder(PageProvider pageProvider) {
        this.page = pageProvider.get();
    }

    /**
     * Gets the current Playwright Page instance.
     * 
     * @return The Page instance
     */
    public Page getPage() {
        return page;
    }
}

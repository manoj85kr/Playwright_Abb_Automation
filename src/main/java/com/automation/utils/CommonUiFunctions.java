package com.automation.utils;

import com.microsoft.playwright.Page;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import java.security.SecureRandom;
import java.time.Instant;
import java.nio.file.Paths;

public class CommonUiFunctions {

	private static final Logger logger = LogManager.getLogger(CommonUiFunctions.class);
	private final Page page;
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

	public CommonUiFunctions(Page page) {
		this.page = page;
	}

	/**
	 * Generate Random String
	 * 
	 * @param length length of the random string
	 * @return random alphanumeric string
	 */
	public static String getInputString(int length) {
		SecureRandom random = new SecureRandom();
		random.setSeed(Instant.now().toEpochMilli()); // Seed with current time in milliseconds
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			int randomIndex = random.nextInt(CHARACTERS.length());
			sb.append(CHARACTERS.charAt(randomIndex));
		}
		return sb.toString();
	}

	/**
	 * Click with retry mechanism
	 * 
	 * @param page       Playwright Page object
	 * @param locator    XPath or CSS selector
	 * @param maxRetries Maximum number of retry attempts
	 * @param logger     Logger instance for logging
	 * @return true if click successful, false otherwise
	 */
	public static boolean clickWithRetry(Page page, String locator, int maxRetries, Logger logger) {
		for (int i = 0; i < maxRetries; i++) {
			try {
				page.locator(locator).click();
				return true;
			} catch (Exception e) {
				logger.warn("Click failed on attempt {}: {}", i + 1, e.getMessage());
				page.waitForTimeout(500); // short wait before retry
			}
		}
		logger.error("Click failed after {} attempts for locator: {}", maxRetries, locator);
		// Optionally, take a screenshot
		try {
			String screenshotPath = "test-output/screenshots/click_failure_" + System.currentTimeMillis() + ".png";
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
			logger.info("Screenshot taken: {}", screenshotPath);
		} catch (Exception ex) {
			logger.error("Failed to take screenshot: {}", ex.getMessage());
		}
		return false;
	}

	/**
	 * Switch to a newly opened tab/window (child) Assumes only one new page opened
	 * after calling this method.
	 */
	public Page switchToNewPage() {
		// Playwright tracks pages via BrowserContext
		// Usually you listen to the 'page' event or get pages from context
		var context = page.context();
		var pages = context.pages();
		if (pages.size() > 1) {
			// Assuming last page is the new one
			return pages.get(pages.size() - 1);
		} else {
			return page; // fallback to current page if no new page found
		}
	}

	/**
	 * Close current page and switch back to original page
	 * 
	 * @param originalPage The page to switch back to
	 */
	public void closeCurrentPageAndSwitchBack(Page originalPage) {
		page.close();
		// The originalPage is now the active page
		// In Playwright you just continue working on originalPage object
	}

	/**
	 * Get current page URL
	 * 
	 * @return URL string
	 */
	public String getCurrentUrl() {
		return page.url();
	}

	public void someMethod() {
		logger.info("This is an info log message.");
		logger.error("This is an error log message.");
	}

	// Add other UI helper methods here using Playwright APIs...
}
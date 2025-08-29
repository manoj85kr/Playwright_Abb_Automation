package com.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.BoundingBox;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import com.automation.config.Configuration;
import com.automation.locators.Commerce_Workspace_Locators;
import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Import_Export_Intent_Entities_Locators;
import com.automation.locators.Training_Audit_Locators;
import com.automation.locators.generic_Workspace_Creation_Logic_Locators;

import java.util.*;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class BasePage {
	protected Page page;
	protected static final Logger logger = LogManager.getLogger(BasePage.class);
	protected static final int DEFAULT_TIMEOUT = 15000;

	public void waitForPageLoad() {
		page.waitForLoadState(LoadState.NETWORKIDLE);
	}

	public BasePage(Page page) {
		this.page = page;
		// Ensure defaultNavigationTimeout is set to prevent null pointer exceptions
		try {
			Configuration config = Configuration.getInstance();
			// Set both timeouts immediately
			page.setDefaultTimeout(config.getTimeout());
			page.setDefaultNavigationTimeout(config.getNavigationTimeout());
			logger.info("Set defaultTimeout: {} and defaultNavigationTimeout: {} in BasePage constructor",
					config.getTimeout(), config.getNavigationTimeout());
		} catch (Exception e) {
			logger.warn("Could not set timeouts in BasePage constructor: {}", e.getMessage());
		}
	}

	protected void safePause(String reason) {
		try {
			// Verify timeouts are set before pausing
			if (page != null) {
				Configuration config = Configuration.getInstance();

				// Set default timeout (always set to a valid value)
				page.setDefaultTimeout(6000);

				// Get navigation timeout from config and validate it
				Double navigationTimeout = (double) config.getNavigationTimeout();
				if (navigationTimeout != null && navigationTimeout > 0) {
					page.setDefaultNavigationTimeout(navigationTimeout);
					logger.info("Set navigation timeout to: {}", navigationTimeout);
				} else {
					// Fallback to a default value if config returns null
					double defaultNavTimeout = 30000; // 30 seconds default
					page.setDefaultNavigationTimeout(defaultNavTimeout);
					logger.warn("Navigation timeout was null or invalid, using default: {}", defaultNavTimeout);
				}

				logger.info("Pausing execution for: {}", reason != null ? reason : "debugging");
				logger.info("Current timeouts - defaultTimeout: {}, defaultNavigationTimeout: {}", config.getTimeout(),
						navigationTimeout != null ? navigationTimeout : "30000 (default)");

				page.pause();
			} else {
				logger.warn("Cannot pause: page object is null");
			}
		} catch (Exception e) {
			logger.error("Error during page.pause(): {}", e.getMessage(), e);
			// Don't throw the exception, just log it to avoid breaking the test
		}
	}

	/**
	 * Safely calls page.pause() without a reason.
	 */
	protected void safePause() {
		safePause(null);
	}

	/**
	 * Ensures that all required timeouts are set on the current page. This method
	 * can be called before any operation that requires timeouts.
	 */
	protected void ensureTimeoutsSet() {
		try {
			if (page != null) {
				Configuration config = Configuration.getInstance();
				page.setDefaultTimeout(config.getTimeout());
				page.setDefaultNavigationTimeout(config.getNavigationTimeout());
				logger.debug("Timeouts verified - defaultTimeout: {}, defaultNavigationTimeout: {}",
						config.getTimeout(), config.getNavigationTimeout());
			}
		} catch (Exception e) {
			logger.warn("Could not verify timeouts: {}", e.getMessage());
		}
	}

	protected void type(String selector, String text) {
		logger.info("Typing text: " + text + " into element: " + selector);
		page.fill(selector, text);
	}

	protected boolean isVisible(String selector) {
		Locator locator = page.locator(selector);
		return locator.isVisible();
	}

	protected void waitForElement(String selector) {
		page.waitForSelector(selector);
	}

	protected void waitForElementToBeVisible(String selector) {
		page.waitForSelector(selector, new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE));
	}

	protected void navigate(String url) {
		logger.info("Navigating to: " + url);
		page.navigate(url);
	}

	public String tabSelection(String text) {
		return "//nav//div//div//div[contains(text(),'" + text + "')]";
	}

	/**
	 * Clicks the first visible element matching the locator. Returns true if a
	 * visible element is found and clicked; false otherwise.
	 */
	public boolean clickIfVisible(String locator) {
		try {
			System.out.println("Attempting to click visible element for locator: " + locator);

			Locator elements = page.locator(locator);
			int count = elements.count();
			System.out.println("Found " + count + " elements for locator: " + locator);

			for (int i = 0; i < count; i++) {
				Locator element = elements.nth(i);

				if (element.isVisible()) {
					System.out.println("Element at index " + i + " is visible. Waiting for visibility...");

					element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
					System.out.println("Clicking element at index " + i + "...");
					element.click(new Locator.ClickOptions().setTimeout(5000));

					System.out.println("Click successful for element at index " + i);
					return true;
				} else {
					System.out.println("Element at index " + i + " is not visible.");
				}
			}

			System.out.println("No visible elements found to click for locator: " + locator);
		} catch (Exception e) {
			System.err.println("Exception in clickIfVisible for locator '" + locator + "': " + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * Checks if any element matching the locator is visible. Uses a short timeout
	 * and explicit wait for visibility to support headless mode.
	 */
	public boolean isDisplayed(String locator) {
		try {
			System.out.println("Checking visibility for locator: " + locator);

			// Locate the element
			Locator element = page.locator(locator);

			// Wait up to 5 seconds for at least one element to be visible
			element.first()
					.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000));

			boolean isVisible = element.first().isVisible();
			System.out.println("Element visibility for locator '" + locator + "': " + isVisible);
			return isVisible;

		} catch (PlaywrightException e) {
			System.err.println("PlaywrightException: Element not visible or not found for locator: " + locator);
			System.err.println("Details: " + e.getMessage());
			return false;

		} catch (Exception e) {
			System.err.println("Exception in isDisplayed for locator '" + locator + "': " + e.getMessage());
			return false;
		}
	}

	/**
	 * // * Clears an input field by selecting all text and pressing backspace. // *
	 * Ensures visibility and handles headless execution. //
	 */
//	public boolean clearSelectAllTextBoxInActions(String locator) {
//		try {
//			Locator input = page.locator(locator);
//			input.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000));
//
//			if (input.isVisible()) {
//				input.click();
//				input.press("Control+A");
//				input.press("Backspace");
//				return true;
//			}
//		} catch (Exception e) {
//			System.err.println("Exception in clearSelectAllTextBoxInActions: " + e.getMessage());
//		}
//		return false;
//	}

	/**
	 * Enters text into the input field identified by the locator. Returns true if
	 * the input is visible and text is entered; false otherwise.
	 */
	public boolean enterText(Page page, String locator, String text) {
		try {
			System.out.println("Attempting to enter text into locator: " + locator);
			Locator input = page.locator(locator);

			if (input.isVisible()) {
				System.out.println("Input field is visible. Entering text: " + text);
				input.fill(text);
				System.out.println("Text entered successfully.");
				return true;
			} else {
				System.out.println("Input field is not visible for locator: " + locator);
			}
		} catch (Exception e) {
			System.err.println("Exception in enterText for locator '" + locator + "': " + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * Wait for element to be clickable (enabled and visible)
	 *
	 * @param locator XPath or selector string
	 * @return Locator once it's ready for interaction
	 * @throws Exception
	 */
	public Locator waitForElementClickable(String locator) throws Exception {
		Locator element = page.locator(locator);
		try {
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
					.setTimeout(DEFAULT_TIMEOUT * 1000)); // Playwright timeout is in ms
			if (!element.isEnabled()) {
				throw new Exception("Element is visible but not enabled: " + locator);
			}
			return element;
		} catch (PlaywrightException e) {
			throw new Exception("Element did not become clickable within " + DEFAULT_TIMEOUT + " seconds: " + locator);
		}
	}

	/**
	 * Wait for element to be clickable (visible and enabled)
	 *
	 * @param element Playwright Locator to wait for
	 * @return Locator once it is clickable
	 * @throws Exception
	 */
	public Locator waitForElementClickable(Locator element) throws Exception {
		try {
			// Wait for the element to be visible
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
					.setTimeout(DEFAULT_TIMEOUT * 1000)); // Timeout in milliseconds

			// Check if the element is enabled
			if (!element.isEnabled()) {
				throw new Exception("Element is visible but not enabled: " + element);
			}

			return element;
		} catch (Exception e) {
			throw new Exception("Element did not become clickable within " + DEFAULT_TIMEOUT + " seconds: " + element,
					e);
		}
	}

	/**
	 * Clicks on an element identified by the given locator after ensuring it is
	 * clickable. Includes error handling, logging, and optional element
	 * highlighting for debugging.
	 *
	 * @param locator The XPath or CSS selector of the element to click.
	 * @return true if the click is successful, false otherwise.
	 * 
	 * @author Manoj
	 */
	protected boolean click(String locator) {
		try {
			Locator element = waitForElementClickable(page.locator(locator));

			// Optional: Highlight element for debugging
			highlightElement(element);

			element.click();
			System.out.println("Clicked element: " + locator);
			return true;
		} catch (Exception e) {
			System.err.println("Failed to click element: " + locator + " | Error: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Highlights a Playwright Locator by adding a red border (useful for
	 * debugging).
	 *
	 * @param element The Locator to be highlighted.
	 */
	protected void highlightElement(Locator element) {
		try {
			element.evaluate("el => el.style.border = '2px solid red'");
		} catch (Exception e) {
			System.err.println("Failed to highlight element: " + e.getMessage());
		}
	}

	public void clickWhenReady(String locator) throws Exception {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				Locator element = waitForElementClickable(page.locator(locator));
				element.click();
				System.out.println("Successfully clicked element: " + locator);
				return;
			} catch (PlaywrightException e) {
				String message = e.getMessage().toLowerCase();

				if (message.contains("element is not attached to the dom")) {
					System.out.println("Attempt " + (i + 1) + ": Element went stale. Retrying...");
				} else if (message.contains("element is obscured") || message.contains("intercepted")) {
					System.out.println(
							"Attempt " + (i + 1) + ": Click intercepted. Scrolling to element and retrying...");
					try {
						Locator element = waitForElementClickable(page.locator(locator));

						// Scroll into view using JS
						element.evaluate("el => el.scrollIntoView({behavior: 'auto', block: 'center'})");

						waitForScrollComplete(locator);

						element.click();
						System.out.println("Successfully clicked element after scrolling: " + locator);
						return;
					} catch (Exception innerException) {
						System.out.println("Scroll and retry failed: " + innerException.getMessage());
					}
				} else if (message.contains("timeout")) {
					throw new RuntimeException("Timeout: Element not found or not clickable: " + locator);
				} else {
					System.out.println("Attempt " + (i + 1) + ": Unknown click error: " + e.getMessage());
				}
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to click element after multiple retries: " + locator);
	}

	/**
	 * Attempts to click a Locator up to 3 times if it fails due to transient issues
	 * like overlay or DOM update.
	 *
	 * @param element The Playwright Locator to click.
	 */
	public void clickWhenReady(Locator element) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				element.click(new Locator.ClickOptions().setTimeout(DEFAULT_TIMEOUT * 1000));
				System.out.println("Successfully clicked element: " + element);
				return;
			} catch (PlaywrightException e) {
				String message = e.getMessage().toLowerCase();

				if (message.contains("not attached") || message.contains("no node found")) {
					System.out.println("Attempt " + (i + 1) + ": Element went stale or detached. Retrying...");
				} else if (message.contains("intercepted") || message.contains("obscured")) {
					System.out.println("Attempt " + (i + 1) + ": Element not clickable due to overlay. Retrying...");
				} else if (message.contains("timeout")) {
					throw new RuntimeException("Timeout: Element not found or not clickable: " + element);
				} else {
					System.out.println("Attempt " + (i + 1) + ": Unexpected click error: " + e.getMessage());
				}
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to click element after multiple retries: " + element);
	}

	/**
	 * Performs a mouse click action on a given Playwright Locator after ensuring it
	 * is visible and enabled.
	 *
	 * @param element The Playwright Locator to be clicked using mouse action.
	 * @throws RuntimeException if the element cannot be clicked.
	 *
	 * @author Manoj
	 */
	public void mouseActionClickable(Locator element) {
		if (element == null) {
			throw new IllegalArgumentException("Locator provided is null. Cannot perform mouse click.");
		}

		try {
			// Wait for element to be visible and enabled
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
					.setTimeout(DEFAULT_TIMEOUT * 1000));

			// Optional: Highlight the element (for debugging)
			highlightElement(element);

			// Hover and click simulating mouse interaction
			element.hover(); // Simulate mouse movement
			element.click(); // Simulate click

			System.out.println("Successfully clicked element using mouse action.");
		} catch (PlaywrightException e) {
			String msg = e.getMessage().toLowerCase();
			if (msg.contains("timeout")) {
				throw new RuntimeException("Timeout: Element not clickable after waiting. " + e.getMessage());
			} else if (msg.contains("detached")) {
				throw new RuntimeException("Detached from DOM: Element is no longer in the page. " + e.getMessage());
			} else if (msg.contains("intercepted") || msg.contains("obscured")) {
				throw new RuntimeException("Blocked: Element is obscured or blocked. " + e.getMessage());
			} else {
				throw new RuntimeException("Unexpected error during mouse click: " + e.getMessage());
			}
		} catch (Exception e) {
			throw new RuntimeException("Unhandled error while performing mouse click: " + e.getMessage());
		}
	}

	/**
	 * Sends text input to an element identified by its XPath locator after ensuring
	 * it is visible.
	 *
	 * @param locator The XPath locator of the input field.
	 * @param text    The text to be entered.
	 * @throws RuntimeException if the element cannot be found or interacted with.
	 *
	 * @author Manoj
	 */
	protected void sendKeys(String locator, String text) {
		int retryCount = 3;
		Locator element = page.locator(locator);

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait for the element to be visible
				element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
						.setTimeout(DEFAULT_TIMEOUT * 1000));

				// Clear existing text and enter new text
				element.fill(""); // Equivalent to clear()
				element.type(text); // Or use element.fill(text) if you want instant typing

				System.out.println("Successfully entered text: '" + text + "' into element: " + locator);
				return;
			} catch (PlaywrightException e) {
				String msg = e.getMessage().toLowerCase();

				if (msg.contains("detached") || msg.contains("not visible")) {
					System.out.println("Attempt " + (i + 1) + ": Element issue encountered. Retrying...");
				} else if (msg.contains("timeout")) {
					throw new RuntimeException("Timeout: Element not visible or interactable: " + locator);
				} else {
					throw new RuntimeException("Error sending keys to element: " + locator + " | " + e.getMessage());
				}
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to enter text after multiple retries: " + locator);
	}

	/**
	 * Sends text input to a Playwright Locator after ensuring it is visible and
	 * enabled.
	 * 
	 * @param locator The Playwright Locator to send text to.
	 * @param text    The text to be entered.
	 * @throws RuntimeException if the locator cannot be interacted with after
	 *                          multiple retries.
	 * 
	 * @author manoj
	 */
	public void sendKeys(Locator locator, String text) {
		if (locator == null) {
			throw new IllegalArgumentException("Provided Locator is null. Cannot send keys.");
		}

		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait until the locator is visible and enabled (clickable)
				locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));

				if (!locator.isEnabled()) {
					throw new RuntimeException("Locator is not enabled for input.");
				}

				// Optional: Highlight element before sending keys (for debugging)
				highlightElement(locator);

				// Clear existing text before entering new input
				locator.fill(""); // fill clears existing text by default
				locator.type(text);

				System.out.println("Successfully entered text: '" + text + "' into locator.");
				return;

			} catch (PlaywrightException e) {
				System.out
						.println("Attempt " + (i + 1) + ": PlaywrightException - " + e.getMessage() + ". Retrying...");
			} catch (Exception e) {
				throw new RuntimeException("Unexpected error while sending keys: " + e.getMessage());
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to send text after multiple retries.");
	}

	/**
	 * Retrieves the text content of an element identified by its XPath locator
	 * after ensuring it is visible.
	 *
	 * @param xpathLocator The XPath locator string of the target element.
	 * @return The text content of the element.
	 * @throws RuntimeException if the element cannot be found or interacted with
	 *                          after multiple retries.
	 * 
	 * @author manoj
	 */
	protected String getText(String xpathLocator) {
		if (xpathLocator == null || xpathLocator.isEmpty()) {
			throw new IllegalArgumentException("Provided XPath locator is null or empty.");
		}

		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Create Playwright Locator from XPath
				Locator locator = page.locator("xpath=" + xpathLocator);

				// Wait until the element is visible (timeout 10 seconds)
				locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));

				// Get the trimmed text content
				String text = locator.textContent().trim();

				System.out.println("Retrieved text: '" + text + "' from element: " + xpathLocator);
				return text;

			} catch (PlaywrightException e) {
				System.out
						.println("Attempt " + (i + 1) + ": PlaywrightException - " + e.getMessage() + ". Retrying...");
			} catch (Exception e) {
				throw new RuntimeException("Unexpected error while retrieving text from element: " + xpathLocator
						+ " | " + e.getMessage());
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to retrieve text after multiple retries: " + xpathLocator);
	}

	/**
	 * Wait for element to be visible
	 * 
	 * @param locator Playwright Locator to wait for
	 * @return Locator once it is visible
	 * @throws Exception
	 * @throws TimeoutException if the element does not become visible within
	 *                          timeout
	 */
	public Locator waitForElementVisible(Locator locator) throws Exception {
		try {
			locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
					.setTimeout(DEFAULT_TIMEOUT * 1000)); // assuming DEFAULT_TIMEOUT is in seconds
			return locator;
		} catch (PlaywrightException e) {
			throw new Exception("Element did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + locator);
		}
	}

	/**
	 * Wait for element to be visible with custom timeout and retry on errors.
	 * 
	 * @param xpathLocator XPath of the element
	 * @return Locator once it is visible
	 * @throws Exception
	 * @throws TimeoutException       if the element does not become visible within
	 *                                timeout
	 * @throws NoSuchElementException if element is not found after retries
	 */
	public Locator waitForElementVisible(String xpathLocator) throws Exception {
		int attempts = 0;
		while (attempts < 3) {
			try {
				Locator locator = page.locator("xpath=" + xpathLocator);
				locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
						.setTimeout(DEFAULT_TIMEOUT * 1000)); // milliseconds

				return locator;
			} catch (PlaywrightException e) {
				// Playwright doesn't have StaleElementReferenceException but
				// it can throw errors for detached elements or timeouts,
				// so just retry on any PlaywrightException.
				System.out.println("Attempt " + (attempts + 1) + ": Exception caught - " + e.getMessage());
				// If timeout specifically, throw
				if (e.getMessage().contains("Timeout")) {
					throw new Exception(
							"Element did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + xpathLocator);
				}
				// Otherwise retry
			}
			attempts++;
		}
		throw new NoSuchElementException("Element not found after multiple retries: " + xpathLocator);
	}

	/**
	 * Wait for element to be visible with custom timeout.
	 * 
	 * @param xpathLocator XPath locator of the element.
	 * @param timeout      Duration to wait before timing out.
	 * @return Locator once it is visible.
	 * @throws Exception
	 * @throws TimeoutException if the element does not become visible within the
	 *                          timeout.
	 */
	public Locator waitForElementVisible(String xpathLocator, Duration timeout) throws Exception {
		try {
			Locator locator = page.locator("xpath=" + xpathLocator);
			locator.waitFor(
					new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(timeout.toMillis())); // Playwright
																															// expects
																															// milliseconds

			return locator;
		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				throw new Exception(
						"Element did not become visible within " + timeout.getSeconds() + " seconds: " + xpathLocator);
			}
			throw e; // rethrow other Playwright exceptions
		}
	}

	/**
	 * Wait for all elements matching the XPath locator to be present.
	 * 
	 * @param xpathLocator XPath locator string to find elements.
	 * @return List of Locator objects representing the elements once present.
	 * @throws Exception
	 * @throws TimeoutException if elements do not become present within the
	 *                          timeout.
	 */
	public List<Locator> waitForAllElementsPresent(String xpathLocator) throws Exception {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			// Wait until at least one element is attached to the DOM
			locator.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED)
					.setTimeout(DEFAULT_TIMEOUT * 1000));

			// Get count of matched elements
			int count = locator.count();

			List<Locator> elements = new ArrayList<>();
			for (int i = 0; i < count; i++) {
				elements.add(locator.nth(i));
			}

			return elements;

		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				throw new Exception(
						"Elements did not become present within " + DEFAULT_TIMEOUT + " seconds: " + xpathLocator);
			}
			throw e;
		}
	}

	/**
	 * Wait for all elements matching the XPath locator to be visible.
	 *
	 * @param xpathLocator XPath locator string for the elements.
	 * @return List of Locator objects once the elements are visible.
	 * @throws Exception
	 * @throws TimeoutException if the elements do not become visible within the
	 *                          timeout.
	 */
	public List<Locator> waitForElementsVisible(String xpathLocator) throws Exception {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			// Wait until at least one element becomes visible
			locator.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
					.setTimeout(DEFAULT_TIMEOUT * 1000)); // Playwright expects timeout in milliseconds

			// Collect all visible elements
			int count = locator.count();
			List<Locator> visibleElements = new ArrayList<>();

			for (int i = 0; i < count; i++) {
				Locator element = locator.nth(i);
				if (element.isVisible()) {
					visibleElements.add(element);
				}
			}

			return visibleElements;

		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				throw new Exception(
						"Elements did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + xpathLocator);
			}
			throw e; // rethrow unexpected errors
		}
	}

	/**
	 * Wait for elements to be present in the DOM using an XPath locator.
	 * 
	 * @param xpathLocator XPath of the elements to wait for
	 * @return List of Locator objects once elements are present
	 * @throws Exception
	 * @throws TimeoutException if elements are not present within the default
	 *                          timeout
	 */
	public List<Locator> waitForListElementsSize(String xpathLocator) throws Exception {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			// Wait until at least one element is attached (present in DOM)
			locator.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED)
					.setTimeout(DEFAULT_TIMEOUT * 1000)); // milliseconds

			// Retrieve count and build list of locators
			int count = locator.count();
			List<Locator> elements = new ArrayList<>();
			for (int i = 0; i < count; i++) {
				elements.add(locator.nth(i));
			}

			return elements;

		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				throw new Exception(
						"Elements did not become present within " + DEFAULT_TIMEOUT + " seconds: " + xpathLocator);
			}
			throw e;
		}
	}

	/**
	 * Wait for an element to become invisible (not visible or detached from the
	 * DOM).
	 *
	 * @param xpathLocator XPath of the element to wait for
	 * @return true if the element becomes invisible within the timeout, false
	 *         otherwise
	 */
	public boolean waitForElementInvisible(String xpathLocator) {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			// Wait until the element is either hidden or detached
			locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN)
					.setTimeout(DEFAULT_TIMEOUT * 4000)); // Convert to milliseconds
			return true;
		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				return false;
			}
			throw e; // Unexpected error
		}
	}

	/**
	 * Checks if no elements are present in the DOM matching the given XPath
	 * locator.
	 *
	 * @param xpathLocator XPath of the element(s) to check
	 * @return true if no elements are present, false otherwise
	 */
	public boolean isElementNotPresent(String xpathLocator) {
		Locator locator = page.locator("xpath=" + xpathLocator);
		return locator.count() == 0;
	}

	/**
	 * Waits for the specified text to be present in the element identified by the
	 * XPath locator.
	 *
	 * @param xpathLocator XPath of the element
	 * @param expectedText Text to wait for
	 * @return true if the text is present within the timeout
	 * @throws Exception
	 * @throws TimeoutException if the text does not appear in time
	 */
	public boolean waitForTextPresent(String xpathLocator, String expectedText) throws Exception {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			page.waitForCondition(() -> locator.textContent().trim().contains(expectedText),
					new Page.WaitForConditionOptions().setTimeout(DEFAULT_TIMEOUT * 1000)); // Convert to ms
			return true;
		} catch (PlaywrightException e) {
			throw new Exception("Text '" + expectedText + "' did not appear within " + DEFAULT_TIMEOUT + " seconds");
		}
	}

	/**
	 * Waits for a specific attribute of an element to contain the expected value.
	 *
	 * @param xpathLocator  XPath of the element
	 * @param attribute     Attribute name
	 * @param expectedValue Expected substring value
	 * @return true if the attribute contains the expected value
	 * @throws Exception
	 * @throws TimeoutException if the attribute does not contain the value within
	 *                          the timeout
	 */
	public boolean waitForAttributeContains(String xpathLocator, String attribute, String expectedValue)
			throws Exception {
		Locator locator = page.locator("xpath=" + xpathLocator);
		try {
			page.waitForCondition(() -> {
				String attr = locator.getAttribute(attribute);
				return attr != null && attr.contains(expectedValue);
			}, new Page.WaitForConditionOptions().setTimeout(DEFAULT_TIMEOUT * 1000));
			return true;
		} catch (PlaywrightException e) {
			throw new Exception("Attribute '" + attribute + "' did not contain '" + expectedValue + "' within "
					+ DEFAULT_TIMEOUT + " seconds");
		}
	}

	/**
	 * Waits for all jQuery AJAX calls to complete (i.e., jQuery.active === 0).
	 */
	public void waitForAjaxComplete() {
		try {
			page.waitForCondition(() -> {
				Object result = page.evaluate("() => window.jQuery ? jQuery.active === 0 : true");
				return Boolean.TRUE.equals(result);
			}, new Page.WaitForConditionOptions().setTimeout(DEFAULT_TIMEOUT * 1000));
		} catch (PlaywrightException e) {
			throw new RuntimeException("AJAX calls did not complete within " + DEFAULT_TIMEOUT + " seconds", e);
		}
	}

	/**
	 * Waits for a custom condition using Playwright's polling mechanism.
	 *
	 * @param condition      Custom condition function to evaluate
	 * @param timeoutMessage Custom message for timeout exception
	 * @return The value returned by the condition if successful
	 * @throws Exception
	 */
	public ElementHandle waitForCustomCondition(Supplier<ElementHandle> condition, String timeoutMessage)
			throws Exception {
		long startTime = System.currentTimeMillis();
		long timeoutMillis = DEFAULT_TIMEOUT * 1000;

		while (System.currentTimeMillis() - startTime < timeoutMillis) {
			try {
				ElementHandle result = condition.get();
				if (result != null) {
					return result;
				}
				waitForPollingInterval(250); // polling interval
			} catch (Exception e) {
				throw new RuntimeException("Thread interrupted while waiting for custom condition", e);
			}
		}

		throw new Exception(timeoutMessage);
	}

	/**
	 * Waits for the element located by XPath to be stable (not moving) by checking
	 * its position.
	 * 
	 * @param locator XPath locator of the element
	 * @throws RuntimeException if the element does not stabilize within the max
	 *                          attempts
	 */
	public void waitForElementToBeStable(String locator) {
		Locator element = page.locator("xpath=" + locator);
		int maxAttempts = 10;
		int attempts = 0;
		BoundingBox initialBox = null;
		BoundingBox finalBox;

		try {
			do {
				if (initialBox != null) {
					waitForPollingInterval(100); // wait before next check
				}
				initialBox = element.boundingBox();
				finalBox = element.boundingBox();
				attempts++;
			} while (initialBox == null || finalBox == null || !initialBox.equals(finalBox) && attempts < maxAttempts);

			if (initialBox == null || finalBox == null || !initialBox.equals(finalBox)) {
				throw new RuntimeException("Element did not stabilize within " + maxAttempts + " attempts.");
			}
		} catch (Exception e) {
			throw new RuntimeException("Thread interrupted while waiting for element to stabilize.", e);
		}
	}

	/**
	 * Get XPath of element located by XPath (or any selector)
	 * 
	 * @param locator XPath locator of the element
	 * @return String XPath of the element as computed by JS
	 */
	public String getXPath(String locator) {
		Locator element = page.locator("xpath=" + locator);
		String script = "function getElementXPath(elt) {" + "  var path = '';"
				+ "  for (; elt && elt.nodeType === 1; elt = elt.parentNode) {" + "    var idx = getElementIdx(elt);"
				+ "    var xname = elt.tagName.toLowerCase();" + "    if (idx > 1) xname += '[' + idx + ']';"
				+ "    path = '/' + xname + path;" + "  }" + "  return path;" + "}" + "function getElementIdx(elt) {"
				+ "  var count = 1;" + "  for (var sib = elt.previousSibling; sib; sib = sib.previousSibling) {"
				+ "    if (sib.nodeType === 1 && sib.tagName === elt.tagName) count++;" + "  }" + "  return count;"
				+ "}" + "return getElementXPath(arguments[0]);";

		return (String) page.evaluate(script, element);
	}

	/**
	 * Wait for element to be visible and check if it is disabled
	 * 
	 * @param locator XPath of the element to check
	 * @return true if the element is disabled, false otherwise
	 */
	public boolean isDisabled(String locator) {
		try {
			Locator element = page.locator("xpath=" + locator);
			// Wait for element to be visible
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			// Check if the element is disabled
			return element.isDisabled();
		} catch (PlaywrightException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Wait for element to be visible and check if it is enabled
	 * 
	 * @param locator XPath of the element to check
	 * @return true if the element is enabled, false otherwise
	 */
	public boolean isEnabled(String locator) {
		try {
			Locator element = page.locator("xpath=" + locator);
			// Wait for element to be visible
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			// Check if the element is enabled
			return element.isEnabled();
		} catch (PlaywrightException e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Wait for element to be visible and check if it is selected (checked)
	 * 
	 * @param locator XPath of the element to check
	 * @return true if the element is selected (checked), false otherwise
	 */
	public boolean isSelected(String locator) {
		try {
			Locator element = page.locator("xpath=" + locator);
			// Wait for the element to be visible
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			// Check if the element is selected (checked)
			return element.isChecked();
		} catch (PlaywrightException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean isDisplayed(Locator locator) {
		int attempts = 0;
		while (attempts < 3) {
			try {
				// Wait up to 10 seconds for the locator to be visible
				locator.waitFor();
				return locator.isVisible();
			} catch (TimeoutError e) {
				System.out.println("Element not visible within timeout: " + locator);
				return false;
			} catch (Exception e) {
				// Handle transient errors or locator detachment etc.
				System.out.println("Exception encountered. Retrying... Attempt: " + (attempts + 1));
			}
			attempts++;
		}
		return false; // Return false if element is not stable or visible after retries
	}

	protected String actionMoveToElement(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				Locator element = page.locator("xpath=" + locator);

				// Wait for element to be visible (timeout 10 seconds)
				element.waitFor();

				// Hover over the element
				element.hover();
				System.out.println("Hovered over element: " + locator);

				// Wait briefly to allow tooltip to appear
				waitForDuration(500);

				// Try getting tooltip text from aria-label, title or text content
				String tooltip = element.getAttribute("aria-label");
				if (tooltip == null || tooltip.isEmpty()) {
					tooltip = element.getAttribute("title");
				}
				if (tooltip == null || tooltip.isEmpty()) {
					tooltip = element.textContent();
				}

				tooltip = (tooltip != null) ? tooltip.trim() : "";
				System.out.println("Tooltip text retrieved: '" + tooltip + "'");
				return tooltip;

			} catch (TimeoutError e) {
				throw new RuntimeException("Timeout: Element not visible: " + locator);
			} catch (Exception e) {
				System.out.println("Attempt " + (i + 1) + ": Exception encountered: " + e.getMessage());
				// retry on exceptions
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to retrieve tooltip after multiple retries: " + locator);
	}

	/**
	 * Sends text input to a text field and presses ENTER using Playwright.
	 *
	 * @param locator The XPath locator of the target input field.
	 * @param text    The text to be entered.
	 * @throws RuntimeException if the element cannot be found or interacted with.
	 */
	protected void actionEnter(String locator, String text) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Use Playwright Locator with XPath selector
				Locator element = page.locator("xpath=" + locator);

				// Wait for element to be visible and enabled (ready for input)
				element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10_000));

				// Optionally highlight element - you can implement this if you want
				// highlightElement(element);

				// Focus the element
				element.focus();

				// Fill the text (this clears existing text by default)
				element.fill(text);

				// Press Enter key
				element.press("Enter");

				System.out.println("Entered text: '" + text + "' and pressed ENTER on element: " + locator);
				return; // Success, exit method

			} catch (PlaywrightException e) {
				System.out.println("Attempt " + (i + 1) + ": Exception encountered: " + e.getMessage());
				// retry
			}

			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException("Thread interrupted while retrying actionEnter for element: " + locator);
			}
		}

		throw new RuntimeException("Failed to enter text and press ENTER after multiple retries: " + locator);
	}

	/**
	 * Clears the text inside an input field by selecting all content and deleting
	 * it using Playwright.
	 *
	 * @param locator The XPath locator of the target input field.
	 * @return true if the text box was successfully cleared, false otherwise.
	 */
	protected boolean clearSelectAllTextBoxInActions(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				Locator element = page.locator("xpath=" + locator);

				// Wait for element to be visible and enabled
				element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10_000));

				// Focus the element
				element.focus();

				// Select all text (Ctrl/Command + A) and delete it (Backspace)
				// Use platform-appropriate modifier key (Mac: Meta, others: Control)
				String modifierKey = System.getProperty("os.name").toLowerCase().contains("mac") ? "Meta" : "Control";

				element.press(modifierKey + "+a");
				element.press("Backspace");

				// Verify the field is cleared
				String value = element.inputValue();
				if (value.isEmpty()) {
					System.out.println("Successfully cleared text box: " + locator);
					return true;
				}

			} catch (PlaywrightException e) {
				System.out.println("Attempt " + (i + 1) + ": Exception encountered: " + e.getMessage());
			}

			waitForRetry(i + 1, 500);
		}

		System.err.println("Failed to clear text box after multiple retries: " + locator);
		return false;
	}

	/**
	 * Scrolls smoothly to an element using JavaScript, with multiple fallback
	 * mechanisms.
	 *
	 * @param locator The XPath locator of the target element.
	 * @throws RuntimeException if the element cannot be found or scrolled to.
	 * 
	 * @author manoj
	 */
	public void scrollingElement(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait for element to be visible
				Locator element = page.locator("xpath=" + locator);
				element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));

				// First Attempt: Smooth Scrolling
				page.evaluate("el => el.scrollIntoView({behavior: 'smooth', block: 'center'})", element);

				// Wait briefly to allow UI to settle
				waitForDuration(500);

				// Check if element is in viewport
				Boolean inViewport = (Boolean) page.evaluate("el => {" + "const rect = el.getBoundingClientRect();"
						+ "return (" + "rect.top >= 0 && " + "rect.left >= 0 && "
						+ "rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) && "
						+ "rect.right <= (window.innerWidth || document.documentElement.clientWidth)" + ");" + "}",
						element);

				if (!inViewport) {
					System.out.println("Element not fully in viewport, retrying with manual scroll...");
					page.evaluate("el => window.scrollBy(0, el.getBoundingClientRect().top - 100)", element);
				}

				System.out.println("Scrolled to element: " + locator);
				return;

			} catch (PlaywrightException e) {
				System.out.println("Attempt " + (i + 1) + ": Playwright exception encountered. Retrying...");
			} catch (Exception e) {
				throw new RuntimeException("Unexpected error while scrolling: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to scroll to element after multiple retries: " + locator);
	}

	/**
	 * Checks if the element is within the viewport.
	 *
	 * @param locator The Playwright Locator for the element.
	 * @return true if element is in viewport, false otherwise.
	 */
	public boolean isElementInViewport(Locator locator) {
		return (Boolean) page.evaluate("el => {" + "const rect = el.getBoundingClientRect();" + "return ("
				+ "rect.top >= 0 && rect.bottom <= (window.innerHeight || document.documentElement.clientHeight)" + ");"
				+ "}", locator);
	}

	/**
	 * Scrolls smoothly to an element using JavaScript.
	 *
	 * @param locator The XPath locator of the target element.
	 * @throws RuntimeException if the element cannot be found or scrolled to.
	 * 
	 * @author Your Name
	 */
	public void scrollingToElement(String locator) {
		int retryCount = 3;
		Locator element = page.locator("xpath=" + locator);

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait for the element to be attached and visible
				element.waitFor(new Locator.WaitForOptions().setTimeout(10000).setState(WaitForSelectorState.VISIBLE));

				// Scroll into view smoothly using JavaScript evaluate
				page.evaluate("el => el.scrollIntoView({behavior: 'smooth', block: 'center'})", element);

				System.out.println("Scrolled to element: " + locator);
				return;
			} catch (PlaywrightException e) {
				System.out.println("Attempt " + (i + 1) + ": Error while scrolling. Retrying...");
			}

			// Wait before retrying
			waitForRetry(i + 1, 500);
		}

		throw new RuntimeException("Failed to scroll to element after multiple retries: " + locator);
	}

	/**
	 * Waits for an element to be visible and then clicks it.
	 * 
	 * @param locator The XPath locator of the element.
	 * @return true if click succeeds, false otherwise.
	 */
	public boolean waitForAndClick(String locator) {
		try {
			Locator element = page.locator("xpath=" + locator);
			// Wait for the element to be visible
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));

			// Click the element
			element.click();
			return true;
		} catch (PlaywrightException e) {
			System.err.println("Failed to wait for and click element: " + locator + " | " + e.getMessage());
			return false;
		}
	}

	public Locator chooseProjectLocator(String projectName) {
		return page.locator("xpath=//div[contains(text(),'" + projectName + "')]");
	}

	public boolean catalogFileUpload(String catalog) {
		try {
			// Convert the string path to a Path object
			Path filePath = Paths.get(catalog);
			// Upload the file using setInputFiles
			Locator fileInput = page.locator(Commerce_Workspace_Locators.productCatalogueFileUpload);
			fileInput.setInputFiles(filePath);
			logger.info("contentTag Product Catalogue is added!!!!!");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean importIntentEntities(String filePath) {
		try {
			// Convert String to Path
			Path path = Paths.get(filePath);

			// Locate file input element and upload file
			Locator fileInput = page.locator(Import_Export_Intent_Entities_Locators.importExportFileUpload);
			fileInput.setInputFiles(path);

			logger.info("Intent entities file uploaded successfully!");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public String workspaceStatusMethodWithDeletionPopup() {
		String statusWorkspace = "";

		try {
			// Wait and click the Save & Train button
			page.waitForSelector(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train).click();

			// Wait for the confirmation popup and confirm deletion
			page.waitForSelector(Training_Audit_Locators.saveTrainContentDeletionConfirmationPopup);
			page.waitForSelector(Training_Audit_Locators.saveTrainDeletionConfirmationPopupConfirmButton).click();

			// Try to close the toast message if it appears
			try {
				page.waitForSelector(Generic_Workspace_Locators.status_Inprogress_Toast_Message,
						new Page.WaitForSelectorOptions().setTimeout(3000));
				page.click(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon);
			} catch (PlaywrightException e) {
				System.out.println("Toast message did not appear. Continuing...");
			}

			// Wait for the status to appear and loop until it's not "In Progress"
			while (true) {
				Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = statusLocator.textContent().trim();

				if (!statusWorkspace.equals("In Progress")) {
					break;
				}

				page.waitForTimeout(2000); // polling interval
			}

			if (statusWorkspace.equals("Ready")) {
				return "Ready";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	/**
	 * Enhanced workspace status method with improved element detection Uses
	 * specific selectors to avoid strict mode violations
	 * 
	 * @return The final workspace status
	 */
	public String workspaceStatusMethod() {
		String statusWorkspace = "Unknown";
		try {
			logger.info("Starting workspace status check...");

			// Click Save & Train button
			page.getByTestId(generic_Workspace_Creation_Logic_Locators.saveTrainButton).click();
			logger.info("Clicked Save & Train button");

			// Try to click Close button if it exists, but don't fail if it doesn't
			try {
				Locator closeButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close"));
				if (closeButton.count() > 0 && closeButton.isVisible()) {
					closeButton.click();
					logger.info("Clicked Close button");
				} else {
					logger.info("Close button not found or not visible, continuing...");
				}
			} catch (Exception e) {
				logger.info("Close button not available, continuing with status check: " + e.getMessage());
			}

			// Wait a bit for the status to update
			page.waitForTimeout(2000);

			// Strategy 1: Try to find status in workspace header
			Locator statusLocator = null;
			Locator readyLocator = null;

			try {
				statusLocator = page.getByTestId("workspace-header").getByText("In Progress");
				readyLocator = page.getByTestId("workspace-header").getByText("Ready");
			} catch (Exception e) {
				logger.debug("Strategy 1 failed: {}", e.getMessage());
			}

			// Strategy 2: If Strategy 1 fails, try broader search
			if (statusLocator == null || readyLocator == null) {
				try {
					statusLocator = page.getByText("In Progress");
					readyLocator = page.getByText("Ready");
					logger.info("Using Strategy 2 for status detection");
				} catch (Exception e) {
					logger.debug("Strategy 2 failed: {}", e.getMessage());
				}
			}

			// Strategy 3: If still not found, try by role
			if (statusLocator == null || readyLocator == null) {
				try {
					statusLocator = page.getByRole(AriaRole.STATUS).getByText("In Progress");
					readyLocator = page.getByRole(AriaRole.STATUS).getByText("Ready");
					logger.info("Using Strategy 3 for status detection");
				} catch (Exception e) {
					logger.debug("Strategy 3 failed: {}", e.getMessage());
				}
			}

			// Strategy 4: Try to find any element containing the status text
			if (statusLocator == null || readyLocator == null) {
				try {
					statusLocator = page.locator("text=In Progress");
					readyLocator = page.locator("text=Ready");
					logger.info("Using Strategy 4 for status detection");
				} catch (Exception e) {
					logger.debug("Strategy 4 failed: {}", e.getMessage());
				}
			}

			int retries = 100; // total 30 retries * 3s = 90 seconds
			while (retries-- > 0) {
				try {
					// Check for Ready status first
					if (readyLocator != null && readyLocator.count() > 0 && readyLocator.isVisible()) {
						statusWorkspace = "Ready";
						logger.info("Workspace status: Ready");
						break;
					}
					// Check for In Progress status
					else if (statusLocator != null && statusLocator.count() > 0 && statusLocator.isVisible()) {
						logger.info("Status: In Progress... waiting (retries left: {})", retries);
					}
					// If neither is found, try a broader search
					else {
						// Try to find any status text on the page
						Locator anyStatus = page.locator("text=/.*(Ready|In Progress|Failed|Error).*/i");
						if (anyStatus.count() > 0) {
							String statusText = anyStatus.first().innerText();
							logger.info("Found status text: {}", statusText);
							if (statusText.contains("Ready")) {
								statusWorkspace = "Ready";
								logger.info("Workspace status: Ready (from broad search)");
								break;
							} else if (statusText.contains("In Progress")) {
								logger.info("Status: In Progress (from broad search)... waiting");
							} else if (statusText.contains("Failed") || statusText.contains("Error")) {
								statusWorkspace = "Failed";
								logger.error("Workspace status: Failed/Error");
								break;
							}
						} else {
							logger.info("Status: Waiting for update... (retries left: {})", retries);
						}
					}
				} catch (Exception e) {
					logger.warn("Error checking status, retrying: {}", e.getMessage());
				}
				page.waitForTimeout(3000); // Wait 3 seconds before retrying
			}

			// Try to click Close button again if it exists, but don't fail if it doesn't
			try {
				Locator closeButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close"));
				if (closeButton.count() > 0 && closeButton.isVisible()) {
					closeButton.click();
					logger.info("Clicked Close button after status check");
				} else {
					logger.info("Close button not found after status check, continuing...");
				}
			} catch (Exception e) {
				logger.info("Close button not available after status check: {}", e.getMessage());
			}

		} catch (Exception e) {
			logger.error("[workspaceStatusMethod] Exception occurred: {}", e.getMessage(), e);
			statusWorkspace = "Error";
		}

		logger.info("Final workspace status: {}", statusWorkspace);
		return statusWorkspace;
	}

	public String workspaceIntentStatusMethod() {
		String statusWorkspace = "Unknown";
		try {
			System.out.println("[workspaceStatusMethod] Starting Save & Train workflow...");

			Locator statusLocator = page.locator("text=In Progress");
			Locator readyLocator = page.locator("text=Ready");
			int retries = 30;
			while (retries-- > 0) {
				if (readyLocator.isVisible()) {
					statusWorkspace = "Ready";
					System.out.println("[workspaceStatusMethod] Status: Ready");
					break;
				} else if (statusLocator.isVisible()) {
					System.out.println("[workspaceStatusMethod] Status: In Progress (retrying...)");
					page.waitForTimeout(3000);
				} else {
					System.out.println("[workspaceStatusMethod] Status: Not found or Unknown");
					page.waitForTimeout(3000);
				}
			}
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
		} catch (Exception e) {
			System.err.println("[workspaceStatusMethod] Exception occurred: " + e.getMessage());
			e.printStackTrace();
			statusWorkspace = "Error";
		}
		return statusWorkspace;
	}

	public String workspaceEntityStatusMethod() {
		String statusWorkspace = "Unknown";
		try {
			System.out.println("[workspaceStatusMethod] Starting Save & Train workflow...");
			page.getByTestId("save-and-train-entity").click();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
			Locator statusLocator = page.locator("text=In Progress");
			Locator readyLocator = page.locator("text=Ready");
			int retries = 30;
			while (retries-- > 0) {
				if (readyLocator.isVisible()) {
					statusWorkspace = "Ready";
					System.out.println("[workspaceStatusMethod] Status: Ready");
					break;
				} else if (statusLocator.isVisible()) {
					System.out.println("[workspaceStatusMethod] Status: In Progress (retrying...)");
					page.waitForTimeout(3000);
				} else {
					System.out.println("[workspaceStatusMethod] Status: Not found or Unknown");
					page.waitForTimeout(3000);
				}
			}
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
		} catch (Exception e) {
			System.err.println("[workspaceStatusMethod] Exception occurred: " + e.getMessage());
			e.printStackTrace();
			statusWorkspace = "Error";
		}
		return statusWorkspace;
	}

	/**
	 * Handles workspace Save & Train with catalog upload confirmation and monitors
	 * status. Clicks Skip if status becomes "Ready".
	 *
	 * @return Final status of the workspace.
	 */
	public String workspaceStatusMethodWithProceedOption() {
		String statusWorkspace = "";
		try {
			logger.info("Starting workspace status monitoring with Skip button detection...");

			if (page.getByTestId("save-&-train-content-btn").isVisible()) {
				page.getByTestId("save-&-train-content-btn").click();
				if (page.getByTestId("ai_autobot_create_category_btn").isVisible()) {
					page.getByTestId("ai_autobot_create_category_btn").click();
					page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
				}
			}

			// Step 3: Wait for status to change with polling
			Locator statusLocator = page.locator("text=In Progress");
			Locator readyLocator = page.locator("text=Ready");
			int retries = 30;
			while (retries-- > 0) {
				if (readyLocator.isVisible()) {
					statusWorkspace = "Ready";
					System.out.println("[workspaceStatusMethod] Status: Ready");
					break;
				} else if (statusLocator.isVisible()) {
					System.out.println("[workspaceStatusMethod] Status: In Progress (retrying...)");
					page.waitForTimeout(3000);
				} else {
					System.out.println("[workspaceStatusMethod] Status: Not found or Unknown");
					page.waitForTimeout(3000);
				}
			}
			page.waitForTimeout(2000);
			page.getByTestId("ai_autobot_skip_review_btn").click();

			// Also check status for any changes
			if (isVisible(Generic_Workspace_Locators.workspace_Status)) {
				statusWorkspace = page.locator(Generic_Workspace_Locators.workspace_Status).textContent().trim();
				logger.debug("Current workspace status: {}", statusWorkspace);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return statusWorkspace;
	}

	/**
	 * Handles navigation through the Review Intent popup in the Commerce workspace.
	 *
	 * @return true if navigation to Q&A title is successful; false otherwise.
	 */
	public boolean review_Intent_Navigation() {
		try {
			if (page.locator(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Intent_popup).isVisible()) {
				page.locator(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Intent_Button).click();

				if (page.locator(Commerce_Workspace_Locators.create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title)
						.isVisible()) {
					return true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * Skips the Review Intent popup in the Commerce workspace.
	 *
	 * @return true if skip button is clicked successfully; false otherwise.
	 */
	public boolean review_Intent_Skip_Navigation() {
		try {
			if (page.locator(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Intent_popup).isVisible()) {
				page.locator(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Skip_Button).click();
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public String workspaceStatusMethodWithProceedOptionFailed() throws InterruptedException {
		String statusWorkspace = "";
		try {
			page.waitForSelector(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train).scrollIntoViewIfNeeded();
			page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train).click();

			page.waitForSelector(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			logger.info("Catalog upload confirmation popup proceed button is displayed!");
			page.locator(
					Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					.click();

			Thread.sleep(3000); // Optional: consider replacing with proper wait
			statusWorkspace = page.locator(Generic_Workspace_Locators.workspace_Status).innerText();

			while (statusWorkspace.equals("In Progress")) {
				page.waitForTimeout(2000); // implicit wait simulation
				statusWorkspace = page.locator(Generic_Workspace_Locators.workspace_Status).innerText();
			}

			if (statusWorkspace.equals("Failed")) {
				logger.info("Workspace status is Failed.");
				return "Failed";
			}
		} catch (Exception e) {
			logger.info("Exception occurred while handling workspace status: " + e.getMessage());
			e.printStackTrace();
			return "Exception_Failed";
		}
		return statusWorkspace;
	}

	public String workspaceStatusMethodWithProceedOptionWithoutReviewSkip() throws InterruptedException {
		String statusWorkspace = "";

		try {
			// Step 1: Click Save & Train
			page.waitForSelector(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train).scrollIntoViewIfNeeded();
			page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train).click();
			page.waitForTimeout(2000); // simulate implicit wait or replace with custom wait

			// Step 2: Handle Confirmation Popup
			page.waitForSelector(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			logger.info("Catalog upload confirmation popup is displayed. Clicking Proceed...");
			page.locator(
					Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					.click();
			page.waitForTimeout(3000); // Ideally use dynamic wait

			// Step 3: Monitor Workspace Status
			page.waitForSelector(Generic_Workspace_Locators.workspace_Status,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			statusWorkspace = page.locator(Generic_Workspace_Locators.workspace_Status).innerText();

			while ("In Progress".equalsIgnoreCase(statusWorkspace)) {
				logger.info("Workspace status: In Progress. Waiting...");
				page.waitForTimeout(2000); // short wait before checking again
				statusWorkspace = page.locator(Generic_Workspace_Locators.workspace_Status).innerText();
			}

			// Step 4: Final Status Check
			if ("Ready".equalsIgnoreCase(statusWorkspace)) {
				logger.info("Workspace status is 'Ready'.");
				page.waitForTimeout(1000);
			} else {
				logger.info("Workspace status is: " + statusWorkspace);
			}

		} catch (Exception e) {
			logger.info("Exception during workspace status check (no review skip): " + e.getMessage());
			e.printStackTrace();
			statusWorkspace = "Exception_Failed";
		}

		return statusWorkspace;
	}

	public boolean getTheFileFromPath(String fileNameToFind) {
		File folder = new File("/Users/manoj.kr/Downloads/");
		File[] listOfFiles = folder.listFiles();
		if (listOfFiles == null) {
			System.out.println("Directory does not exist or is not a directory.");
			return false;
		}
		for (File file : listOfFiles) {
			if (file.isFile()) {
				if (file.getName().equalsIgnoreCase(fileNameToFind)) {
					System.out.println("File Found: " + file.getName());
					return true;
				}
			}
		}
		System.out.println("File not found: " + fileNameToFind);
		return false;
	}

	public String fileFormat(String fileNames) {
		String filePath = System.getProperty("user.dir") + "/Downloads/" + fileNames;
		Path path = Paths.get(filePath);
		String fileName = path.getFileName().toString();
		System.out.println("File Name: " + fileName);
		String fileExtension = "";
		int dotIndex = fileName.lastIndexOf('.');
		if (dotIndex != -1 && dotIndex < fileName.length() - 1) {
			fileExtension = fileName.substring(dotIndex + 1);
		}
		return fileExtension;
	}

	public boolean maxDepthOfScraping(String option) throws InterruptedException, IOException {
		try {
			page.waitForTimeout(1000); // Simulate waitConditionImplicit

			logger.info("maxDepthScrappingLabel is displayed!!!!!!");
			page.locator(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown).click();

			Locator options = page
					.locator(Generic_Workspace_Locators.ListElementmaxDepthScrappingLabel_Dropdown_Values);
			int count = options.count();

			for (int i = 0; i < count; i++) {
				String text = options.nth(i).innerText().trim();
				if (!text.isEmpty() && text.equalsIgnoreCase(option)) {
					logger.info("maxDepthScrappingLabel_Dropdown_Values is displayed!!!!!!");
					options.nth(i).click();
					break;
				}
			}

			// Press Escape key to close dropdown if needed
			page.keyboard().press("Escape");

			logger.info("WebScrapping depth is selected !!!!!!!");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public String[] csvRead() throws IOException {
		String[] columns = null;
		try {
			BufferedReader br = new BufferedReader(
					new FileReader("/Users/manoj.kr/Documents/abb_automation/Downloads/teach_sample_csv.csv"));
			String header = br.readLine();
			if (header != null) {
				columns = header.split(",");
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return columns;
	}

	public void waitConditionImplicit() {
		page.waitForTimeout(1000); // pauses for 1000 ms
	}

	public void fluentWaitCondition(String selector) {
		// Wait up to 180 seconds for the element to be visible and enabled (clickable)
		page.waitForSelector(selector, new Page.WaitForSelectorOptions().setTimeout(180_000) // 180 seconds timeout
				.setState(WaitForSelectorState.VISIBLE)); // waits until element is visible

		// Click the element once it is ready
		page.click(selector);
	}

	public String selectContentTag(String selector, String tagName) {
		String value = "";
		try {
			// Get all matching elements
			Locator elements = page.locator(selector);

			int count = elements.count();
			for (int i = 0; i < count; i++) {
				String text = elements.nth(i).textContent().trim();
				if (text.equalsIgnoreCase(tagName)) {
					value = text;
					elements.nth(i).click();
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;
	}

	public void scrollingToElement(Locator element) {
		// Scrolls the element into view
		element.scrollIntoViewIfNeeded();
	}

	public boolean escButton() {
		try {
			page.keyboard().press("Escape");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void clearTextBoxInActions(Locator locator) {
		try {
			// Move cursor to the end of the input
			locator.press("End");

			// Get current value length
			String currentValue = locator.inputValue();
			int length = currentValue.length();

			// Press Backspace `length` times to clear
			for (int i = 0; i < length; i++) {
				locator.press("Backspace");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void clearTextBox(Locator locator) {
		try {
			locator.fill(""); // Clears the input immediately
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean clearTextBoxInActions(String locator) {
		try {
			Locator element = page.locator(locator);

			// Keep clearing until input is empty
			while (!element.inputValue().isEmpty()) {
				element.press("Meta+A"); // Command+A on Mac or Ctrl+A on Windows/Linux
				element.press("Backspace"); // Delete selected text
			}

			// Validate if the text box is empty
			return element.inputValue().isEmpty();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//	public void clearSelectAllTextBoxInActions(Locator element) {
//		try {
//			while (!element.inputValue().isEmpty()) {
//				element.press("Home"); // Move cursor to start
//				element.press("Shift+ArrowDown"); // Select from cursor downwards (simulate SHIFT + DOWN)
//				element.press("Backspace"); // Delete selected text
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	public String actionMoveToElement(Locator element) {
		try {
			element.hover(); // Move mouse to the element
			// Retrieve the aria-label attribute
			String toolTipMessage = element.getAttribute("aria-label");
			return toolTipMessage != null ? toolTipMessage : "";
		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}
	}

	public void actionEnter(Locator element, String text) {
		try {
			element.fill(text); // Fill the text input with given text
			element.press("Enter"); // Press Enter key
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void scrollToBottomOfPage(Page page) {
		page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
	}

	public String getTodayDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd_MM_yyyy");
		LocalDate today = LocalDate.now();
		return today.format(formatter);
	}

	public static String getFormattedCurrentDateTime() {
		LocalDateTime now = LocalDateTime.now();

		int day = now.getDayOfMonth();
		String dayWithSuffix = getDayWithSuffix(day);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM_yyyy_HH_mm");
		String formattedDate = now.format(formatter);

		return dayWithSuffix + "_" + formattedDate;
	}

	public static String getDayWithSuffix(int day) {
		if (day >= 11 && day <= 13) {
			return day + "th";
		}
		switch (day % 10) {
		case 1:
			return day + "st";
		case 2:
			return day + "nd";
		case 3:
			return day + "rd";
		default:
			return day + "th";
		}
	}

	public String textGenerator() {
		String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		Random random = new Random();
		StringBuilder sb = new StringBuilder(10);
		for (int i = 0; i < 10; i++) {
			int randomIndex = random.nextInt(CHARACTERS.length());
			char randomChar = CHARACTERS.charAt(randomIndex);
			sb.append(randomChar);
		}
		return sb.toString();
	}

	public String chooseProject(String projectName) {
		return "//div[normalize-space(text())='" + projectName + "']";

	}

	public String switchToProject(String prj) {
		String returnMessage = "";
		try {
			// Wait for the project dropdown to be visible and click it
			page.locator(Generic_Workspace_Locators.unified_Project_Drop_Down)
					.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			page.locator(Generic_Workspace_Locators.unified_Project_Drop_Down).click();

			// Click the project option (assuming chooseProject returns a locator string)
			page.locator(chooseProject(prj)).click();

			returnMessage = prj;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return returnMessage;
	}

//	public String navigateToBotStudioAiAdmin() {
//		String returnMessage = "";
//		try {
//			logger.info("[NAV] Attempting to navigate to Bot Studio and AI Admin tabs...");
//
//			// Wait for Bot Studio tab to be visible and enabled
//			Locator botStudioTab = page.locator(Generic_Workspace_Locators.unified_Project_Bot_Studio);
//			Locator aiAdminTab = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);
//
//			// If AI Admin is not visible, click Bot Studio first
//			if (!aiAdminTab.isVisible()) {
//				logger.info("[NAV] AI Admin tab not visible, clicking Bot Studio tab...");
//				botStudioTab
//						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//				botStudioTab.scrollIntoViewIfNeeded();
//				boolean clicked = false;
//				for (int i = 0; i < 3; i++) {
//					try {
//						botStudioTab.click();
//						clicked = true;
//						logger.info("[NAV] Clicked Bot Studio tab on attempt {}", i + 1);
//						break;
//					} catch (Exception e) {
//						logger.warn("[NAV] Failed to click Bot Studio tab on attempt {}: {}", i + 1, e.getMessage());
//						page.waitForTimeout(1000);
//					}
//				}
//				if (!clicked) {
//					throw new RuntimeException("Failed to click on Bot Studio tab after retries");
//				}
//			}
//
//			// Wait for AI Admin tab to be visible and enabled
//			aiAdminTab.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//			aiAdminTab.scrollIntoViewIfNeeded();
//			boolean aiAdminClicked = false;
//			for (int i = 0; i < 3; i++) {
//				try {
//					aiAdminTab.click();
//					aiAdminClicked = true;
//					logger.info("[NAV] Clicked AI Admin tab on attempt {}", i + 1);
//					break;
//				} catch (Exception e) {
//					logger.warn("[NAV] Failed to click AI Admin tab on attempt {}: {}", i + 1, e.getMessage());
//					page.waitForTimeout(1000);
//				}
//			}
//			if (!aiAdminClicked) {
//				throw new RuntimeException("Failed to click on AI Admin tab after retries");
//			}
//
//			// Wait for Home Page element to be visible
//			Locator homePage = page.locator(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page);
//			homePage.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//			returnMessage = homePage.textContent().trim();
//			logger.info("[NAV] Successfully navigated to AI Admin. Home page text: {}", returnMessage);
//		} catch (Exception e) {
//			logger.error("[NAV] Exception during navigation to Bot Studio/AI Admin: {}", e.getMessage(), e);
//			throw new RuntimeException("Failed to navigate to Bot Studio/AI Admin: " + e.getMessage(), e);
//		}
//		return returnMessage;
//	}

	public String navigateToBotStudioAiAdmin() {
		String returnMessage = "";
		try {
			logger.info("[NAV] Attempting to navigate to Bot Studio and AI Admin tabs...");

			Locator botStudioTab = page.locator(Generic_Workspace_Locators.unified_Project_Bot_Studio);
			Locator aiAdminTab = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);

			// Check if AI Admin is present and visible
			boolean aiAdminVisible = aiAdminTab.count() > 0 && aiAdminTab.isVisible();

			if (!aiAdminVisible) {
				logger.info("[NAV] AI Admin tab not visible, clicking Bot Studio tab first...");

				botStudioTab
						.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(15000));
				botStudioTab.scrollIntoViewIfNeeded();

				boolean clicked = false;
				for (int i = 0; i < 3; i++) {
					try {
						botStudioTab.click();
						logger.info("[NAV] Clicked Bot Studio tab on attempt {}", i + 1);

						// Wait for AI Admin to appear
						aiAdminTab.waitFor(
								new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));

						clicked = true;
						break;
					} catch (Exception e) {
						logger.warn("[NAV] Failed to click Bot Studio tab on attempt {}: {}", i + 1, e.getMessage());
						page.waitForTimeout(1000);
					}
				}
				if (!clicked) {
					throw new RuntimeException("Failed to click on Bot Studio tab after retries");
				}
			}

			// Now AI Admin should be visible
			aiAdminTab.scrollIntoViewIfNeeded();
			boolean aiAdminClicked = false;
			for (int i = 0; i < 3; i++) {
				try {
					aiAdminTab.click();
					aiAdminClicked = true;
					logger.info("[NAV] Clicked AI Admin tab on attempt {}", i + 1);
					break;
				} catch (Exception e) {
					logger.warn("[NAV] Failed to click AI Admin tab on attempt {}: {}", i + 1, e.getMessage());
					page.waitForTimeout(1000);
				}
			}
			if (!aiAdminClicked) {
				throw new RuntimeException("Failed to click on AI Admin tab after retries");
			}

			// Verify Home Page is loaded
			Locator homePage = page.locator(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page);
			homePage.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(15000));
			returnMessage = homePage.textContent().trim();
			logger.info("[NAV] Successfully navigated to AI Admin. Home page text: {}", returnMessage);

		} catch (Exception e) {
			logger.error("[NAV] Exception during navigation to Bot Studio/AI Admin: {}", e.getMessage(), e);
			throw new RuntimeException("Failed to navigate to Bot Studio/AI Admin: " + e.getMessage(), e);
		}
		return returnMessage;
	}

	public void navigateToBotStudioAiAdminTeachScreen() {
		try {
			// Small wait similar to waitConditionImplicit()
			page.waitForTimeout(1000);

			// Click the Teach Tab when ready
			page.locator(Generic_Workspace_Locators.unified_Project_Teach_Tab).click();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void changingProject(String projectName) {
		try {
			// Send ESC key to close any modal/popups
			page.keyboard().press("Escape");

			// Small wait (like waitConditionImplicit)
			page.waitForTimeout(1000);

			// Switch project
			switchToProject(projectName);

			// Navigate to AI Admin
			navigateToBotStudioAiAdmin();

			// Click AI Admin tab/button
			page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin).click();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void projectSelect(String projectName) {
		try {
			// Send ESC key to close any modal/popups
			page.keyboard().press("Escape");
			// Small wait (like waitConditionImplicit)
			page.waitForTimeout(1000);
			// Switch project
			switchToProject(projectName);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String workspaceCreation() {
		String workspaceName = "Auto" + textGenerator();

		try {
			// Click AI Admin tab if visible
//			Locator aiAdmin = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);
//			if (aiAdmin.isVisible()) {
//				aiAdmin.click();
//			}

			// Click Create Workspace button
			Locator createWorkspaceBtn = page.locator(Generic_Workspace_Locators.createWorkspaceButton);
			if (createWorkspaceBtn.isVisible()) {
				createWorkspaceBtn.click();
			}

			// Select generic template
			Locator genericTemplate = page.locator(Generic_Workspace_Locators.genericTemplate);
			if (genericTemplate.isVisible()) {
				genericTemplate.click();
			}

			// Wait for success message after creation
			Locator successMsg = page.locator(Generic_Workspace_Locators.createWorkspaceSuccessMessage);
			successMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			// Click edit icon
			Locator editIcon = page.locator(Generic_Workspace_Locators.workspaceEditIcon);
			editIcon.click();

			// Clear text box and enter new workspace name
			Locator editField = page.locator(Generic_Workspace_Locators.workspaceEditField);
			editField.fill(""); // Clear existing text
			editField.type(workspaceName);

			// Click check icon to save
			Locator checkIcon = page.locator(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
			checkIcon.click();

			// Wait for name change success message and click to close
			Locator nameChangeSuccessMsg = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage);
			nameChangeSuccessMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			nameChangeSuccessMsg.click();

			Locator toastClose = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose);
			toastClose.click();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return workspaceName;
	}

	public String workspaceCommerceCreation() {
		String workspaceName = "Auto" + textGenerator();

		try {
			Locator aiAdmin = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);
			if (aiAdmin.isVisible()) {
				aiAdmin.click();
			}

			Locator createWorkspaceBtn = page.locator(Generic_Workspace_Locators.createWorkspaceButton);
			if (createWorkspaceBtn.isVisible()) {
				createWorkspaceBtn.click();
			}

			Locator commerceTemplate = page.locator(Generic_Workspace_Locators.commerceTemplate);
			if (commerceTemplate.isVisible()) {
				commerceTemplate.click();
			}

			Locator successMsg = page.locator(Generic_Workspace_Locators.createWorkspaceSuccessMessage);
			successMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			Locator editIcon = page.locator(Generic_Workspace_Locators.workspaceEditIcon);
			editIcon.click();

			Locator editField = page.locator(Generic_Workspace_Locators.workspaceEditField);
			editField.fill(""); // Clear existing text
			editField.type(workspaceName);

			Locator checkIcon = page.locator(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
			checkIcon.click();

			Locator nameChangeSuccessMsg = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage);
			nameChangeSuccessMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			nameChangeSuccessMsg.click();

			Locator toastClose = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose);
			toastClose.click();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return workspaceName;
	}

	public String workspaceCreation(String workspaceName) {
		try {
			Locator aiAdmin = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);
			if (aiAdmin.isVisible()) {
				aiAdmin.click();
			}

			Locator createWorkspaceBtn = page.locator(Generic_Workspace_Locators.createWorkspaceButton);
			if (createWorkspaceBtn.isVisible()) {
				createWorkspaceBtn.click();
			}

			Locator genericTemplate = page.locator(Generic_Workspace_Locators.genericTemplate);
			if (genericTemplate.isVisible()) {
				genericTemplate.click();
			}

			Locator successMsg = page.locator(Generic_Workspace_Locators.createWorkspaceSuccessMessage);
			successMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			Locator editIcon = page.locator(Generic_Workspace_Locators.workspaceEditIcon);
			if (editIcon.isVisible()) {
				editIcon.click();
			}

			Locator editField = page.locator(Generic_Workspace_Locators.workspaceEditField);
			editField.fill(""); // clear existing text
			editField.type(workspaceName);

			Locator checkIcon = page.locator(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
			if (checkIcon.isVisible()) {
				checkIcon.click();
			}

			Locator nameChangeSuccessMsg = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage);
			nameChangeSuccessMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			nameChangeSuccessMsg.click();

			Locator toastClose = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose);
			toastClose.click();

			// small wait to stabilize UI if needed
			page.waitForTimeout(500);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return workspaceName;
	}

	public String workspaceCommerceCreation(String workspaceName) {
		try {
			Locator aiAdmin = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);
			if (aiAdmin.isVisible()) {
				aiAdmin.click();
			}

			Locator createWorkspaceBtn = page.locator(Generic_Workspace_Locators.createWorkspaceButton);
			if (createWorkspaceBtn.isVisible()) {
				createWorkspaceBtn.click();
			}

			Locator commerceTemplate = page.locator(Generic_Workspace_Locators.commerceTemplate);
			if (commerceTemplate.isVisible()) {
				commerceTemplate.click();
			}

			Locator successMsg = page.locator(Generic_Workspace_Locators.createWorkspaceSuccessMessage);
			successMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			Locator editIcon = page.locator(Generic_Workspace_Locators.workspaceEditIcon);
			if (editIcon.isVisible()) {
				editIcon.click();
			}

			Locator editField = page.locator(Generic_Workspace_Locators.workspaceEditField);
			editField.fill(""); // Clear the text box
			editField.type(workspaceName);

			Locator checkIcon = page.locator(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
			if (checkIcon.isVisible()) {
				checkIcon.click();
			}

			Locator nameChangeSuccessMsg = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage);
			nameChangeSuccessMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			nameChangeSuccessMsg.click();

			Locator toastClose = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose);
			toastClose.click();

			page.waitForTimeout(500); // small wait to stabilize UI if needed

		} catch (Exception e) {
			e.printStackTrace();
		}
		return workspaceName;
	}

//	public boolean contentTabNavigation() {
//		try {
//			Locator entitiesTab = page.locator(tabSelection("Entities"));
//			if (!entitiesTab.isVisible())
//				return false;
//			entitiesTab.click();
//
//			Locator contentTab = page.locator(tabSelection("Content"));
//			if (!contentTab.isVisible())
//				return false;
//			contentTab.click();
//
//			return true;
//		} catch (Exception e) {
//			e.printStackTrace();
//			return false;
//		}
//	}

	public String getText(Page page, String locator) {
		return page.locator("xpath=" + locator).innerText().trim();
	}

	public String ContentTabNavigation(String contentTagName) {
		try {
			if (!clickIfVisible(tabSelection("Entities"))) {
				return "Failed to click on Entities tab";
			}

			if (!clickIfVisible(tabSelection("Content"))) {
				return "Failed to click on Content tab";
			}

			if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return "Failed to select Content Tag dropdown";
			}

			if (!clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
				return "Failed to click Create New Content Tag button";
			}

			Locator tagInput = page.locator(Generic_Workspace_Locators.workspaceNewContentTagField);
			if (!tagInput.isVisible()) {
				return "Content Tag input field not visible";
			}

			tagInput.fill(""); // Clear field
			tagInput.fill(contentTagName); // Enter content tag name

			if (!clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)) {
				return "Failed to click Create button for new content tag";
			}

			Locator successMessage = page.locator(Generic_Workspace_Locators.contentTagSuccessValidationMessage);
			successMessage.waitFor(); // Wait for message to appear

			String messageText = successMessage.textContent();
			if (messageText != null && messageText.contains("Content tag created successfully")) {
				return "Content tag created successfully";
			} else {
				return "Content tag creation message not found or incorrect";
			}

		} catch (Exception e) {
			logger.info("Error while creating Content Tag: " + e.getMessage());
			return "Content tag not created successfully due to exception";
		}
	}

	private boolean navigateToContentTab() {
		try {
			return clickIfVisible(tabSelection("Entities")) && clickIfVisible(tabSelection("Content"))
					&& clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
		} catch (Exception e) {
			logger.info("Failed to navigate to Content tab: " + e.getMessage());
			return false;
		}
	}

	private boolean createNewContentTag(String contentTagName) throws InterruptedException {
		return isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
				&& clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
				&& isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
				&& waitForAndEnterText(Generic_Workspace_Locators.workspaceNewContentTagField, contentTagName)
				&& isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
				&& clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
				&& isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
				&& getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
						.contains("Content tag created successfully");
	}

//	public boolean ContentTabNavigationEditContent(String contentTagName) {
//		// String tagName = "AutoTag" + textGenerator();
//		try {
//			page.pause();
//			page.getByTestId("save-&-train-content-btn").click();
//			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Select Tag")).click();
//			page.getByTestId("autobot-create-content-tag-button").click();
//		    page.getByTestId("autobot-categories-create-btn").click();
//			page.getByTestId("category-tag-name-input").click();
//			page.getByTestId("category-tag-name-input").fill(contentTagName);
//			page.getByTestId("create_category_modal_btn").click();
//			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();
//			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName(contentTagName)).click();
//			page.getByTestId("autobot-create-content-tag-button").click();
//			logger.info("[createContentTag] Content tag created and selected successfully: {}", contentTagName);
//			return true;
//		} catch (Exception e) {
//			logger.error("[createContentTag] Exception: " + e.getMessage(), e);
//			return false;
//		}
//	}

	public boolean ContentTabNavigationEditContent(String contentTagName) {
		// String tagName = "AutoTag" + textGenerator();
		try {
			logger.info("[createContentTag] Creating content tag: {}", contentTagName);

			// Step 1: Navigate to Entities tab
			if (!clickIfVisible(tabSelection("Entities"))) {
				logger.error("Failed to click on Entities tab");
				return false;
			}

			// Step 2: Navigate to Content tab
			if (!clickIfVisible(tabSelection("Content"))) {
				logger.error("Failed to click on Content tab");
				return false;
			}

			// Step 3: Click Edit Content button
			if (!clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)) {
				logger.error("Failed to click Edit Content button");
				return false;
			}

			page.waitForTimeout(3000);

			// 4. Open Content Tag dropdown
			if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				logger.error("[createContentTag] Failed to click Content Tag dropdown");
				return false;
			}
			page.waitForTimeout(3000);

			// 5. Click '+ Create New Content Tag'
			if (!clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
				logger.error("[createContentTag] Failed to click Create New Content Tag");
				return false;
			}
			page.waitForTimeout(3000);

			// 6. Wait for dialog to appear
			int dialogWait = 0;
			while (dialogWait < 5 && !isDisplayed(Generic_Workspace_Locators.workspaceContentTagPrompt)) {
				page.waitForTimeout(1000);
				dialogWait++;
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceContentTagPrompt)) {
				logger.error("[createContentTag] Content Tag dialog did not appear");
				return false;
			}

			// 7. Enter tag name
			if (!enterText(page, Generic_Workspace_Locators.workspaceNewContentTagField, contentTagName)) {
				logger.error("[createContentTag] Failed to enter tag name");
				return false;
			}
			page.waitForTimeout(3000);

			// 6. Click Create
			if (!clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)) {
				logger.error("[createContentTag] Failed to click Create button");
				return false;
			}

			// 7. Wait for tag to appear in dropdown and select it
			boolean tagSelected = false;
			int maxWait = 10;
			for (int i = 0; i < maxWait; i++) {
				page.waitForTimeout(3000);
				// Reopen dropdown if needed
				clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
				page.waitForTimeout(3000);
				String tagXpath = "//li[contains(text(),'" + contentTagName + "')]";
				if (isDisplayed(tagXpath)) {
					logger.info("[createContentTag] Tag found in dropdown, selecting: {}", contentTagName);
					clickIfVisible(tagXpath);
					page.waitForTimeout(3000);
					tagSelected = true;
					break;
				}
			}
			if (!tagSelected) {
				logger.error("[createContentTag] Tag not found in dropdown after creation: {}", contentTagName);
				return false;
			}

			logger.info("[createContentTag] Content tag created and selected successfully: {}", contentTagName);
			return true;
		} catch (Exception e) {
			logger.error("[createContentTag] Exception: " + e.getMessage(), e);
			return false;
		}
	}

//	public boolean workspaceLinks(String Url) throws InterruptedException, IOException, IOException {
//		try {
//			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)
//					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links)
//					|| !waitForAndEnterText(Generic_Workspace_Locators.create_New_WorkSpace_Links, Url)) {
//				return false;
//			}
//			return true;
//		} catch (Exception e) {
//			e.printStackTrace();
//			return false;
//		}
//	}

	public boolean workspaceLinks(String Url, String depth) throws InterruptedException, IOException {
		try {
			if (page.getByTestId("autobot-links-input").isVisible()) {
				page.getByTestId("autobot-links-input").click();
			}
			page.getByTestId("autobot-links-input").fill(Url);
			page.getByTestId("autobot-links-input").press("Enter");

			// Open the "Depth of Scraping" dropdown
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Depth of Scraping This")).click();

			// Select "Unlimited depth"
			page.getByText(depth).click(); // Or use getByRole(...).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean downloadLinks() throws IOException, InterruptedException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Generic_Workspace_Locators.downloadLinksSuccessMessage)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Generic method to check if an accordion is expanded and expand it if needed
	 * 
	 * @param accordionTitle The title text of the accordion (e.g., "Files", "Text
	 *                       Input")
	 * @return true if accordion is expanded or successfully expanded, false
	 *         otherwise
	 */
	public boolean expandAccordionIfNeeded(String accordionTitle) {
		try {
			// Create dynamic locator for accordion container
			String accordionXPath = "//div[contains(@class, 'MuiAccordionSummary-root') and .//span[contains(@class, 'styles_title__lj9SX') and contains(text(), '"
					+ accordionTitle + "')]]";
			Locator accordionContainer = page.locator(accordionXPath);

			// Wait for accordion to be visible
			if (!accordionContainer.isVisible()) {
				logger.error(accordionTitle + " accordion container not visible");
				return false;
			}

			// Check if accordion is already expanded
			String ariaExpanded = accordionContainer.getAttribute("aria-expanded");
			logger.info(accordionTitle + " accordion aria-expanded attribute: " + ariaExpanded);

			if ("true".equals(ariaExpanded)) {
				logger.info(accordionTitle + " accordion is already expanded");
				return true;
			}

			// Accordion is collapsed, expand it
			logger.info(accordionTitle + " accordion is collapsed, expanding it...");
			accordionContainer.click();

			// Wait for accordion to expand
			page.waitForTimeout(1000);

			// Verify accordion is now expanded
			ariaExpanded = accordionContainer.getAttribute("aria-expanded");
			if ("true".equals(ariaExpanded)) {
				logger.info(accordionTitle + " accordion expanded successfully");
				return true;
			} else {
				logger.error("Failed to expand " + accordionTitle + " accordion. aria-expanded: " + ariaExpanded);
				return false;
			}

		} catch (Exception e) {
			logger.error("Error expanding " + accordionTitle + " accordion: " + e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Checks if the Files accordion is expanded and expands it if needed
	 * 
	 * @return true if accordion is expanded or successfully expanded, false
	 *         otherwise
	 */
	public boolean expandFilesAccordionIfNeeded() {
		return expandAccordionIfNeeded("Files");
	}

	public boolean workspaceFiles(String files) {
		try {
			logger.info("Starting file upload process for files: " + files);

			// Step 1: Expand Files accordion if needed
			if (!expandFilesAccordionIfNeeded()) {
				logger.error("Failed to expand Files accordion");
				return false;
			}
			logger.info("Successfully opened file upload accordion");

			// Step 2: Split comma-separated file paths
			List<String> pathList = Arrays.stream(files.split(",")).map(String::trim).filter(path -> !path.isEmpty())
					.collect(Collectors.toList());

			if (pathList.isEmpty()) {
				logger.error("No valid file paths provided");
				return false;
			}

			logger.info("Processing " + pathList.size() + " files for upload");

			// Step 3: Upload each file
			for (String filePath : pathList) {
				if (!uploadSingleFile(filePath)) {
					logger.error("Failed to upload file: " + filePath);
					return false;
				}
			}

			logger.info("All files uploaded successfully");
			return true;

		} catch (Exception e) {
			logger.error("Error while uploading files: " + e.getMessage(), e);
			return false;
		}
	}

	private boolean uploadSingleFile(String filePath) {
		try {
			logger.info("Uploading files: " + filePath);

			// Step 1: Resolve file path
			Path resolvedPath = resolveFilePath(filePath);
			if (resolvedPath == null || !Files.exists(resolvedPath)) {
				logger.error("File not found: " + filePath);
				return false;
			}

			logger.info("Resolved file path: " + resolvedPath.toString());

			// Step 2: Wait for file input to be ready
			Locator uploadInput = page.locator(Generic_Workspace_Locators.fileupload);

			// Step 3: Upload file
			uploadInput.setInputFiles(resolvedPath);
			logger.info("File upload initiated: " + resolvedPath.getFileName());

			// Step 4: Wait for upload to complete and handle popup
			return handleUploadPopup(filePath);

		} catch (Exception e) {
			logger.error("Error uploading file " + filePath + ": " + e.getMessage(), e);
			return false;
		}
	}

	private Path resolveFilePath(String filePath) {
		try {

			// If it's a relative path, resolve against project directory
			String projectDir = System.getProperty("user.dir");
			Path resolvedPath = Paths.get(projectDir, filePath);

			// Also check in test resources directory
			if (!Files.exists(resolvedPath)) {
				Path testResourcesPath = Paths.get(projectDir, filePath);
				if (Files.exists(testResourcesPath)) {
					return testResourcesPath;
				}
			}

			return resolvedPath;
		} catch (Exception e) {
			logger.error("Error resolving file path " + filePath + ": " + e.getMessage());
			return null;
		}
	}

	private boolean handleUploadPopup(String filePath) {
		try {
			// Wait for either success popup or error message
			Locator successPopup = page.locator(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
			Locator errorMessage = page.locator(Generic_Workspace_Locators.fileuploadedfailedMessagePopUp);

			// Wait for either popup to appear (max 10 seconds)
			boolean successPopupVisible = false;
			boolean errorVisible = false;

			for (int i = 0; i < 20; i++) { // 20 * 500ms = 10 seconds
				if (successPopup.isVisible()) {
					successPopupVisible = true;
					break;
				}
				if (errorMessage.isVisible()) {
					errorVisible = true;
					break;
				}
				Thread.sleep(500);
			}

			if (errorVisible) {
				String errorText = errorMessage.textContent();
				logger.error("File upload failed for " + filePath + ": " + errorText);
				return false;
			}

			if (successPopupVisible) {
				// Click close button on success popup
				successPopup.click(new Locator.ClickOptions().setTimeout(3000));
				logger.info("Successfully uploaded and closed popup for: " + filePath);
				return true;
			}

			// If no popup appeared, check if file was uploaded by looking for file chips
			Locator fileChip = page.locator(Generic_Workspace_Locators.ListElementaddedFilesList);
			if (fileChip.isVisible()) {
				logger.info("File upload completed without popup for: " + filePath);
				return true;
			}

			logger.warn("No popup or file chip found after upload for: " + filePath);
			return true; // Assume success if no error

		} catch (Exception e) {
			logger.error("Error handling upload popup for " + filePath + ": " + e.getMessage());
			return false;
		}
	}

	public String workspaceFilesFailedMessage(String filePath) {
		String statusWorkspace = "";
		try {
			// Scroll to and click the file upload accordion
			Locator accordion = page.locator(Generic_Workspace_Locators.fileuploadAccordionText);
			accordion.scrollIntoViewIfNeeded();
			accordion.click();

			// Upload the file
			Locator uploadInput = page.locator(Generic_Workspace_Locators.fileupload);
			uploadInput.setInputFiles(Paths.get(System.getProperty("user.dir") + filePath));

			// Wait for the failed message popup to appear
			Locator failedPopup = page.locator(Generic_Workspace_Locators.fileuploadedfailedMessagePopUp);
			failedPopup.waitFor(new Locator.WaitForOptions().setTimeout(5000)); // wait up to 5s

			logger.info("Failed message popup is displayed for invalid files.");

			// Get the failure message text
			statusWorkspace = failedPopup.textContent();

			// Close the popup
			Locator closePopup = page.locator(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
			if (closePopup.isVisible()) {
				closePopup.click();
			}

		} catch (Exception e) {
			logger.info("Exception during invalid file upload: " + e.getMessage());
		}

		return statusWorkspace;
	}

	public boolean workspaceTextInput(String textInput) {
		try {
			// Expand Text Input accordion if needed
			if (!expandAccordionIfNeeded("Text Input")) {
				logger.error("Failed to expand Text Input accordion");
				return false;
			}

			// Wait for and click the text input field
			Locator textField = page.locator(Generic_Workspace_Locators.inputTextfield);
			textField.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			textField.click();

			// Clear existing text (if needed) and fill new input
			textField.fill(textInput);

			logger.info("Input text entered successfully!");
			return true;

		} catch (Exception e) {
			logger.info("Error entering input text: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Enters text into a field if it's visible and clickable.
	 */
	public boolean enterText(String selector, String text) {
		try {
			Locator element = page.locator(selector);

			// Wait for visibility and clickability
			element.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			if (element.isVisible()) {
				element.click();
				element.fill(text); // fill() clears existing text and enters new one
				return true;
			} else {
				logger.info("Element not visible: " + selector);
				return false;
			}

		} catch (Exception e) {
			logger.info("Failed to enter text into element: " + selector + " | Error: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Waits for an element to be visible and returns its visibility status.
	 */
	public boolean checkVisibility(String selector) {
		try {
			Locator element = page.locator(selector);
			element.waitFor(new Locator.WaitForOptions().setTimeout(5000)); // Wait up to 5 seconds
			return element.isVisible();
		} catch (Exception e) {
			logger.info("Element not visible: " + selector + " | Error: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Waits for a Locator to be visible and returns its visibility status.
	 */
	public boolean checkVisibility(Locator element) {
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			return element.isVisible();
		} catch (Exception e) {
			logger.info("Element not visible | Error: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Clicks a Locator if it's visible, with retry logic.
	 */
	public boolean clickIfVisible(Locator element) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait for the element to be attached to the DOM
				element.waitFor(new Locator.WaitForOptions().setTimeout(5000));

				if (element.isVisible()) {
					element.click(new Locator.ClickOptions().setTimeout(5000));
					return true; // Click successful
				} else {
					System.err.println("Element not visible: " + element);
					return false;
				}

			} catch (TimeoutError e) {
				System.out.println("Attempt " + (i + 1) + ": Timeout waiting or clicking element: " + e.getMessage());
			} catch (PlaywrightException e) {
				System.err.println("Attempt " + (i + 1) + ": Playwright error while clicking: " + e.getMessage());
			}

			// Sleep before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Interrupted during retry for element: " + element);
				return false;
			}
		}

		System.err.println("Failed to click element after multiple retries: " + element);
		return false;
	}

	/**
	 * Moves to an element and validates its tooltip text using Playwright.
	 */
	public boolean validateTooltip(Locator element, String expectedTooltip) throws TimeoutError {
		try {
			element.hover(); // Move to the element
			// Assuming the tooltip appears as a title attribute or in a visible tooltip
			// element
			String actualTooltip = element.getAttribute("title");

			// Fallback: if tooltip is in a separate tooltip DOM element, locate it manually
			if (actualTooltip == null || actualTooltip.isEmpty()) {
				Locator tooltipLocator = page.locator(".tooltip, [role='tooltip']");
				tooltipLocator.waitFor(new Locator.WaitForOptions().setTimeout(3000));
				actualTooltip = tooltipLocator.innerText();
			}

			return actualTooltip != null && actualTooltip.contains(expectedTooltip);
		} catch (PlaywrightException e) {
			System.err.println("Tooltip validation failed: " + e.getMessage());
			return false;
		}
	}

	protected void verifyAndClick(Locator locator) throws TimeoutError {
		try {
			locator.waitFor(new Locator.WaitForOptions().setTimeout(5000)); // Wait until visible
			locator.click(); // Click the element
		} catch (PlaywrightException e) {
			System.err.println("Failed to verify and click: " + e.getMessage());
			throw e; // Rethrow or handle as needed
		}
	}

	public boolean utterancesGenerationMethod() {
		try {
			// Implicit wait if needed
			page.waitForTimeout(1000); // Replace with your wait helper if applicable

			Locator generateButton = page.locator(Create_Intent_Locators.intentGenerateUtteranceButton);
			generateButton.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			generateButton.click();

			// Wait for the generated utterance text to appear
			Locator generatedText = page.locator(Create_Intent_Locators.intentGeneratedUtteranceText);
			generatedText.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			if (!generatedText.isVisible()) {
				return false;
			}

			logger.info("Intent Generated Utterance Text is displayed!");

			if (isUtteranceGenerated(page)) { // Replace this with a valid Playwright-based check
				logger.info("Intent Generated Utterance is displayed successfully!");
				return true;
			}

		} catch (PlaywrightException e) {
			System.err.println("Error generating utterances: " + e.getMessage());
		}

		return false;
	}

	public boolean utterancesReGenerationMethod() {
		try {
			// Optional: implicit wait substitute
			page.waitForTimeout(1000); // Or replace with reusable wait utility

			Locator regenerateButton = page.locator(Create_Intent_Locators.intentRegeneratedUtteranceButton);
			regenerateButton.waitFor(new Locator.WaitForOptions().setTimeout(5000));
			regenerateButton.click();

			page.waitForTimeout(1000); // Short delay if needed before checking for utterance text

			Locator generatedText = page.locator(Create_Intent_Locators.intentGeneratedUtteranceText);
			generatedText.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			if (!generatedText.isVisible()) {
				return false;
			}

			logger.info("Intent Generated Utterance Text is displayed!");

			if (isUtteranceGenerated(page)) {
				logger.info("Intent Generated Utterance is displayed successfully!");
				return true;
			}

		} catch (PlaywrightException e) {
			System.err.println("Error during utterance regeneration: " + e.getMessage());
		}

		return false;
	}

	public boolean utterancesGenerationMethods() {
		try {
			// Click the Generate Utterance button
			page.waitForSelector(Create_Intent_Locators.intentGenerateUtteranceButton).click();

			// Wait for the generated utterance text to appear
			page.waitForSelector(Create_Intent_Locators.intentGeneratedUtteranceText,
					new Page.WaitForSelectorOptions().setTimeout(10000));

			if (!page.isVisible(Create_Intent_Locators.intentGeneratedUtteranceText)) {
				logger.info("Failed: Intent Generated Utterance Text is not displayed!");
				return false;
			}

			logger.info("Intent Generated Utterance Text is displayed!");

			if (isUtteranceGenerated(page)) {
				logger.info("Intent Generated Utterance is displayed successfully!");
				return true;
			}

			logger.info("Generated utterances count is not 10. Trying regeneration...");

			// Regenerate utterances
			page.waitForSelector(Create_Intent_Locators.intentRegeneratedUtteranceButton).click();

			if (isUtteranceGenerated(page)) {
				logger.info("Regenerated Intent Utterance is displayed successfully!");
				return true;
			} else {
				logger.info("Failed: Regeneration did not produce 10 utterances.");
			}

		} catch (Exception e1) {
			logger.info("Exception occurred: " + e1.getMessage());
			logger.info("Retrying utterance generation...");

			try {
				// Retry generation
				page.waitForSelector(Create_Intent_Locators.intentGenerateUtteranceButton).click();

				if (isUtteranceGenerated(page)) {
					logger.info("Retry successful! Intent Generated Utterance is displayed.");
					return true;
				}

				// Try regeneration with fallback if needed
				page.waitForSelector(Create_Intent_Locators.intentRegeneratedUtteranceButton).click();

				if (page.isVisible(getDynamicSelector(
						"Should manually added utterance be removed for the updated Intent description?"))) {
					page.waitForSelector(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton).click();
				}

				// Wait for "Generating utterances" message to disappear
				String loadingText = getDynamicSelector("Generating utterances powered by AI.");
				page.waitForSelector(loadingText);
				page.waitForSelector(loadingText,
						new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));

				if (isUtteranceGenerated(page)) {
					logger.info("Regenerated Intent Utterance is displayed successfully!");
					return true;
				} else {
					logger.info("Failed: Final regeneration did not produce 10 utterances.");
				}

			} catch (Exception e2) {
				logger.info("Final attempt failed: " + e2.getMessage());
			}
		}

		return false;
	}

//	/**
//	 * Utility method to check if 10 utterances are successfully generated.
//	 */
//	private boolean isUtteranceGenerated(Page page) {
//		return page.locator(Create_Intent_Locators.ListElementintentGeneratedUtterance).count() == 10;
//	}

	public boolean utterancesGenerationCommonMethod(Page page) {
		try {
			// Wait and click the Generate or Regenerate Utterances button
			Locator button = page.locator(Create_Intent_Locators.utterancesCommonButton);
			button.waitFor();

			String buttonText = button.innerText();
			if (buttonText.contains("Generate Utterances") || buttonText.contains("Regenerate")) {
				button.click();

				// Handle confirmation popup if it appears
				Locator popup = page.locator(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
						"Should manually added utterance be removed for the updated Intent description?"));

				if (popup.isVisible()) {
					Locator removeButton = page.locator(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
					removeButton.waitFor();
					removeButton.click();
				}
			}

			// Wait for utterance generation confirmation text
			Locator utteranceText = page.locator(Create_Intent_Locators.intentGeneratedUtteranceText);
			utteranceText.waitFor();

			if (!utteranceText.isVisible()) {
				System.out.println("Failed: Intent Generated Utterance Text is not displayed!");
				return false;
			}

			System.out.println("Intent Generated Utterance Text is displayed!");

			// Verify if 10 utterances are generated
			if (isUtteranceGenerated(page)) {
				System.out.println("Intent Generated Utterance is displayed successfully!");
				return true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	/**
	 * Utility method to check if exactly 10 utterances are successfully generated.
	 */
	private boolean isUtteranceGenerated(Page page) {
		Locator utterances = page.locator(Create_Intent_Locators.ListElementintentGeneratedUtterance);
		int count = utterances.count();
		System.out.println("Generated utterance count: " + count);
		return count == 10;
	}

	private String getDynamicSelector(String text) {
		// Replace with proper XPath or CSS selector logic
		return String.format(Create_Intent_Locators.DYNAMIC_XPATH, text);
	}

	protected void selectAIAdminMenu(Page page) {
		Locator aiAdminMenu = page.locator(Generic_Workspace_Locators.unified_Project_AI_Admin);
		aiAdminMenu.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		aiAdminMenu.click();
	}

	protected void searchWorkspace(String workspaceName) throws Exception {
		waitForElementVisible(Generic_Workspace_Locators.workspaceSearch);
		sendKeys(Generic_Workspace_Locators.workspaceSearch, workspaceName);
		clickWhenReady(Generic_Workspace_Locators.searchedWorkspace);
	}

	public static String getDynamicXPath(String locator, String title) {
		return String.format(locator, title);
	}

	public static String getDynamicXPath(String locator, String value1, String value2) {
		return String.format(locator, value1, value2);
	}

	protected boolean searchWorkspaceWithoutClick(Page page, String workspaceName) {
		try {
			// Locate the search input field and wait for it to be visible
			Locator searchField = page.locator(Generic_Workspace_Locators.workspaceSearch);
			searchField.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

			// Type the workspace name
			searchField.fill(workspaceName);

			// Construct the dynamic locator for search result
			String resultSelector = getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, workspaceName);
			Locator result = page.locator(resultSelector);

			// Wait briefly to allow results to appear, then check visibility
			return result.isVisible();
		} catch (Exception e) {
			System.err.println("Error during workspace search: " + e.getMessage());
			return false;
		}
	}

	public String workspaceStatus(Page page) {
		String statusWorkspace = "";
		try {
			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);

			// Wait for the status element to be visible
			statusLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

			// Read the initial status text
			statusWorkspace = statusLocator.textContent().trim();

			// Loop while the status is "In Progress"
			while ("In Progress".equals(statusWorkspace)) {
				page.waitForTimeout(2000); // wait for 2 seconds before re-checking
				statusWorkspace = statusLocator.textContent().trim();
			}

			if ("Ready".equals(statusWorkspace)) {
				return "Ready";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	public boolean workspaceStatusWithoutClickingSaveAndTrain(Page page) {
		try {
			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);

			// If the element is not displayed, return false
			if (!statusLocator.isVisible()) {
				return false;
			}

			// Get current status
			String status = statusLocator.textContent().trim();

			// Wait while status is "In Progress"
			while ("In Progress".equals(status)) {
				page.waitForTimeout(2000); // wait before checking again
				status = statusLocator.textContent().trim();
			}

			// Final status check
			return "Ready".equals(status);

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void navigateToIntentsTab() throws Exception {
		waitForElementVisible(tabSelection("Intents"));
		clickWhenReady(tabSelection("Intents"));
	}

	public boolean enterIntentDetails(Page page, String intentName, String intentDescription) {
		try {
			Locator nameField = page.locator(Create_Intent_Locators.intentNameField);
			Locator descriptionField = page.locator(Create_Intent_Locators.intentDescriptionField);

			// Intent Name
			nameField.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			nameField.click();
			nameField.fill(""); // clear
			nameField.type(intentName);

			// Intent Description
			descriptionField.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			descriptionField.click();
			descriptionField.fill(""); // clear
			descriptionField.type(intentDescription);

			return true;
		} catch (Exception e) {
			System.err.println("Error in enterIntentDetails: " + e.getMessage());
			return false;
		}
	}

	public boolean waitForAndEnterText(String locator, String text) {
		if (waitForElementvisible(locator)) { // Wait until the element is visible
			clearTextBoxInActions(locator);
			actionEnter(locator, text); // Enter the specified text
			return true; // Return true if successful
		}
		return false; // Return false if element is not found
	}

	private boolean waitForElementvisible(String xpathLocator) {
		try {
			Locator locator = page.locator("xpath=" + xpathLocator);
			locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
					.setTimeout(DEFAULT_TIMEOUT * 1000)); // timeout in milliseconds

			return true; // Element is visible
		} catch (PlaywrightException e) {
			if (e.getMessage().contains("Timeout")) {
				System.err.println(
						"Element did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + xpathLocator);
				return false; // Element not visible within timeout
			}
			throw e; // rethrow unexpected exceptions
		}
	}

	public boolean waitForAndSendText(String locator, String text) {
		if (waitForElementvisible(locator)) { // Wait until the element is visible
			clearTextBoxInActions(locator);
			sendKeys(locator, text); // Enter the specified text
			return true; // Return true if successful
		}
		return false; // Return false if element is not found
	}

	public List<String> csvReader(String fileName) throws FileNotFoundException, IOException, CsvException {
		String csvFilePath = "/Users/manoj.kr/Downloads/" + fileName;
		List<String> columnData;
		try (CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
			List<String[]> data = reader.readAll();
			int columnIndex = 2;
			columnData = data.stream().map(row -> row.length > columnIndex ? row[columnIndex] : null)
					.collect(java.util.stream.Collectors.toList());

			columnData.remove(0);
		}
		return columnData;
	}

	public boolean removeTheFileFromPath(String fileNames) {
		File path = new File("/Users/manoj.kr/Downloads/");
		File[] files = path.listFiles();
		for (File file : files) {
			if (file.getName().equalsIgnoreCase(fileNames)) {
				System.out.println("Deleted filename :" + file.getName());
				file.delete();
				return true;
			}
		}
		return false;
	}

	public boolean teachFileUpload(Page page, String locatorXpath, String filePath) {
		try {
			Locator uploadInput = page.locator(locatorXpath);
			uploadInput.setInputFiles(Paths.get(filePath));
			return true;
		} catch (Exception e) {
			System.err.println("File upload failed: " + e.getMessage());
			return false;
		}
	}

	public boolean enterEntityDetails(Page page, String entitiesName, String entitiesDescription,
			String intentToBeSelected) {
		try {
			// Click Entities button
			Locator entitiesButton = page.locator(Create_Entities_Locators.workspaceEntitiesButton);
			entitiesButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			entitiesButton.click();

			// Enter Entity Name
			Locator nameField = page.locator(Create_Entities_Locators.workspaceEntitiesName);
			nameField.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			nameField.fill(entitiesName);

			// Enter Entity Description
			Locator descField = page.locator(Create_Entities_Locators.workspaceEntitiesDescription);
			descField.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			descField.fill(entitiesDescription);

			// Select Entity Type (assuming a dropdown or other selector logic is
			// implemented in this method)
			selectEntityType(page, intentToBeSelected);

			return true;
		} catch (Exception e) {
			System.err.println("Failed to enter entity details: " + e.getMessage());
			return false;
		}
	}

	public boolean selectEntityType(Page page, String intentToBeSelected) {
		try {
			// Open the dropdown for entity type
			Locator entityTypeDropdown = page.locator(Create_Entities_Locators.workspaceEntitiesTypeDropDown);
			entityTypeDropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			entityTypeDropdown.click();

			// Click to select "Intent Related" option
			Locator intentRelatedOption = page
					.locator(Create_Entities_Locators.workspaceEntitiesTypeDropDownIntentRelated);
			intentRelatedOption.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			intentRelatedOption.click();

			// Click on "Mapped Intent" dropdown or section
			Locator mappedIntentDropdown = page.locator(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated);
			mappedIntentDropdown.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			mappedIntentDropdown.click();

			// Select the actual intent by visible text or dynamic locator
			Locator intentOption = page.locator(MappedIntentValue(intentToBeSelected));
			intentOption.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
			intentOption.click();

			return true;
		} catch (Exception e) {
			System.err.println("Failed to select entity type: " + e.getMessage());
			return false;
		}
	}

	private String MappedIntentValue(String intentToBeSelected) {
		try {
			Locator firstMatch = page.locator("//li[contains(text(),'" + intentToBeSelected + "')]").first();
			firstMatch.boundingBox(); // Triggers resolution
			return firstMatch.textContent(); // Return actual text
		} catch (PlaywrightException e) {
			return page.locator("(//li[contains(text(),'" + intentToBeSelected + "')])[2]").textContent();
		}
	}

	public Locator mappedIntentValue(Page page, String value) {
		Locator primary = page.locator("//li[contains(text(),'" + value + "')]");

		try {
			// Try the first match
			if (primary.nth(0).isVisible()) {
				return primary.nth(0);
			}
		} catch (PlaywrightException e) {
			// If the first one is not clickable/visible, fallback to the second one
			System.out.println("First matching element intercepted or not visible, trying fallback...");
		}

		return primary.nth(1); // Return the second match as fallback
	}

	public String workspaceStatusMethodSuccessMessage() {
		String statusWorkspace = "";
		int maxRetries = 30; // Maximum number of retries
		int retryCount = 0;
		int pollingIntervalInSeconds = 2;

		try {
			// Click save and train button
			if (!clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
				throw new RuntimeException("Failed to click Save and Train button");
			}

			// Handle toast message
			if (waitForElementvisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message)) {
				clickWhenReady(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon);
			}

			// Wait and check workspace status
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);

			// Poll until status is no longer "In Progress" or max retries reached
			while (statusWorkspace.equalsIgnoreCase("In Progress") && retryCount < maxRetries) {
				System.out.println("Workspace status check attempt " + (retryCount + 1) + ": " + statusWorkspace);
				Thread.sleep(pollingIntervalInSeconds * 1000);

				if (!waitForElementvisible(Generic_Workspace_Locators.workspace_Status)) {
					throw new RuntimeException("Workspace status element not visible");
				}

				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				retryCount++;
			}

			// Check final status
			if (statusWorkspace.equalsIgnoreCase("Ready")) {
				System.out.println("Workspace is ready! Status: " + statusWorkspace);
			} else if (retryCount >= maxRetries) {
				System.out.println(
						"Timeout reached while waiting for workspace to be ready. Current status: " + statusWorkspace);
			} else {
				System.out.println("Unexpected workspace status: " + statusWorkspace);
			}

		} catch (InterruptedException e) {
			System.err.println("Thread interrupted while waiting for workspace status: " + e.getMessage());
			Thread.currentThread().interrupt(); // Restore interrupted status
		} catch (Exception e) {
			System.err.println("Error while checking workspace status: " + e.getMessage());
			throw new RuntimeException("Failed to get workspace status", e);
		}

		return statusWorkspace;
	}

	public String workspaceStatusFailedMethod(Page page) {
		String statusWorkspace = "";
		int maxRetries = 30; // Maximum number of retries
		int retryCount = 0;
		int pollingIntervalInSeconds = 2;

		try {
			// Click save and train button if visible
			Locator saveAndTrainButton = page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			if (saveAndTrainButton.isVisible()) {
				saveAndTrainButton.click();
			} else {
				throw new RuntimeException("Failed to click Save and Train button");
			}

			// Handle toast message if appears
			Locator toast = page.locator(Generic_Workspace_Locators.status_Inprogress_Toast_Message);
			if (toast.isVisible()) {
				page.locator(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon).click();
			}

			// Wait for workspace status to appear
			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);
			statusLocator.waitFor(new Locator.WaitForOptions().setTimeout(10000));

			statusWorkspace = statusLocator.textContent().trim();

			// Retry polling while status is "In Progress"
			while (statusWorkspace.equalsIgnoreCase("In Progress") && retryCount < maxRetries) {
				System.out.println("Workspace status check attempt " + (retryCount + 1) + ": " + statusWorkspace);
				page.waitForTimeout(pollingIntervalInSeconds * 1000);

				if (!statusLocator.isVisible()) {
					throw new RuntimeException("Workspace status element not visible");
				}

				statusWorkspace = statusLocator.textContent().trim();
				retryCount++;
			}

			// Final status check
			if (statusWorkspace.equalsIgnoreCase("Failed")) {
				System.out.println("Workspace status is Failed!");
				return "Failed";
			} else if (retryCount >= maxRetries) {
				System.out.println("Timeout reached. Final status: " + statusWorkspace);
			} else {
				System.out.println("Workspace completed with status: " + statusWorkspace);
			}

		} catch (PlaywrightException e) {
			System.err.println("Error during workspace status check: " + e.getMessage());
			throw new RuntimeException("Failed to get workspace status", e);
		}

		return statusWorkspace;
	}

	public void workspaceStatusMethodAfterSaveTrainButtonClicked(Page page) {
		try {
			String statusWorkspace = "";

			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);

			// Wait for the status element to be visible
			statusLocator.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			statusWorkspace = statusLocator.textContent().trim();

			System.out.println("In Progress status is displayed !!!");

			// Poll until status is no longer "In Progress"
			while ("In Progress".equalsIgnoreCase(statusWorkspace)) {
				page.waitForTimeout(2000); // Wait 2 seconds before checking again
				statusWorkspace = statusLocator.textContent().trim();
			}

			// Final check if it's Ready
			if ("Ready".equalsIgnoreCase(statusWorkspace)) {
				System.out.println("Ready status is displayed !!!");
				page.waitForTimeout(2000); // Simulate implicit wait
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error checking workspace status", e);
		}
	}

	public void workspaceStatusMethodWithOutSaveTrain(Page page) {
		try {
			String statusWorkspace = "";

			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);

			// Wait for the status element to be visible
			statusLocator.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			statusWorkspace = statusLocator.textContent().trim();

			System.out.println("In Progress status is displayed !!!");

			// Poll until status is no longer "In Progress"
			while ("In Progress".equalsIgnoreCase(statusWorkspace)) {
				page.waitForTimeout(2000); // Implicit wait replacement
				statusWorkspace = statusLocator.textContent().trim();
			}

			if ("Ready".equalsIgnoreCase(statusWorkspace)) {
				System.out.println("Ready status is displayed !!!");
				page.waitForTimeout(2000); // Additional wait if needed
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error checking workspace status without Save and Train", e);
		}
	}

	public String workspaceStatusMethodWithSkipButton(Page page) {
		String statusWorkspace = "";

		try {
			// Wait for and click the Save & Train button
			Locator saveTrainBtn = page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			saveTrainBtn.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			saveTrainBtn.scrollIntoViewIfNeeded();
			saveTrainBtn.click();

			page.waitForTimeout(2000); // Optional delay

			// Wait for and validate the intent success message prompt
			Locator successMessage = page.locator(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			successMessage.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			statusWorkspace = successMessage.textContent().trim();

			// Wait for and click the skip button
			Locator skipButton = page.locator(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
			skipButton.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			System.out.println("Skip button is displayed!");
			skipButton.click();

			page.waitForTimeout(2000); // Optional wait after click

			// Monitor workspace status until it's not "In Progress"
			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);
			statusLocator.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			statusWorkspace = statusLocator.textContent().trim();

			System.out.println("Initial status: " + statusWorkspace);

			while ("In Progress".equalsIgnoreCase(statusWorkspace)) {
				page.waitForTimeout(2000); // polling interval
				statusWorkspace = statusLocator.textContent().trim();
			}

			if ("Ready".equalsIgnoreCase(statusWorkspace)) {
				System.out.println("Ready status is displayed!");
				page.waitForTimeout(1000); // Optional wait after ready
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error in workspaceStatusMethodWithSkipButton", e);
		}

		return statusWorkspace;
	}

	public String workspaceStatusMethodForUpdateWithSkipButton(Page page) {
		String statusWorkspace = "";

		try {
			// Wait and click Save & Train button
			Locator saveTrainBtn = page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			saveTrainBtn.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			saveTrainBtn.scrollIntoViewIfNeeded();
			saveTrainBtn.click();

			page.waitForTimeout(2000); // simulate waitConditionImplicit()

			// Wait for updated success message
			Locator updateSuccessMessage = page
					.locator(Generic_Workspace_Locators.intentUpdatedSuccessMessagePromptText);
			updateSuccessMessage.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			statusWorkspace = updateSuccessMessage.textContent().trim();

			// Wait for and click the skip button
			Locator skipButton = page.locator(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
			skipButton.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			System.out.println("Intent Update Success Prompt Text Skip Button is displayed!");
			skipButton.click();

			page.waitForTimeout(2000); // simulate waitConditionImplicit()

			// Check and loop while status is "In Progress"
			Locator statusLocator = page.locator(Generic_Workspace_Locators.workspace_Status);
			statusLocator.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			statusWorkspace = statusLocator.textContent().trim();

			System.out.println("Inprogress status is displayed!");

			while ("In Progress".equalsIgnoreCase(statusWorkspace)) {
				page.waitForTimeout(2000); // polling interval
				statusWorkspace = statusLocator.textContent().trim();
			}

			if ("Ready".equalsIgnoreCase(statusWorkspace)) {
				System.out.println("Ready status is displayed!");
				page.waitForTimeout(1000); // simulate waitConditionImplicit()
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error in workspaceStatusMethodForUpdateWithSkipButton", e);
		}

		return statusWorkspace;
	}

	public void workspaceStatusMethodWithCreateEntityButton(Page page) {
		try {
			// Wait and click Save & Train button
			Locator saveTrainBtn = page.locator(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			saveTrainBtn.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			saveTrainBtn.scrollIntoViewIfNeeded();
			saveTrainBtn.click();

			page.waitForTimeout(2000); // Simulating waitConditionImplicit()

			// Wait for intent success message to be visible
			Locator successMessage = page.locator(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			successMessage.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			String statusWorkspace = successMessage.textContent().trim();

			// Wait for Create Entity button and click it
			Locator createEntityBtn = page
					.locator(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton);
			createEntityBtn.waitFor(new Locator.WaitForOptions().setTimeout(10000));
			System.out.println("workspace Intent Success Message prompt Text Create Entity Button is displayed !!!!!!");
			createEntityBtn.click();

			page.waitForTimeout(2000); // Simulating waitConditionImplicit()

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error in workspaceStatusMethodWithCreateEntityButton", e);
		}
	}

	public Locator containsValues(Page page, String val) {
		return page.locator("xpath=//*[contains(text(),'" + val + "')]");
	}

	public boolean createContentTag(int i) {
		try {
			if (!clickIfVisible("Entities"))
				return false;
			if (!clickIfVisible("Content"))
				return false;

			// Click through content tag creation flow
			page.locator(Generic_Workspace_Locators.workspaceSelectContentTag).click();
			page.locator(Generic_Workspace_Locators.workspaceCreateNewContentTag).click();

			Locator tagField = page.locator(Generic_Workspace_Locators.workspaceNewContentTagField);
			tagField.fill("ContentTag" + i);

			page.locator(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn).click();

			// Wait for success message
			Locator successMessage = page.locator(Generic_Workspace_Locators.contentTagSuccessValidationMessage);
			String messageText = successMessage.innerText();

			if (!messageText.contains("Content tag created successfully")) {
				logger.info("Success message did not match. Found: " + messageText);
				return false;
			}

			return true;

		} catch (Exception e) {
			logger.info("Error while creating Content Tag: " + e.getMessage());
			return false;
		}
	}

	public String date_Format_Changer(String inputDate) throws java.text.ParseException, ParseException {
		String formattedDate = "";
		SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy");
		SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");

		Date date = (Date) inputFormat.parse(inputDate);
		formattedDate = outputFormat.format(date);
		return formattedDate;
	}

	public void playwrightScrollAndClick(Page page, Locator locator) {
		locator.scrollIntoViewIfNeeded();
		locator.click();
	}

	public String constructXpath(String text1, String text2) {
		return String.format("//*[contains(text(),'%s')]/parent::td/parent::tr/td[5]/span[contains(text(),'%s')]",
				text1, text2);
	}

	public boolean workspaceFieldNameChange(Page page, String workspaceName) {
		try {
			Locator editIcon = page.locator(Generic_Workspace_Locators.workspaceEditIcon);
			Locator editField = page.locator(Generic_Workspace_Locators.workspaceEditField);
			Locator checkIcon = page.locator(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
			Locator successMessage = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage);
			Locator toastClose = page.locator(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose);

			if (editIcon.isVisible()) {
				editIcon.click();

				// Clear and enter new workspace name
				editField.fill(""); // clear existing text
				editField.type(workspaceName);

				if (checkIcon.isVisible()) {
					checkIcon.click();
				}

				// Wait for success message and close it
				successMessage.waitFor(new Locator.WaitForOptions().setTimeout(5000));
				if (successMessage.isVisible()) {
					successMessage.click();
				}

				if (toastClose.isVisible()) {
					toastClose.click();
				}

				page.waitForTimeout(500); // wait for UI to settle
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public void projectToChange(String Project) throws InterruptedException, IOException {
		changingProject(Configuration.getInstance().getProject());
		navigateToBotStudioAiAdmin();
	}

	public static List<String> readCSV(String file) {
		String csvFilePath = System.getProperty("user.dir") + "/Downloads/" + file;
		String line;
		String delimiter = ","; // CSV delimiter
		List<String> columnData = null;

		try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
			// Read the header line
			if ((line = br.readLine()) != null) {
				System.out.println("Header: " + line);
			}
			// Read the rest of the lines
			while ((line = br.readLine()) != null) {
				String[] values = line.split(delimiter);
				columnData = new ArrayList<>(Arrays.asList(values));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return columnData;
	}

	public String TimeZoneConverter(String input) {
		String output = "";
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy, h:mm a");
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy, h:mm a z");
		try {
			String inputTime = input;
			LocalDateTime dateTime = LocalDateTime.parse(inputTime, inputFormatter);
			ZonedDateTime kolkataTime = dateTime.atZone(ZoneId.of("Asia/Kolkata"));
			ZonedDateTime gmtPlus12Time = kolkataTime.withZoneSameInstant(ZoneId.of("Etc/GMT+12"));
			output = gmtPlus12Time.format(outputFormatter);
		} catch (Exception e) {
			System.out.println("Error converting time: " + e.getMessage());
		}
		return output;
	}

	public boolean clickOnESC(Page page) {
		try {
			page.keyboard().press("Escape");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void enterLargeText(Page page, String selector) throws InterruptedException {
		String chunk = "word ".repeat(200); // Smaller chunk
		Locator textarea = page.locator(selector);

		for (int i = 0; i < 500; i++) { // Total ~100,000 words
			textarea.evaluate("(el, chunk) => el.setRangeText(chunk, el.selectionStart, el.selectionEnd, 'end')",
					chunk);
			textarea.dispatchEvent("input");
			Thread.sleep(50); // Let DOM catch up
		}
	}

	public void enterLargeTextwithIteration(Page page, String selector, int iterations) throws InterruptedException {
		String chunk = "word ".repeat(200); // Smaller chunk
		Locator textarea = page.locator(selector);

		for (int i = 0; i < iterations; i++) {
			textarea.evaluate("(el, chunk) => el.setRangeText(chunk, el.selectionStart, el.selectionEnd, 'end')",
					chunk);
			textarea.dispatchEvent("input");
			Thread.sleep(50); // Give time for DOM updates
		}

	}

	/**
	 * Clicks the Submit button after file upload is complete. Waits for the upload
	 * success indicator before clicking Submit.
	 * 
	 * @return true if Submit was clicked successfully, false otherwise
	 */
	public boolean clickSubmitAfterFileUpload() {
		try {
			// Wait for the upload success indicator (adjust selector as needed)
			Locator uploadSuccess = page.locator("text='files have been uploaded'");
			uploadSuccess.waitFor(new Locator.WaitForOptions().setTimeout(10000));

			// Wait for the Submit button to be visible and enabled
			Locator submitButton = page.locator("//button[normalize-space()='Submit']");
			submitButton.waitFor(new Locator.WaitForOptions().setTimeout(5000));

			// Click the Submit button
			submitButton.click();
			logger.info("Clicked Submit after file upload.");
			return true;
		} catch (Exception e) {
			logger.error("Failed to click Submit after file upload: " + e.getMessage(), e);
			return false;
		}
	}

	/**
	 * Playwright wait utility methods to replace Thread.sleep
	 */

	/**
	 * Wait for a specific duration using Playwright's built-in wait mechanism
	 * 
	 * @param milliseconds Duration to wait in milliseconds
	 */
	protected void waitForDuration(int milliseconds) {
		try {
			page.waitForTimeout(milliseconds);
		} catch (Exception e) {
			logger.warn("Wait interrupted: " + e.getMessage());
		}
	}

	/**
	 * Wait for element to be stable (not moving) using Playwright's wait mechanisms
	 * 
	 * @param locator   Element locator
	 * @param timeoutMs Timeout in milliseconds
	 */
	protected void waitForElementStable(String locator, int timeoutMs) {
		Locator element = page.locator(locator);
		long startTime = System.currentTimeMillis();
		BoundingBox previousBox = null;

		while (System.currentTimeMillis() - startTime < timeoutMs) {
			try {
				BoundingBox currentBox = element.boundingBox();
				if (previousBox != null && currentBox != null && previousBox.equals(currentBox)) {
					return; // Element is stable
				}
				previousBox = currentBox;
				page.waitForTimeout(100); // Small wait between checks
			} catch (Exception e) {
				logger.warn("Error checking element stability: " + e.getMessage());
				break;
			}
		}
	}

	/**
	 * Wait for DOM to be stable (no ongoing changes)
	 * 
	 * @param timeoutMs Timeout in milliseconds
	 */
	protected void waitForDomStable(int timeoutMs) {
		try {
			// Wait for network to be idle
			page.waitForLoadState(LoadState.NETWORKIDLE, new Page.WaitForLoadStateOptions().setTimeout(timeoutMs));
		} catch (Exception e) {
			logger.warn("DOM stability wait interrupted: " + e.getMessage());
		}
	}

	/**
	 * Wait for element to be visible and then wait for it to be stable
	 * 
	 * @param locator   Element locator
	 * @param timeoutMs Timeout in milliseconds
	 */
	protected void waitForElementVisibleAndStable(String locator, int timeoutMs) {
		try {
			Locator element = page.locator(locator);
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(timeoutMs));
			waitForElementStable(locator, 2000); // Additional stability wait
		} catch (Exception e) {
			logger.warn("Element visibility and stability wait failed: " + e.getMessage());
		}
	}

	/**
	 * Wait for scroll animation to complete
	 * 
	 * @param locator Element locator that was scrolled to
	 */
	protected void waitForScrollComplete(String locator) {
		try {
			Locator element = page.locator(locator);
			// Wait for element to be in viewport
			element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000));
			// Small wait for scroll animation
			page.waitForTimeout(300);
		} catch (Exception e) {
			logger.warn("Scroll completion wait failed: " + e.getMessage());
		}
	}

	/**
	 * Wait for retry with exponential backoff
	 * 
	 * @param attempt     Current attempt number
	 * @param baseDelayMs Base delay in milliseconds
	 */
	protected void waitForRetry(int attempt, int baseDelayMs) {
		int delay = baseDelayMs * (int) Math.pow(2, attempt - 1);
		try {
			page.waitForTimeout(delay);
		} catch (Exception e) {
			logger.warn("Retry wait interrupted: " + e.getMessage());
		}
	}

	/**
	 * Wait for polling interval with Playwright timeout
	 * 
	 * @param intervalMs Polling interval in milliseconds
	 */
	protected void waitForPollingInterval(int intervalMs) {
		try {
			page.waitForTimeout(intervalMs);
		} catch (Exception e) {
			logger.warn("Polling wait interrupted: " + e.getMessage());
		}
	}

	/**
	 * Alternative debugging method that doesn't rely on page.pause(). This method
	 * provides debugging capabilities using browser devtools and other techniques.
	 * 
	 * @param reason  Optional reason for the debug pause
	 * @param options Debug options to customize the debugging experience
	 */
	protected void debugPause(String reason, DebugOptions options) {
		try {
			if (page != null) {
				logger.info("=== DEBUG PAUSE: {} ===", reason != null ? reason : "Debugging");

				// Log current page state
				logger.info("Current URL: {}", page.url());
				logger.info("Page title: {}", page.title());

				// Take a screenshot for debugging
				if (options != null && options.takeScreenshot) {
					String screenshotPath = "test-output/debug-screenshots/debug-" + System.currentTimeMillis()
							+ ".png";
					page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
					logger.info("Debug screenshot saved: {}", screenshotPath);
				}

				// Open browser devtools if requested
				if (options != null && options.openDevTools) {
					logger.info("Opening browser devtools for debugging...");
					page.evaluate("debugger;");
					logger.info("Devtools opened - you can now inspect the page");
				}

				// Wait for user interaction if requested
				if (options != null && options.waitForUserInput) {
					logger.info("Waiting for user input... Press Enter in console to continue");
					try {
						System.in.read();
						logger.info("User input received, continuing execution");
					} catch (Exception e) {
						logger.warn("Error reading user input: {}", e.getMessage());
					}
				}

				// Add visual indicators to the page
				if (options != null && options.addVisualIndicators) {
					addDebugVisualIndicators(reason);
				}

				// Log page metrics
				if (options != null && options.logMetrics) {
					logPageMetrics();
				}

				logger.info("=== DEBUG PAUSE COMPLETE ===");
			} else {
				logger.warn("Cannot debug: page object is null");
			}
		} catch (Exception e) {
			logger.error("Error during debug pause: {}", e.getMessage(), e);
		}
	}

	/**
	 * Alternative debugging method with default options.
	 * 
	 * @param reason Optional reason for the debug pause
	 */
	protected void debugPause(String reason) {
		debugPause(reason, new DebugOptions());
	}

	/**
	 * Alternative debugging method without reason.
	 */
	protected void debugPause() {
		debugPause(null, new DebugOptions());
	}

	/**
	 * Adds visual indicators to the page for debugging purposes.
	 * 
	 * @param reason The reason for debugging
	 */
	private void addDebugVisualIndicators(String reason) {
		try {
			String debugStyle = """
					.debug-indicator {
						position: fixed !important;
						top: 10px !important;
						right: 10px !important;
						background: rgba(255, 0, 0, 0.8) !important;
						color: white !important;
						padding: 10px !important;
						border-radius: 5px !important;
						z-index: 9999 !important;
						font-family: Arial, sans-serif !important;
						font-size: 14px !important;
						box-shadow: 0 2px 10px rgba(0,0,0,0.3) !important;
					}
					.debug-highlight {
						outline: 3px solid red !important;
						outline-offset: 2px !important;
					}
					""";

			page.addStyleTag(new Page.AddStyleTagOptions().setContent(debugStyle));

			String debugHtml = String.format("""
					<div class="debug-indicator">
						<strong>DEBUG MODE</strong><br>
						%s<br>
						Time: %s
					</div>
					""", reason != null ? reason : "Debugging in progress", java.time.LocalDateTime.now().toString());

			page.evaluate("""
					() => {
						const existing = document.querySelector('.debug-indicator');
						if (existing) existing.remove();

						const div = document.createElement('div');
						div.innerHTML = arguments[0];
						document.body.appendChild(div.firstElementChild);

						// Add click handler to remove indicator
						div.firstElementChild.addEventListener('click', function() {
							this.remove();
						});
					}
					""", debugHtml);

			logger.info("Added visual debug indicator to page");
		} catch (Exception e) {
			logger.warn("Could not add visual debug indicators: {}", e.getMessage());
		}
	}

	/**
	 * Logs various page metrics for debugging.
	 */
	private void logPageMetrics() {
		try {
			// Get page performance metrics
			Object metrics = page.evaluate("""
					() => {
						const perf = performance.getEntriesByType('navigation')[0];
						return {
							loadTime: perf.loadEventEnd - perf.loadEventStart,
							domContentLoaded: perf.domContentLoadedEventEnd - perf.domContentLoadedEventStart,
							firstPaint: performance.getEntriesByName('first-paint')[0]?.startTime,
							firstContentfulPaint: performance.getEntriesByName('first-contentful-paint')[0]?.startTime,
							url: window.location.href,
							title: document.title,
							viewport: {
								width: window.innerWidth,
								height: window.innerHeight
							}
						};
					}
					""");

			logger.info("Page Metrics: {}", metrics);

			// Log element count
			Object elementCountObj = page.evaluate("document.querySelectorAll('*').length");
			long elementCount = ((Number) elementCountObj).longValue();
			logger.info("Total elements on page: {}", elementCount);

		} catch (Exception e) {
			logger.warn("Could not log page metrics: {}", e.getMessage());
		}
	}

	/**
	 * Interactive debugging method that allows step-by-step debugging.
	 * 
	 * @param reason Reason for debugging
	 * @param steps  Array of debugging steps to execute
	 */
	protected void interactiveDebug(String reason, DebugStep... steps) {
		logger.info("=== INTERACTIVE DEBUG: {} ===", reason != null ? reason : "Step-by-step debugging");

		try {
			for (int i = 0; i < steps.length; i++) {
				DebugStep step = steps[i];
				logger.info("Step {}: {}", i + 1, step.description);

				// Execute the step action
				if (step.action != null) {
					step.action.run();
				}

				// Wait if specified
				if (step.waitTime > 0) {
					logger.info("Waiting {} ms...", step.waitTime);
					Thread.sleep(step.waitTime);
				}

				// Take screenshot if requested
				if (step.takeScreenshot) {
					String screenshotPath = String.format("test-output/debug-screenshots/step-%d-%s.png", i + 1,
							System.currentTimeMillis());
					page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
					logger.info("Step screenshot saved: {}", screenshotPath);
				}

				// Wait for user input if requested
				if (step.waitForUserInput) {
					logger.info("Press Enter to continue to next step...");
					try {
						System.in.read();
					} catch (Exception e) {
						logger.warn("Error reading user input: {}", e.getMessage());
					}
				}
			}

			logger.info("=== INTERACTIVE DEBUG COMPLETE ===");
		} catch (Exception e) {
			logger.error("Error during interactive debug: {}", e.getMessage(), e);
		}
	}

	/**
	 * Debug options class to customize debugging behavior.
	 */
	public static class DebugOptions {
		private boolean takeScreenshot = true;
		private boolean openDevTools = false;
		private boolean waitForUserInput = false;
		private boolean addVisualIndicators = true;
		private boolean logMetrics = true;

		public DebugOptions() {
		}

		public DebugOptions takeScreenshot(boolean takeScreenshot) {
			this.takeScreenshot = takeScreenshot;
			return this;
		}

		public DebugOptions openDevTools(boolean openDevTools) {
			this.openDevTools = openDevTools;
			return this;
		}

		public DebugOptions waitForUserInput(boolean waitForUserInput) {
			this.waitForUserInput = waitForUserInput;
			return this;
		}

		public DebugOptions addVisualIndicators(boolean addVisualIndicators) {
			this.addVisualIndicators = addVisualIndicators;
			return this;
		}

		public DebugOptions logMetrics(boolean logMetrics) {
			this.logMetrics = logMetrics;
			return this;
		}
	}

	/**
	 * Debug step class for interactive debugging.
	 */
	public static class DebugStep {
		private String description;
		private Runnable action;
		private long waitTime = 0;
		private boolean takeScreenshot = false;
		private boolean waitForUserInput = false;

		public DebugStep(String description) {
			this.description = description;
		}

		public DebugStep action(Runnable action) {
			this.action = action;
			return this;
		}

		public DebugStep waitTime(long waitTime) {
			this.waitTime = waitTime;
			return this;
		}

		public DebugStep takeScreenshot(boolean takeScreenshot) {
			this.takeScreenshot = takeScreenshot;
			return this;
		}

		public DebugStep waitForUserInput(boolean waitForUserInput) {
			this.waitForUserInput = waitForUserInput;
			return this;
		}
	}
}
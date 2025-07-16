package com.automation.utils;

import com.automation.pages.BasePage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

/**
 * Utility class for tab navigation using the tabSelection method. This class
 * demonstrates how to use the reusable tabSelection method for navigating to
 * different tabs in the workspace.
 */
public class TabNavigationHelper extends BasePage {

	public TabNavigationHelper(Page page) {
		super(page);
	}

	/**
	 * Navigate to Content tab using tabSelection method
	 */
	public void navigateToContentTab() {
		try {
			String contentTabLocator = tabSelection("Content");
			page.waitForSelector(contentTabLocator,
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			page.click(contentTabLocator);
			System.out.println("Successfully navigated to Content tab");
		} catch (Exception e) {
			System.err.println("Failed to navigate to Content tab: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Navigate to Intents tab using tabSelection method
	 */
	public void navigateToIntentsTab() {
		try {
			String intentsTabLocator = tabSelection("Intents");
			page.waitForSelector(intentsTabLocator,
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			page.click(intentsTabLocator);
			System.out.println("Successfully navigated to Intents tab");
		} catch (Exception e) {
			System.err.println("Failed to navigate to Intents tab: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Navigate to Entities tab using tabSelection method
	 */
	public void navigateToEntitiesTab() {
		try {
			String entitiesTabLocator = tabSelection("Entities");
			page.waitForSelector(entitiesTabLocator,
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			page.click(entitiesTabLocator);
			System.out.println("Successfully navigated to Entities tab");
		} catch (Exception e) {
			System.err.println("Failed to navigate to Entities tab: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Navigate to Teach tab using tabSelection method
	 */
	public void navigateToTeachTab() {
		try {
			String teachTabLocator = tabSelection("Teach");
			page.waitForSelector(teachTabLocator,
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			page.click(teachTabLocator);
			System.out.println("Successfully navigated to Teach tab");
		} catch (Exception e) {
			System.err.println("Failed to navigate to Teach tab: " + e.getMessage());
			throw e;
		}
	}

	/*
	 * 
	 * Navigate to Evaluate tab using tabSelection method
	 */

	public void navigateToEvaluateTab() {
		try {
			page.waitForTimeout(1000);
			String teachTabLocator = tabSelection("Evaluate");
			page.waitForSelector(teachTabLocator,
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			page.click(teachTabLocator);
			System.out.println("Successfully navigated to Evaluate tab");
		} catch (Exception e) {
			System.err.println("Failed to navigate to Evaluate tab: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * // * Generic method to navigate to any tab using tabSelection method // * //
	 * * @param tabName The name of the tab to navigate to (e.g., "Content", // *
	 * "Intents", "Entities", "Teach") //
	 */
//	public void navigateToTab(String tabName) {
//		try {
//			String tabLocator = tabSelection(tabName);
//			page.waitForSelector(tabLocator,
//					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
//			page.click(tabLocator);
//			System.out.println("Successfully navigated to " + tabName + " tab");
//		} catch (Exception e) {
//			System.err.println("Failed to navigate to " + tabName + " tab: " + e.getMessage());
//			throw e;
//		}
//	}

	/*
	 * Generic method to navigate to any tab using tabSelection method
	 * 
	 * @param tabName The name of the tab to navigate to (e.g., "Content",
	 * "Intents", "Entities", "Teach")
	 */
	public void navigateToTab(String tabName) {
		try {
			if (page.getByText(tabName).isVisible()) {
				page.getByText(tabName).click();
			}
			System.out.println("Successfully navigated to " + tabName + " tab");
		} catch (Exception e) {
			System.err.println("Failed to navigate to " + tabName + " tab: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Check if a tab is visible using tabSelection method
	 * 
	 * @param tabName The name of the tab to check
	 * @return true if the tab is visible, false otherwise
	 */
	public boolean isTabVisible(String tabName) {
		try {
			String tabLocator = tabSelection(tabName);
			return page.locator(tabLocator).isVisible();
		} catch (Exception e) {
			System.err.println("Error checking visibility of " + tabName + " tab: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Wait for a tab to be visible using tabSelection method
	 * 
	 * @param tabName   The name of the tab to wait for
	 * @param timeoutMs Timeout in milliseconds
	 */
	public void waitForTabVisible(String tabName, int timeoutMs) {
		try {
			String tabLocator = tabSelection(tabName);
			page.waitForSelector(tabLocator,
					new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(timeoutMs));
			System.out.println(tabName + " tab is now visible");
		} catch (Exception e) {
			System.err.println("Timeout waiting for " + tabName + " tab to be visible: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Get the XPath locator for any tab using tabSelection method
	 * 
	 * @param tabName The name of the tab
	 * @return The XPath locator string
	 */
	public String getTabLocator(String tabName) {
		return tabSelection(tabName);
	}

	/**
	 * Example usage method showing how to use all tab navigation methods
	 */
	public void demonstrateTabNavigation() {
		try {
			// Navigate to Content tab
			navigateToContentTab();
			page.waitForTimeout(1000);

			// Navigate to Intents tab
			navigateToIntentsTab();
			page.waitForTimeout(1000);

			// Navigate to Entities tab
			navigateToEntitiesTab();
			page.waitForTimeout(1000);

			// Navigate to Teach tab
			navigateToTeachTab();
			page.waitForTimeout(1000);

			// Use generic method to navigate back to Content
			navigateToTab("Content");

			System.out.println("All tab navigation demonstrations completed successfully");
		} catch (Exception e) {
			System.err.println("Error in tab navigation demonstration: " + e.getMessage());
		}
	}
}
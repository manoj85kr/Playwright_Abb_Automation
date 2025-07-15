package com.automation.utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.LoadState;
import java.time.Duration;

public class WaitHelper {
	private final Page page;
	private static final int DEFAULT_TIMEOUT = 15000; // 15 seconds in milliseconds

	public WaitHelper(Page page) {
		this.page = page;
	}

	public void waitForElementVisible(String selector) {
		page.locator(selector).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
	}

	public void waitForElementClickable(String selector) {
		page.locator(selector).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
	}

	public void waitForElementInvisible(String selector) {
		page.locator(selector).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
	}

	public void waitForTimeout(int milliseconds) {
		page.waitForTimeout(milliseconds);
	}

	public void waitForPageLoad() {
		page.waitForLoadState();
	}

	public void waitForNetworkIdle() {
		page.waitForLoadState(LoadState.NETWORKIDLE);
	}

	public void waitForDomContentLoaded() {
		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
	}
}
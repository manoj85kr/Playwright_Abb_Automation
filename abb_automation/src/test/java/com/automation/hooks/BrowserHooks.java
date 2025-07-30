package com.automation.hooks;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.automation.pages.TestContext;
import com.automation.utils.BrowserManager;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class BrowserHooks {

	private static final Logger logger = LogManager.getLogger(BrowserHooks.class);
	private static final ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();
	private static final ThreadLocal<Scenario> currentScenario = new ThreadLocal<>();

	private final TestContext context;

	public BrowserHooks(TestContext context) {
		// Use singleton TestContext to ensure data consistency
		this.context = context != null ? context : TestContext.getCurrentInstance();
		logger.info("BrowserHooks initialized with TestContext for thread: {}", Thread.currentThread().getId());
	}

	@BeforeMethod
	@Before(order = 0)
	public void globalSetup(Scenario scenario) {
		currentScenario.set(scenario);
		logger.info("Starting scenario: {} in thread: {}", scenario.getName(), Thread.currentThread().getId());
		try {
			Files.createDirectories(Paths.get("test-output/screenshots"));
		} catch (IOException e) {
			logger.error("Failed to create screenshots directory", e);
		}

		Page currentPage = context.getPage();
		pageThreadLocal.set(currentPage);
	}

	@AfterMethod
	@After(order = 1)
	public void captureOnFailure(Scenario scenario) {
		if (scenario.isFailed()) {
			String screenshotName = "failure_" + scenario.getName().replaceAll("\\s+", "_");
			takeScreenshot(screenshotName);
		}
	}

	@AfterMethod
	@After(order = 0)
	public void globalTearDown() {
		try {
			logger.info("Starting global teardown for thread: {}", Thread.currentThread().getId());
			
			Page currentPage = pageThreadLocal.get();
			if (currentPage != null && !currentPage.isClosed()) {
				try {
					currentPage.close();
				} catch (Exception e) {
					logger.warn("Error while closing Playwright page", e);
				}
			}

			// Close browser after each scenario
			try {
				BrowserManager.closeBrowser();
				logger.info("Browser closed after scenario");
			} catch (Exception e) {
				logger.error("Error closing browser after scenario", e);
			}

			// Use singleton TestContext cleanup
			TestContext.reset();
			pageThreadLocal.remove();
			currentScenario.remove();
			
			logger.info("Global teardown completed for thread: {}", Thread.currentThread().getId());
		} catch (Exception e) {
			logger.error("Error during global teardown", e);
		}
	}

	public static void takeScreenshot(String name) {
		try {
			Page currentPage = pageThreadLocal.get();
			Scenario scenario = currentScenario.get();
			if (currentPage != null && !currentPage.isClosed()) {
				Path path = Paths.get("test-output/screenshots", name + "_" + System.currentTimeMillis() + ".png");
				byte[] screenshotBytes = currentPage
						.screenshot(new Page.ScreenshotOptions().setPath(path).setFullPage(true));

				logger.info("Screenshot saved: {}", path.toString());

				if (scenario != null) {
					scenario.attach(screenshotBytes, "image/png", name);
				}
			}
		} catch (Exception e) {
			logger.error("Failed to take screenshot: " + name, e);
		}
	}
}
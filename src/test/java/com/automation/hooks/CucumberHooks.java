package com.automation.hooks;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.automation.config.PageProvider;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.automation.utils.BrowserManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Cucumber hooks for browser setup and teardown.
 * This class is responsible for initializing and cleaning up the browser for each scenario.
 */
public class CucumberHooks {
    private static final Logger logger = LogManager.getLogger(CucumberHooks.class);
    private final PageProvider pageProvider;
    private Page page;

    /**
     * Constructor for PicoContainer dependency injection.
     * 
     * @param pageProvider The page provider instance
     */
    public CucumberHooks(PageProvider pageProvider) {
        this.pageProvider = pageProvider;
    }

    /**
     * Setup hook that runs before each scenario.
     *
     * @param scenario The current scenario
     */
    @BeforeMethod
	@Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        logger.info("Starting scenario: " + scenario.getName());
        // Create output directories if they don't exist
        try {
            Files.createDirectories(Paths.get("test-output/screenshots"));
            Files.createDirectories(Paths.get("test-output/videos"));
        } catch (IOException e) {
            logger.error("Failed to create output directories", e);
        }

        // Get the page from the provider
        page = pageProvider.get();
        logger.info("Browser initialized for scenario: " + scenario.getName());
    }

    /**
     * Teardown hook that runs after each scenario.
     *
     * @param scenario The current scenario
     */
    @AfterMethod
	public void afterScenario(Scenario scenario) {
        logger.info("Finishing scenario: " + scenario.getName() + ", Status: " + scenario.getStatus());

        // Take a screenshot if the scenario failed
        if (scenario.isFailed()) {
            takeScreenshot(scenario, "failure");
        }

        // Close browser after each scenario
        try {
            BrowserManager.closeBrowser();
            logger.info("Browser closed after scenario: " + scenario.getName());
        } catch (Exception e) {
            logger.error("Error closing browser after scenario: " + scenario.getName(), e);
        }

        logger.info("Scenario completed: " + scenario.getName());
    }

    /**
     * Hook that runs after the last scenario to close all resources.
     */
    @AfterMethod
	@After(order = Integer.MAX_VALUE)
    public void afterAllScenarios() {
        // Close all Playwright resources
        pageProvider.close();
        logger.info("All Playwright resources closed");
    }

    /**
     * Hook that runs after each step to take a screenshot.
     *
     * @param scenario The current scenario
     */
    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                Page page = BrowserManager.getCurrentPage();
                if (page != null) {
                    String screenshotPath = "test-output/screenshots/" + scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + System.currentTimeMillis() + ".png";
                    page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)).setFullPage(true));
                    byte[] screenshotBytes = Files.readAllBytes(Paths.get(screenshotPath));
                    scenario.attach(screenshotBytes, "image/png", "Failure Screenshot");
                }
            } catch (Exception e) {
                logger.error("Error taking screenshot after step failure", e);
            }
        }
    }

    /**
     * Takes a screenshot and attaches it to the scenario.
     *
     * @param scenario The current scenario
     * @param prefix   A prefix for the screenshot name
     */
    private void takeScreenshot(Scenario scenario, String prefix) {
        if (page != null) {
            try {
                byte[] screenshot = page.screenshot();
                String screenshotName = prefix + "_" + System.currentTimeMillis() + ".png";
                scenario.attach(screenshot, "image/png", screenshotName);
                
                // Save the screenshot to a file
                Path screenshotPath = Paths.get("test-output/screenshots/" + screenshotName);
                Files.write(screenshotPath, screenshot);
                logger.info("Screenshot saved to: " + screenshotPath);
            } catch (Exception e) {
                logger.error("Failed to take screenshot", e);
            }
        } else {
            logger.warn("Cannot take screenshot, page is null");
        }
    }

    @AfterMethod
	@After(order = 1)
    public void cleanupBrowser() {
        try {
            BrowserManager.closeBrowser();
            logger.info("Browser closed successfully");
        } catch (Exception e) {
            logger.error("Error closing browser", e);
        }
    }
}

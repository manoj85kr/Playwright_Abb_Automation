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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Cucumber hooks for browser setup and teardown.
 * This class is responsible for initializing and cleaning up the browser for each scenario.
 */
public class CucumberHooks {
    private static final Logger logger = LogManager.getLogger(CucumberHooks.class);
    private final PageProvider pageProvider;
    private Page page;
    
    // Retry mechanism for Cucumber scenarios
    private static final int maxRetryCount = 2;
    private static final ConcurrentHashMap<String, AtomicInteger> scenarioRetryCounters = new ConcurrentHashMap<>();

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
        String scenarioKey = getScenarioKey(scenario);
        AtomicInteger retryCounter = scenarioRetryCounters.computeIfAbsent(scenarioKey, k -> new AtomicInteger(0));
        int currentRetryCount = retryCounter.get();
        
        if (currentRetryCount > 0) {
            logger.info("Retrying scenario: {} (Attempt {}/{})", 
                       scenario.getName(), currentRetryCount + 1, maxRetryCount + 1);
        }
        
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
        String scenarioKey = getScenarioKey(scenario);
        AtomicInteger retryCounter = scenarioRetryCounters.get(scenarioKey);
        
        logger.info("Finishing scenario: " + scenario.getName() + ", Status: " + scenario.getStatus());

        // Take a screenshot if the scenario failed
        if (scenario.isFailed()) {
            takeScreenshot(scenario, "failure");
            
            // Handle retry logic for failed scenarios
            if (retryCounter != null) {
                int currentRetryCount = retryCounter.get();
                
                if (currentRetryCount < maxRetryCount) {
                    retryCounter.incrementAndGet();
                    logger.info("Scenario failed, will retry: {} (Attempt {}/{})", 
                               scenario.getName(), currentRetryCount + 1, maxRetryCount + 1);
                    
                    // Don't close browser for retry - let it be reused
                    logger.info("Keeping browser open for retry of scenario: " + scenario.getName());
                    return; // Exit early to keep browser open
                } else {
                    logger.warn("Scenario: {} has reached maximum retry attempts ({})", 
                               scenario.getName(), maxRetryCount);
                    // Clean up retry counter for this scenario
                    scenarioRetryCounters.remove(scenarioKey);
                }
            } else {
                logger.warn("Scenario failed but no retry counter found: {}", scenario.getName());
            }
        } else {
            // Scenario passed, clean up retry counter
            if (retryCounter != null) {
                scenarioRetryCounters.remove(scenarioKey);
                logger.info("Scenario passed: {}", scenario.getName());
            }
        }

        // Close browser after each scenario (only if not retrying)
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
    
    /**
     * Get a unique key for the scenario
     */
    private String getScenarioKey(Scenario scenario) {
        return scenario.getId() + "_" + scenario.getName();
    }
    
    /**
     * Reset retry counters (useful for cleanup)
     */
    public static void resetRetryCounters() {
        scenarioRetryCounters.clear();
        logger.info("Cucumber retry counters reset");
    }
}

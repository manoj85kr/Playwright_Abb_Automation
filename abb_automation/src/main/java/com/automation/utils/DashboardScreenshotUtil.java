package com.automation.utils;

import com.microsoft.playwright.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

/**
 * Utility class to capture dashboard screenshot from HTML reports using Playwright
 */
public class DashboardScreenshotUtil {
    private static final Logger logger = LoggerFactory.getLogger(DashboardScreenshotUtil.class);
    
    private static final int VIEWPORT_WIDTH = 1920;
    private static final int VIEWPORT_HEIGHT = 1080;
    private static final int DASHBOARD_WAIT_TIMEOUT = 30000;
    private static final int ADDITIONAL_WAIT_TIME = 2000;
    
    /**
     * Takes a screenshot of the dashboard view from an HTML report
     * 
     * @param htmlReportPath Path to the HTML report file
     * @param outputPath Path where the screenshot should be saved
     * @return true if screenshot was taken successfully, false otherwise
     */
    public static boolean takeDashboardScreenshot(String htmlReportPath, String outputPath) {
        try (Playwright playwright = Playwright.create()) {
            logger.info("Starting Playwright to capture dashboard screenshot");
            
            // Launch browser in headless mode
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(true)
                .setArgs(Arrays.asList("--no-sandbox", "--disable-dev-shm-usage")));
            
            BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(VIEWPORT_WIDTH, VIEWPORT_HEIGHT));
            
            Page page = context.newPage();
            
            // Convert relative path to absolute file URL
            String absolutePath = new File(htmlReportPath).getAbsolutePath();
            String fileUrl = "file://" + absolutePath;
            
            logger.info("Opening report at: {}", fileUrl);
            page.navigate(fileUrl);
            
            // Wait for the page to load
            page.waitForLoadState();
            
            // Click the dashboard icon (bar chart) to switch to dashboard view
            logger.info("Switching to dashboard view");
            page.click("i.fa-bar-chart");
            
            // Wait for dashboard view to be visible
            page.waitForSelector(".dashboard-view", new Page.WaitForSelectorOptions()
                .setTimeout(DASHBOARD_WAIT_TIMEOUT));
            
            // Additional wait to ensure dashboard is fully loaded
            page.waitForTimeout(ADDITIONAL_WAIT_TIME);
            
            // Take screenshot of the dashboard view
            logger.info("Taking screenshot of dashboard view");
            Path screenshotPath = Paths.get(outputPath);
            page.screenshot(new Page.ScreenshotOptions()
                .setPath(screenshotPath)
                .setFullPage(true));
            
            logger.info("Dashboard screenshot saved to: {}", outputPath);
            
            browser.close();
            return true;
            
        } catch (Exception e) {
            logger.error("Failed to take dashboard screenshot: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Takes a dashboard screenshot with default naming convention
     * 
     * @param htmlReportPath Path to the HTML report file
     * @return Path to the generated screenshot, or null if failed
     */
    public static String takeDashboardScreenshot(String htmlReportPath) {
        String outputPath = htmlReportPath.replace(".html", "_dashboard.png");
        boolean success = takeDashboardScreenshot(htmlReportPath, outputPath);
        return success ? outputPath : null;
    }
} 
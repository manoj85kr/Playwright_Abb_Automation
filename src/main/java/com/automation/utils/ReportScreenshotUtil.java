package com.automation.utils;

import com.microsoft.playwright.*;
import java.nio.file.Paths;

public class ReportScreenshotUtil {
    public static String takeSummaryScreenshot(String reportPath, String outputImagePath) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();
            page.navigate("file://" + reportPath);

            // Wait for the page to load completely
            page.waitForLoadState();
            
            // Wait a bit more for charts to render
            			page.waitForTimeout(23000);

            // Try multiple selectors to capture the dashboard
            try {
                // First try the main dashboard container
                Locator dashboard = page.locator("div.container-fluid.dashboard-view");
                dashboard.waitFor(new Locator.WaitForOptions().setTimeout(10000));
                
                // Check if we have the complete dashboard with charts
                Locator charts = page.locator("canvas");
                if (charts.count() > 0) {
                    // Wait for charts to be visible
                    charts.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));
                }
                
                dashboard.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(outputImagePath)));
                return outputImagePath;
            } catch (Exception e) {
                try {
                    // Fallback: try to capture the entire body content
                    Locator body = page.locator("body");
                    body.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(outputImagePath)));
                    return outputImagePath + " (body captured)";
                } catch (Exception e2) {
                    // Last resort: capture the whole page
                    page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(outputImagePath)));
                    return outputImagePath + " (full page captured)";
                }
            }
        }
    }
} 
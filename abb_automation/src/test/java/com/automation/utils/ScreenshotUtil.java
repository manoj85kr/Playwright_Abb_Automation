package com.automation.utils;

import com.microsoft.playwright.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {
    private static final Logger logger = LoggerFactory.getLogger(ScreenshotUtil.class);

    public static String captureScreenshot(Page page, String screenshotName) {
        String dir = "test-output/screenshots/";
        File directory = new File(dir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = screenshotName + "_" + timestamp + ".png";
        String filePath = dir + fileName;
        try {
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(filePath)).setFullPage(true));
            logger.info("Screenshot saved at: {}", filePath);
            // Return the relative path from the report (test-output/) to the screenshot
            return "screenshots/" + fileName;
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: {}", e.getMessage());
            return null;
        }
    }

    public static String getScreenshotBase64(String screenshotPath) {
        try {
            java.nio.file.Path path = java.nio.file.Paths.get(screenshotPath);
            byte[] fileContent = java.nio.file.Files.readAllBytes(path);
            return java.util.Base64.getEncoder().encodeToString(fileContent);
        } catch (Exception e) {
            // Optionally log error
            return null;
        }
    }

    public static String captureSectionScreenshot(Page page, String selector, String screenshotName) {
        String dir = "test-output/screenshots/";
        File directory = new File(dir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = screenshotName + "_" + timestamp + ".png";
        String filePath = dir + fileName;
        try {
            com.microsoft.playwright.Locator section = page.locator(selector);
            // Try to wait for the section to be visible for up to 2 seconds
            boolean isVisible = false;
            try {
                section.waitFor(new com.microsoft.playwright.Locator.WaitForOptions().setTimeout(2000).setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE));
                isVisible = section.isVisible();
            } catch (Exception e) {
                // Ignore, will fallback
            }
            if (isVisible) {
                section.screenshot(new com.microsoft.playwright.Locator.ScreenshotOptions().setPath(Paths.get(filePath)));
                logger.info("Section screenshot saved at: {}", filePath);
            } else {
                logger.warn("Section selector '{}' not visible. Taking full-page screenshot instead.", selector);
                page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(filePath)).setFullPage(true));
                logger.info("Full-page screenshot saved at: {}", filePath);
            }
            return "screenshots/" + fileName;
        } catch (Exception e) {
            logger.error("Failed to capture section screenshot: {}", e.getMessage());
            return null;
        }
    }
} 
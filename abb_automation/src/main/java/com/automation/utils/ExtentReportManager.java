package com.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.config.Configuration;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.Paths;

/**
 * Extent Reports Manager for Unified Console AI Admin
 * Handles report configuration, test logging, and report generation
 */
public class ExtentReportManager {
    private static final Logger logger = LoggerFactory.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
    private static final String REPORT_DIR = "test-output";
    private static final String REPORT_NAME = "Unified_Console_AI_Admin_Report";
    
    // CSS styles for custom theming
    private static final String CUSTOM_CSS = """
        .badge { background-color: #007bff; }
        .pass-bg { background-color: #28a745 !important; color: #fff !important; }
        .info-bg { background-color: #ff9800 !important; color: #fff !important; }
        """;
    
    public static ExtentReports getInstance() {
        if (extent == null) {
            extent = createExtentReports();
        }
        return extent;
    }
    
    private static ExtentReports createExtentReports() {
        extent = new ExtentReports();
        
        // Create report directory if it doesn't exist
        File reportDir = new File(REPORT_DIR);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }
        
        // Configure Spark Reporter
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_DIR + "/" + REPORT_NAME + ".html");
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("Unified Console AI Admin - Test Execution Report");
        sparkReporter.config().setReportName("Automation Test Results");
        sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
        sparkReporter.config().setCss(CUSTOM_CSS);
        
        // Add system information
        addSystemInfo();
        
        extent.attachReporter(sparkReporter);
        
        logger.info("Extent Reports initialized successfully");
        return extent;
    }
    
    private static void addSystemInfo() {
        extent.setSystemInfo("Framework", "Playwright + Cucumber + TestNG");
        extent.setSystemInfo("Browser", "Chromium");
        extent.setSystemInfo("Environment", getEnvironment());
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("User", System.getProperty("user.name"));
    }
    
    private static String getEnvironment() {
        String env = System.getProperty("env");
        if (env == null || env.isEmpty()) {
            try {
                env = Configuration.getInstance().getProperty("Env");
            } catch (Exception e) {
                logger.warn("Could not read environment from config: {}", e.getMessage());
                env = "Unknown";
            }
        }
        return env;
    }
    
    public static ExtentTest getTest() {
        return test.get();
    }
    
    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }
    
    public static void startTest(String testName) {
        ExtentTest extentTest = getInstance().createTest(testName);
        setTest(extentTest);
        logger.info("Started test: {}", testName);
    }
    
    public static void endTest() {
        if (getTest() != null) {
            getInstance().flush();
            logger.info("Ended test: {}", getTest().getModel().getName());
        }
    }
    
    public static void logInfo(String message) {
        if (getTest() != null) {
            // Highlight method signatures in info logs
            String formatted = message.replaceAll("(\\w+\\([^)]*\\))", "<span style='color:#ff9800;font-weight:bold;'>$1</span>");
            getTest().log(Status.INFO, formatted);
            logger.info(message);
        }
    }
    
    public static void logPass(String message) {
        if (getTest() != null) {
            getTest().log(Status.PASS, message);
            logger.info("PASS: {}", message);
        }
    }
    
    public static void logFail(String message) {
        if (getTest() != null) {
            getTest().log(Status.FAIL, message);
            logger.error("FAIL: {}", message);
        }
    }
    
    public static void logWarning(String message) {
        if (getTest() != null) {
            getTest().log(Status.WARNING, message);
            logger.warn("WARNING: {}", message);
        }
    }
    
    public static void logSkip(String message) {
        if (getTest() != null) {
            getTest().log(Status.SKIP, message);
            logger.info("SKIP: {}", message);
        }
    }
    
    public static void addScreenshot(String screenshotPath, String title) {
        if (getTest() != null && screenshotPath != null) {
            try {
                File screenshotFile = new File(screenshotPath);
                if (screenshotFile.exists()) {
                    getTest().addScreenCaptureFromPath(screenshotPath, title);
                    logger.info("Screenshot added to Extent Reports: {} with title: {}", screenshotPath, title);
                } else {
                    logger.warn("Screenshot file not found: {}", screenshotPath);
                }
            } catch (Exception e) {
                logger.error("Error adding screenshot to Extent Reports: {}", e.getMessage());
            }
        } else {
            logger.warn("Cannot add screenshot - test is null or screenshot path is null");
        }
    }
    
    /**
     * Captures a screenshot for the current test step and adds it to Extent Reports
     * 
     * @param stepName Name of the current step
     * @param status Status of the step (PASS/FAIL/SKIP)
     */
    public static void captureStepScreenshot(String stepName, String status) {
        if (getTest() != null) {
            try {
                // Create screenshots directory if it doesn't exist
                File screenshotsDir = new File("test-output/screenshots");
                if (!screenshotsDir.exists()) {
                    screenshotsDir.mkdirs();
                }
                
                String timestamp = String.valueOf(System.currentTimeMillis());
                String screenshotName = stepName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
                String screenshotPath = "test-output/screenshots/" + screenshotName;
                
                // Log the screenshot request - actual capture should be done in hooks or step definitions
                logger.info("Step screenshot capture requested: {} - {}", stepName, status);
                
            } catch (Exception e) {
                logger.error("Failed to capture step screenshot: {}", e.getMessage());
            }
        }
    }
    
    /**
     * Captures a screenshot using the provided page and adds it to Extent Reports
     * 
     * @param page Playwright page instance
     * @param stepName Name of the current step
     * @param status Status of the step (PASS/FAIL/SKIP)
     */
    public static void captureStepScreenshot(com.microsoft.playwright.Page page, String stepName, String status) {
        if (getTest() != null && page != null) {
            try {
                // Create screenshots directory if it doesn't exist
                File screenshotsDir = new File("test-output/screenshots");
                if (!screenshotsDir.exists()) {
                    screenshotsDir.mkdirs();
                }
                
                String timestamp = String.valueOf(System.currentTimeMillis());
                String screenshotName = stepName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
                String screenshotPath = "test-output/screenshots/" + screenshotName;
                
                // Take screenshot using Playwright
                page.screenshot(new com.microsoft.playwright.Page.ScreenshotOptions()
                    .setPath(Paths.get(screenshotPath))
                    .setFullPage(true));
                
                // Add screenshot to Extent Reports
                addScreenshot(screenshotPath, stepName + " - " + status);
                logger.info("Screenshot captured and added to Extent Reports: {} - {}", stepName, status);
                
            } catch (Exception e) {
                logger.error("Failed to capture step screenshot: {}", e.getMessage());
            }
        }
    }
    
    /**
     * Logs a step with screenshot capture
     * 
     * @param message Step message
     * @param status Step status
     */
    public static void logStepWithScreenshot(String message, Status status) {
        if (getTest() != null) {
            // Log the step
            getTest().log(status, message);
            
            // Capture screenshot for the step
            captureStepScreenshot(message, status.toString());
            
            // Log to console
            switch (status) {
                case PASS:
                    logger.info("PASS: {}", message);
                    break;
                case FAIL:
                    logger.error("FAIL: {}", message);
                    break;
                case SKIP:
                    logger.info("SKIP: {}", message);
                    break;
                case WARNING:
                    logger.warn("WARNING: {}", message);
                    break;
                default:
                    logger.info("INFO: {}", message);
            }
        }
    }
    
    public static String getReportPath() {
        return REPORT_DIR + "/" + REPORT_NAME + ".html";
    }
    
    public static void flush() {
        if (extent != null) {
            extent.flush();
            logger.info("Extent Reports flushed successfully");
        }
    }
} 
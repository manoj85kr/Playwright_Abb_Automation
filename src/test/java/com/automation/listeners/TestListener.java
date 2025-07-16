package com.automation.listeners;

import com.automation.utils.ExtentReportManager;
import com.automation.utils.TestMoConfig;
import com.automation.utils.TestMoSetup;
import com.automation.utils.RetryManager;
import com.automation.utils.RetryAnalyzer;
import com.automation.config.RetryConfig;
import com.aventstack.extentreports.Status;
import com.testMo.TestMoScenario;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener for Unified Console AI Admin
 * Integrates with Extent Reports for detailed test reporting
 * Handles failed scenario tracking for retry mechanism
 * Coordinates with RetryAnalyzer for proper retry handling
 * Filters out runScenario method to show only actual scenario names
 */
public class TestListener implements ITestListener {
    
    // Flag to track if we should report this test
    private static boolean shouldReportTest = true;
    
    @Override
    public void onTestStart(ITestResult result) {
        // Filter out runScenario method - don't report it
        if ("runScenario".equals(result.getMethod().getMethodName())) {
            shouldReportTest = false;
            return;
        }
        
        shouldReportTest = true;
        String testKey = getTestKey(result);
        int currentRetryCount = RetryAnalyzer.getCurrentRetryCount(testKey);
        
        if (currentRetryCount > 0) {
            ExtentReportManager.startTest(result.getName() + " (Retry " + currentRetryCount + ")");
            ExtentReportManager.logInfo("🔄 Retrying test: " + result.getName() + " (Attempt " + (currentRetryCount + 1) + "/" + (RetryAnalyzer.getMaxRetryCount() + 1) + ")");
        } else {
            ExtentReportManager.startTest(result.getName());
            ExtentReportManager.logInfo("🚀 Starting test: " + result.getName());
        }
        
        ExtentReportManager.logInfo("Test method: " + result.getMethod().getMethodName());
        ExtentReportManager.logInfo("Test class: " + result.getTestClass().getName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        // Skip reporting for runScenario method
        if (!shouldReportTest || "runScenario".equals(result.getMethod().getMethodName())) {
            return;
        }
        
        String testKey = getTestKey(result);
        int retryCount = RetryAnalyzer.getCurrentRetryCount(testKey);
        
        if (retryCount > 0) {
            ExtentReportManager.logPass("✅ Test passed after retry: " + result.getName() + " (Retry attempts: " + retryCount + ")");
        } else {
            ExtentReportManager.logPass("✅ Test passed: " + result.getName());
        }
        
        ExtentReportManager.logInfo("Execution time: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
        
        // TestMo Integration - Update test case execution status
        if (TestMoConfig.isTestMoEnabled()) {
            try {
                TestMoScenario testMoScenario = TestMoSetup.createTestMoScenario();
                String testCaseID = testMoScenario.getTestCaseId(result.getName());
                String tcStatus = "PASS";
                testMoScenario.updateTestCase(testCaseID, tcStatus);
                ExtentReportManager.logInfo("TestMo status updated for: " + result.getName() + " with status: " + tcStatus);
            } catch (Exception e) {
                ExtentReportManager.logWarning("TestMo integration failed for " + result.getName() + ": " + e.getMessage());
                // Continue execution even if TestMo fails
            }
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        // Skip reporting for runScenario method
        if (!shouldReportTest || "runScenario".equals(result.getMethod().getMethodName())) {
            return;
        }
        
        String testKey = getTestKey(result);
        int retryCount = RetryAnalyzer.getCurrentRetryCount(testKey);
        
        if (retryCount > 0) {
            ExtentReportManager.logFail("❌ Test failed after retry: " + result.getName() + " (Retry attempts: " + retryCount + ")");
        } else {
            ExtentReportManager.logFail("❌ Test failed: " + result.getName());
        }
        
        if (result.getThrowable() != null) {
            ExtentReportManager.logFail("Error: " + result.getThrowable().getMessage());
            
            // Log detailed error information for debugging
            if (result.getThrowable().getStackTrace() != null && result.getThrowable().getStackTrace().length > 0) {
                ExtentReportManager.logFail("Stack trace: " + result.getThrowable().getStackTrace()[0]);
            }
        }
        
        // Track failed scenario for retry using RetryManager
        String scenarioName = result.getName();
        RetryManager.addFailedScenario(scenarioName);
        ExtentReportManager.logWarning("Added to failed scenarios list: " + scenarioName);
        
        // TestMo Integration - Update test case execution status
        if (TestMoConfig.isTestMoEnabled()) {
            try {
                TestMoScenario testMoScenario = TestMoSetup.createTestMoScenario();
                String testCaseID = testMoScenario.getTestCaseId(result.getName());
                String tcStatus = "FAIL";
                testMoScenario.updateTestCase(testCaseID, tcStatus);
                ExtentReportManager.logInfo("TestMo status updated for: " + result.getName() + " with status: " + tcStatus);
            } catch (Exception e) {
                ExtentReportManager.logWarning("TestMo integration failed for " + result.getName() + ": " + e.getMessage());
                // Continue execution even if TestMo fails
            }
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        // Skip reporting for runScenario method
        if (!shouldReportTest || "runScenario".equals(result.getMethod().getMethodName())) {
            return;
        }
        
        ExtentReportManager.logSkip("⏭️ Test skipped: " + result.getName());
        if (result.getThrowable() != null) {
            ExtentReportManager.logSkip("Reason: " + result.getThrowable().getMessage());
        }
        
        // TestMo Integration - Update test case execution status
        if (TestMoConfig.isTestMoEnabled()) {
            try {
                TestMoScenario testMoScenario = TestMoSetup.createTestMoScenario();
                String testCaseID = testMoScenario.getTestCaseId(result.getName());
                String tcStatus = "SKIPPED";
                testMoScenario.updateTestCase(testCaseID, tcStatus);
                ExtentReportManager.logInfo("TestMo status updated for: " + result.getName() + " with status: " + tcStatus);
            } catch (Exception e) {
                ExtentReportManager.logWarning("TestMo integration failed for " + result.getName() + ": " + e.getMessage());
                // Continue execution even if TestMo fails
            }
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Skip reporting for runScenario method
        if (!shouldReportTest || "runScenario".equals(result.getMethod().getMethodName())) {
            return;
        }
        
        ExtentReportManager.logWarning("⚠️ Test failed but within success percentage: " + result.getName());
    }
    
    @Override
    public void onStart(ITestContext context) {
        // Initialize retry configuration first
        RetryAnalyzer.initializeRetryConfig();
        
        // Initialize TestMo configuration
        TestMoConfig.initializeTestMo();
        TestMoSetup.setupTestMo();
        
        // Clear previous failed scenarios
        RetryManager.clearFailedScenarios();
        
        // Reset retry counters
        RetryAnalyzer.resetRetryCounters();
        
        ExtentReportManager.getInstance();
        ExtentReportManager.logInfo("Test suite started: " + context.getName());
        ExtentReportManager.logInfo("Retry configuration: Max retries = " + RetryConfig.getMaxRetryCount() + ", Delay = " + RetryConfig.getRetryDelayMs() + "ms");
    }
    
    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.logInfo("Test suite finished: " + context.getName());
        
        // Count only actual scenario tests (excluding runScenario)
        int totalTests = 0;
        int passedTests = 0;
        int failedTests = 0;
        int skippedTests = 0;
        
        // Count from passed tests
        for (ITestResult result : context.getPassedTests().getAllResults()) {
            if (!"runScenario".equals(result.getMethod().getMethodName())) {
                totalTests++;
                passedTests++;
            }
        }
        
        // Count from failed tests
        for (ITestResult result : context.getFailedTests().getAllResults()) {
            if (!"runScenario".equals(result.getMethod().getMethodName())) {
                totalTests++;
                failedTests++;
            }
        }
        
        // Count from skipped tests
        for (ITestResult result : context.getSkippedTests().getAllResults()) {
            if (!"runScenario".equals(result.getMethod().getMethodName())) {
                totalTests++;
                skippedTests++;
            }
        }
        
        ExtentReportManager.logInfo("Total scenarios: " + totalTests);
        ExtentReportManager.logInfo("Passed: " + passedTests);
        ExtentReportManager.logInfo("Failed: " + failedTests);
        ExtentReportManager.logInfo("Skipped: " + skippedTests);
        
        // Log retry statistics
        ExtentReportManager.logInfo("Retry Statistics:\n" + RetryAnalyzer.getRetryStatistics());
        
        // Write failed scenarios to file for retry
        RetryManager.writeFailedScenariosToFile();
        
        // Generate retry report and statistics
        RetryManager.generateRetryReport();
        RetryManager.printRetryStatistics();
        
        ExtentReportManager.flush();
    }
    
    /**
     * Get a unique key for the test method (same as RetryAnalyzer)
     */
    private String getTestKey(ITestResult result) {
        String className = result.getTestClass().getName();
        String methodName = result.getMethod().getMethodName();
        String testName = result.getName();
        
        // For Cucumber scenarios, use the scenario name as key
        if (testName != null && !testName.equals(methodName)) {
            return className + "." + testName;
        }
        
        return className + "." + methodName;
    }
} 
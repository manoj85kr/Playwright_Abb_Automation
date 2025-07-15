package com.automation.listeners;

import com.automation.utils.ExtentReportManager;
import com.aventstack.extentreports.Status;
import com.testMo.TestMoScenario;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
// TestMo Integration Import

/**
 * TestNG Listener for Unified Console AI Admin
 * Integrates with Extent Reports for detailed test reporting
 */
public class TestListener implements ITestListener {
    
    @Override
    public void onTestStart(ITestResult result) {
        ExtentReportManager.startTest(result.getName());
        ExtentReportManager.logInfo("Test started: " + result.getName());
        ExtentReportManager.logInfo("Test method: " + result.getMethod().getMethodName());
        ExtentReportManager.logInfo("Test class: " + result.getTestClass().getName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.logPass("Test passed: " + result.getName());
        ExtentReportManager.logInfo("Execution time: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
        
        // TestMo Integration - Update test case execution status
        try {
            TestMoScenario testMoScenario = new TestMoScenario();
            String testCaseID = testMoScenario.getTestCaseId(result.getName());
            String tcStatus = "PASS";
            testMoScenario.updateTestCase(testCaseID, tcStatus);
            ExtentReportManager.logInfo("TestMo status updated for: " + result.getName() + " with status: " + tcStatus);
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to update TestMo status: " + e.getMessage());
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.logFail("Test failed: " + result.getName());
        if (result.getThrowable() != null) {
            ExtentReportManager.logFail("Error: " + result.getThrowable().getMessage());
        }
        
        // TestMo Integration - Update test case execution status
        try {
            TestMoScenario testMoScenario = new TestMoScenario();
            String testCaseID = testMoScenario.getTestCaseId(result.getName());
            String tcStatus = "FAIL";
            testMoScenario.updateTestCase(testCaseID, tcStatus);
            ExtentReportManager.logInfo("TestMo status updated for: " + result.getName() + " with status: " + tcStatus);
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to update TestMo status: " + e.getMessage());
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.logSkip("Test skipped: " + result.getName());
        if (result.getThrowable() != null) {
            ExtentReportManager.logSkip("Reason: " + result.getThrowable().getMessage());
        }
        
        // TestMo Integration - Update test case execution status
        try {
            TestMoScenario testMoScenario = new TestMoScenario();
            String testCaseID = testMoScenario.getTestCaseId(result.getName());
            String tcStatus = "SKIPPED";
            testMoScenario.updateTestCase(testCaseID, tcStatus);
            ExtentReportManager.logInfo("TestMo status updated for: " + result.getName() + " with status: " + tcStatus);
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to update TestMo status: " + e.getMessage());
        }
        
        ExtentReportManager.endTest();
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ExtentReportManager.logWarning("Test failed but within success percentage: " + result.getName());
    }
    
    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.getInstance();
        ExtentReportManager.logInfo("Test suite started: " + context.getName());
    }
    
    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.logInfo("Test suite finished: " + context.getName());
        ExtentReportManager.logInfo("Total tests: " + context.getAllTestMethods().length);
        ExtentReportManager.logInfo("Passed: " + context.getPassedTests().size());
        ExtentReportManager.logInfo("Failed: " + context.getFailedTests().size());
        ExtentReportManager.logInfo("Skipped: " + context.getSkippedTests().size());
        ExtentReportManager.flush();
    }
} 
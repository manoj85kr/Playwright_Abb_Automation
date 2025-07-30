package com.automation.listeners;

import com.automation.utils.ExtentReportManager;
import com.automation.utils.EmailReportSender;
import com.automation.utils.EmailConfigLoader;
import com.automation.utils.TestMoConfig;
import com.aventstack.extentreports.Status;
import com.testMo.TestMo;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestRunFinished;
import io.cucumber.plugin.event.TestRunStarted;
import io.cucumber.plugin.event.TestCaseFinished;
import io.cucumber.plugin.event.TestCaseStarted;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestStepStarted;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Cucumber Extent Listener for Unified Console AI Admin
 * Integrates Cucumber with Extent Reports for detailed test reporting
 */
public class CucumberExtentListener implements ConcurrentEventListener {
    
    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestRunStarted.class, this::handleTestRunStarted);
        publisher.registerHandlerFor(TestRunFinished.class, this::handleTestRunFinished);
        publisher.registerHandlerFor(TestCaseStarted.class, this::handleTestCaseStarted);
        publisher.registerHandlerFor(TestCaseFinished.class, this::handleTestCaseFinished);
        publisher.registerHandlerFor(TestStepStarted.class, this::handleTestStepStarted);
        publisher.registerHandlerFor(TestStepFinished.class, this::handleTestStepFinished);
    }
    
    private void handleTestRunStarted(TestRunStarted event) {
        ExtentReportManager.getInstance();
        ExtentReportManager.logInfo("Test execution started at: " + 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
    
    private void handleTestRunFinished(TestRunFinished event) {
        ExtentReportManager.logInfo("Test execution completed at: " + 
            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        ExtentReportManager.flush();
        
        // Send email report after test execution completes
        try {
            String reportPath = "test-output/Unified_Console_AI_Admin_Report.html";
            EmailReportSender.EmailConfig config = EmailConfigLoader.loadConfig();
            EmailReportSender sender = new EmailReportSender(config);
            sender.sendReport(reportPath);
            ExtentReportManager.logInfo("Test execution report sent via email successfully");
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to send email report: " + e.getMessage());
        }
    }
    
    private void handleTestCaseStarted(TestCaseStarted event) {
        ExtentReportManager.startTest(event.getTestCase().getName());
        ExtentReportManager.logInfo("Test case started: " + event.getTestCase().getName());
    }
    
    private void handleTestCaseFinished(TestCaseFinished event) {
        if (event.getResult().getStatus().name().equals("PASSED")) {
            ExtentReportManager.logPass("Test case passed: " + event.getTestCase().getName());
        } else if (event.getResult().getStatus().name().equals("FAILED")) {
            ExtentReportManager.logFail("Test case failed: " + event.getTestCase().getName());
            if (event.getResult().getError() != null) {
                ExtentReportManager.logFail("Error: " + event.getResult().getError().getMessage());
            }
        } else {
            ExtentReportManager.logSkip("Test case skipped: " + event.getTestCase().getName());
        }
        
        // TestMo Integration - Update test case execution status
        try {
            // Check if TestMo is enabled and configured
            if (!TestMoConfig.isTestMoEnabled()) {
                ExtentReportManager.logInfo("TestMo is disabled, skipping status update for: " + event.getTestCase().getName());
                return;
            }
            
            TestMo testMo = TestMoConfig.getTestMoInstance();
            if (testMo == null) {
                ExtentReportManager.logWarning("TestMo instance not available, skipping status update");
                return;
            }
            
            String testCaseID = testMo.getTestCaseId(event.getTestCase().getName(), "");
            if (testCaseID == null || testCaseID.trim().isEmpty()) {
                ExtentReportManager.logWarning("No TestMo test case ID found for: " + event.getTestCase().getName());
                return;
            }
            
            String tcStatus;
            // Map Cucumber status to TestMo status
            if (event.getResult().getStatus().name().equals("PASSED")) {
                tcStatus = "PASS";
            } else if (event.getResult().getStatus().name().equals("FAILED")) {
                tcStatus = "FAIL";
            } else {
                tcStatus = "SKIPPED";
            }
            
            testMo.updateTestCase(testCaseID, tcStatus);
            ExtentReportManager.logInfo("TestMo status updated for: " + event.getTestCase().getName() + " with status: " + tcStatus);
            
        } catch (Exception e) {
            ExtentReportManager.logFail("Failed to update TestMo status: " + e.getMessage());
        }
        
        ExtentReportManager.endTest();
    }
    
    private void handleTestStepStarted(TestStepStarted event) {
        ExtentReportManager.logInfo("Test step started: " + event.getTestStep().getCodeLocation());
    }
    
    private void handleTestStepFinished(TestStepFinished event) {
        if (event.getResult().getStatus().name().equals("PASSED")) {
            ExtentReportManager.logPass("Test step passed");
        } else if (event.getResult().getStatus().name().equals("FAILED")) {
            ExtentReportManager.logFail("Test step failed");
            if (event.getResult().getError() != null) {
                ExtentReportManager.logFail("Error: " + event.getResult().getError().getMessage());
            }
        } else {
            ExtentReportManager.logSkip("Test step skipped");
        }
    }
} 
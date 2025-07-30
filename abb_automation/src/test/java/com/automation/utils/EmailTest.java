package com.automation.utils;

import java.util.Arrays;
import org.testng.annotations.Test;
import com.automation.config.Configuration;

/**
 * Email Test Utility for Unified Console AI Admin
 * Demonstrates email functionality with report sending
 */
public class EmailTest {
    
    public static void main(String[] args) {
        System.out.println("Loading email config...");
        EmailReportSender.EmailConfig config = EmailConfigLoader.loadConfig();
        System.out.println("Loaded config:");
        System.out.println("smtpHost: " + config.getSmtpHost());
        System.out.println("smtpPort: " + config.getSmtpPort());
        System.out.println("username: " + config.getUsername());
        System.out.println("password: " + (config.getPassword() != null && !config.getPassword().isEmpty() ? "***" : "(empty)"));
        System.out.println("fromEmail: " + config.getFromEmail());
        System.out.println("fromName: " + config.getFromName());
        System.out.println("subject: " + config.getSubject());
        System.out.println("toEmails: " + Arrays.toString(config.getToEmails()));
        System.out.println("ccEmails: " + Arrays.toString(config.getCcEmails()));
        System.out.println("bccEmails: " + Arrays.toString(config.getBccEmails()));

        // Send test report with correct path
        String reportPath = "test-output/Unified_Console_AI_Admin_Report.html";
        try {
            EmailReportSender sender = new EmailReportSender(config);
            sender.sendReport(reportPath);
            System.out.println("Email with report and screenshots sent successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception while sending email: " + e.getMessage());
        }
    }

    @Test
    public void sendTestReport() {
        String reportPath = "test-output/Unified_Console_AI_Admin_Report.html";
        EmailReportSender.EmailConfig config = EmailConfigLoader.loadConfig();
        EmailReportSender sender = new EmailReportSender(config);
        sender.sendReport(reportPath);
    }
    
    @Test
    public void testEmailConfigLoading() {
        EmailReportSender.EmailConfig config = EmailConfigLoader.loadConfig();
        assert config.getSmtpHost() != null : "SMTP host should not be null";
        assert config.getSmtpPort() > 0 : "SMTP port should be positive";
        assert config.getSubject() != null : "Subject should not be null";
        assert config.getToEmails() != null : "To emails should not be null";
        System.out.println("Email config loaded successfully with subject: " + config.getSubject());
    }
    
    @Test
    public void testEnvironmentDetection() {
        try {
            String environment = Configuration.getInstance().getProperty("Env");
            System.out.println("Current environment from config: " + environment);
            assert environment != null : "Environment should not be null";
            assert !environment.trim().isEmpty() : "Environment should not be empty";
            System.out.println("Environment detection working correctly: " + environment);
        } catch (Exception e) {
            System.out.println("Environment detection failed: " + e.getMessage());
            throw e;
        }
    }
} 
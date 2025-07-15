package com.automation.utils;

import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.config.Configuration;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.io.FileInputStream;

/**
 * Email Report Sender for Unified Console AI Admin
 * Sends test execution reports via email with attachments and screenshots
 */
public class EmailReportSender {
    private static final Logger logger = LoggerFactory.getLogger(EmailReportSender.class);
    
    private final String smtpHost;
    private final int smtpPort;
    private final String username;
    private final String password;
    private final String fromEmail;
    private final String fromName;
    private final String subject;
    private final String[] toEmails;
    private final String[] ccEmails;
    private final String[] bccEmails;
    
    public EmailReportSender(EmailConfig config) {
        this.smtpHost = config.getSmtpHost();
        this.smtpPort = config.getSmtpPort();
        this.username = config.getUsername();
        this.password = config.getPassword();
        this.fromEmail = config.getFromEmail();
        this.fromName = config.getFromName();
        this.subject = config.getSubject();
        this.toEmails = config.getToEmails();
        this.ccEmails = config.getCcEmails();
        this.bccEmails = config.getBccEmails();
    }
    
    public void sendReport(String reportPath) {
        // Generate dashboard screenshot only
        String dashboardScreenshotPath = reportPath.replace(".html", "_dashboard.png");
        
        // Generate dashboard screenshot
        try {
            String dashboardPath = DashboardScreenshotUtil.takeDashboardScreenshot(reportPath);
            if (dashboardPath != null) {
                logger.info("Dashboard screenshot generated: {}", dashboardPath);
            } else {
                logger.warn("Failed to generate dashboard screenshot");
            }
        } catch (Exception e) {
            logger.warn("Failed to generate dashboard screenshot: {}", e.getMessage());
        }
        
        String subjectWithEnv = generateSubjectWithEnvironment();
        sendReportWithZipAndDashboard(reportPath, dashboardScreenshotPath, subjectWithEnv);
    }
    
    private String generateSubjectWithEnvironment() {
        String baseSubject = this.subject;
        String environment = "Unknown";
        
        try {
            environment = Configuration.getInstance().getProperty("Env");
            if (environment == null || environment.trim().isEmpty()) {
                environment = "Unknown";
            }
        } catch (Exception e) {
            logger.warn("Could not read environment from config: {}", e.getMessage());
        }
        
        // Add environment to subject if it's not already included
        if (!baseSubject.contains(environment)) {
            return String.format("[%s] %s", environment, baseSubject);
        }
        
        return baseSubject;
    }
    
    private void sendReportWithZipAndDashboard(String reportPath, String dashboardScreenshotPath, String subject) {
        try {
            // Zip the report
            String zipPath = reportPath.replace(".html", ".zip");
            zipFile(reportPath, zipPath);
            logger.info("Zipped report: {} -> {}", reportPath, zipPath);

            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", smtpHost);
            props.put("mail.smtp.port", String.valueOf(smtpPort));
            
            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });
            
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail, fromName));
            
            // Set recipients
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(String.join(",", toEmails)));
            
            if (ccEmails != null && ccEmails.length > 0) {
                message.setRecipients(Message.RecipientType.CC, InternetAddress.parse(String.join(",", ccEmails)));
            }
            
            if (bccEmails != null && bccEmails.length > 0) {
                message.setRecipients(Message.RecipientType.BCC, InternetAddress.parse(String.join(",", bccEmails)));
            }
            
            message.setSubject(subject);
            
            // Create multipart message
            Multipart multipart = new MimeMultipart();
            
            // Add text content with embedded dashboard screenshot
            String emailBody = createEmailBodyWithDashboard(reportPath, dashboardScreenshotPath);
            BodyPart htmlPart = new MimeBodyPart();
            htmlPart.setContent(emailBody, "text/html; charset=utf-8");
            multipart.addBodyPart(htmlPart);
            
            // Attach dashboard screenshot as a separate file
            if (dashboardScreenshotPath != null && Files.exists(Paths.get(dashboardScreenshotPath))) {
                logger.info("Attaching dashboard screenshot as separate file: {}", dashboardScreenshotPath);
                BodyPart dashboardPart = new MimeBodyPart();
                DataSource dashboardSource = new FileDataSource(new File(dashboardScreenshotPath));
                dashboardPart.setDataHandler(new DataHandler(dashboardSource));
                dashboardPart.setFileName("test_report_dashboard.png");
                dashboardPart.setHeader("Content-ID", "<dashboard>");
                multipart.addBodyPart(dashboardPart);
                logger.info("Dashboard screenshot attached successfully");
            }
            
            // Attach zipped report
            if (zipPath != null && Files.exists(Paths.get(zipPath))) {
                logger.info("Attaching zipped report file: {}", zipPath);
                BodyPart attachmentPart = new MimeBodyPart();
                DataSource source = new FileDataSource(new File(zipPath));
                attachmentPart.setDataHandler(new DataHandler(source));
                attachmentPart.setFileName("Unified_Console_AI_Admin_Report.zip");
                multipart.addBodyPart(attachmentPart);
                logger.info("Zipped report file attached successfully");
            } else {
                logger.warn("Zipped report file not found at path: {}", zipPath);
            }
            
            message.setContent(multipart);
            
            // Send the message
            Transport.send(message);
            logger.info("Test execution zipped report sent successfully to: {}", String.join(", ", toEmails));
            
        } catch (Exception e) {
            logger.error("Failed to send zipped email report: {}", e.getMessage(), e);
        }
    }
    
    private String createEmailBodyWithDashboard(String reportPath, String dashboardScreenshotPath) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        // Get environment from config
        String environment = "Unknown";
        try {
            environment = Configuration.getInstance().getProperty("Env");
            if (environment == null || environment.trim().isEmpty()) {
                environment = "Unknown";
            }
        } catch (Exception e) {
            logger.warn("Could not read environment from config: {}", e.getMessage());
        }
        
        StringBuilder emailBody = new StringBuilder();
        
        emailBody.append("""
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <title>Test Execution Report</title>
                <style>
                    body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
                    .container { max-width: 800px; margin: 0 auto; background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
                    .header { text-align: center; border-bottom: 2px solid #007bff; padding-bottom: 10px; margin-bottom: 20px; }
                    .header h1 { color: #007bff; margin: 0; }
                    .info-table { width: 100%%; border-collapse: collapse; margin: 20px 0; }
                    .info-table th, .info-table td { padding: 8px; text-align: left; border-bottom: 1px solid #ddd; }
                    .info-table th { background-color: #f8f9fa; font-weight: bold; }
                    .dashboard-img { max-width: 100%%; border: 2px solid #bdc3c7; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); margin: 20px 0; }
                    .footer { margin-top: 30px; padding-top: 20px; border-top: 1px solid #ddd; text-align: center; color: #666; }
                    .highlight { background-color: #fff3cd; padding: 10px; border-radius: 4px; border-left: 4px solid #ffc107; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>🚀 Test Execution Report</h1>
                        <p><strong>Generated on:</strong> %s</p>
                    </div>
                    
                    <div class="highlight">
                        <h3>📊 Dashboard Overview</h3>
                        <p>Below is a snapshot of the test execution dashboard showing key metrics and results.</p>
                    </div>
                    
                    <table class="info-table">
                        <tr>
                            <th>Environment</th>
                            <td>%s</td>
                        </tr>
                        <tr>
                            <th>Framework</th>
                            <td>Playwright + Cucumber + TestNG</td>
                        </tr>
                        <tr>
                            <th>Browser</th>
                            <td>Chromium</td>
                        </tr>
                        <tr>
                            <th>Report Type</th>
                            <td>Extent Reports with Dashboard View</td>
                        </tr>
                    </table>
                    
                    <div style="text-align: center;">
                        <img src="cid:dashboard" alt="Test Report Dashboard" class="dashboard-img">
                        <p><em>📋 Above is a snapshot of the test execution dashboard. The complete detailed report is attached as a ZIP file.</em></p>
                    </div>
                    
                    <div class="footer">
                        <p><strong>Note:</strong> This is an automated test execution report. For detailed analysis, please refer to the attached ZIP file.</p>
                        <p>Generated by Unified Console AI Admin Automation Framework</p>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(timestamp, environment));
        
        // Embed dashboard screenshot if available
        try {
            if (dashboardScreenshotPath != null && Files.exists(Paths.get(dashboardScreenshotPath))) {
                logger.info("Found dashboard screenshot at: {}", dashboardScreenshotPath);
                logger.info("Successfully embedded dashboard screenshot in email body using Content-ID");
            } else {
                logger.warn("Dashboard screenshot not found at: {}", dashboardScreenshotPath);
            }
        } catch (Exception e) {
            logger.error("Error processing dashboard screenshot: {}", e.getMessage());
        }
        
        logger.info("Email body generated successfully with embedded screenshot");
        return emailBody.toString();
    }
    
    private void zipFile(String filePath, String zipPath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath);
             ZipOutputStream zos = new ZipOutputStream(new java.io.FileOutputStream(zipPath))) {
            
            ZipEntry zipEntry = new ZipEntry(new File(filePath).getName());
            zos.putNextEntry(zipEntry);
            
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                zos.write(buffer, 0, length);
            }
            
            zos.closeEntry();
        }
    }
    
    private void deleteFileIfExists(String path) {
        try {
            File file = new File(path);
            if (file.exists()) {
                if (file.delete()) {
                    logger.info("Deleted file: {}", path);
                } else {
                    logger.warn("Failed to delete file: {}", path);
                }
            }
        } catch (Exception e) {
            logger.error("Error deleting file {}: {}", path, e.getMessage());
        }
    }
    
    private void deleteFileEverywhere(String fileName) {
        try {
            // Delete from current directory
            deleteFileIfExists(fileName);
            
            // Delete from test-output directory
            deleteFileIfExists("test-output/" + fileName);
            
            // Delete from target directory
            deleteFileIfExists("target/" + fileName);
            
        } catch (Exception e) {
            logger.error("Error deleting file everywhere {}: {}", fileName, e.getMessage());
        }
    }
    
    public static class EmailConfig {
        private String smtpHost;
        private int smtpPort;
        private String username;
        private String password;
        private String fromEmail;
        private String fromName;
        private String subject;
        private String[] toEmails;
        private String[] ccEmails;
        private String[] bccEmails;
        
        public EmailConfig() {}
        
        public String getSmtpHost() { return smtpHost; }
        public void setSmtpHost(String smtpHost) { this.smtpHost = smtpHost; }
        
        public int getSmtpPort() { return smtpPort; }
        public void setSmtpPort(int smtpPort) { this.smtpPort = smtpPort; }
        
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        
        public String getFromEmail() { return fromEmail; }
        public void setFromEmail(String fromEmail) { this.fromEmail = fromEmail; }
        
        public String getFromName() { return fromName; }
        public void setFromName(String fromName) { this.fromName = fromName; }
        
        public String getSubject() { return subject; }
        public void setSubject(String subject) { this.subject = subject; }
        
        public String[] getToEmails() { return toEmails; }
        public void setToEmails(String[] toEmails) { this.toEmails = toEmails; }
        
        public String[] getCcEmails() { return ccEmails; }
        public void setCcEmails(String[] ccEmails) { this.ccEmails = ccEmails; }
        
        public String[] getBccEmails() { return bccEmails; }
        public void setBccEmails(String[] bccEmails) { this.bccEmails = bccEmails; }
    }
} 
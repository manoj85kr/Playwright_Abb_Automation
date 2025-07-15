package com.automation.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Email Configuration Loader for Unified Console AI Admin
 * Loads email settings from properties file
 */
public class EmailConfigLoader {
    private static final Logger logger = LoggerFactory.getLogger(EmailConfigLoader.class);
    private static final String[] CONFIG_PATHS = {
        "src/test/resources/email-config.properties",
        "/app/src/test/resources/email-config.properties",
        "email-config.properties",
        "/app/email-config.properties"
    };
    
    public static EmailReportSender.EmailConfig loadConfig() {
        EmailReportSender.EmailConfig config = new EmailReportSender.EmailConfig();
        Properties props = new Properties();
        
        // Try to load from multiple possible locations
        InputStream input = null;
        String loadedPath = null;
        
        for (String configPath : CONFIG_PATHS) {
            try {
                logger.info("Attempting to load email config from: {}", configPath);
                input = new FileInputStream(configPath);
                props.load(input);
                loadedPath = configPath;
                logger.info("Successfully loaded email config from: {}", configPath);
                break;
            } catch (IOException e) {
                logger.debug("Could not load email config from {}: {}", configPath, e.getMessage());
            } finally {
                if (input != null) {
                    try {
                        input.close();
                    } catch (IOException e) {
                        logger.warn("Failed to close input stream: {}", e.getMessage());
                    }
                }
            }
        }
        
        if (loadedPath == null) {
            logger.warn("Could not load email config from any location. Using default values.");
            // Set default values
            config.setSmtpHost("smtp.gmail.com");
            config.setSmtpPort(587);
            config.setFromName("Automation Team");
            config.setSubject("[Unified Console AI Admin] Test Execution Report");
            return config;
        }
        
        try {
            config.setSmtpHost(props.getProperty("email.smtp.host", "smtp.gmail.com"));
            config.setSmtpPort(Integer.parseInt(props.getProperty("email.smtp.port", "587")));
            config.setUsername(props.getProperty("email.username", ""));
            config.setPassword(props.getProperty("email.password", ""));
            config.setFromEmail(props.getProperty("email.from.email", ""));
            config.setFromName(props.getProperty("email.from.name", "Automation Team"));
            config.setSubject(props.getProperty("email.subject", "[Unified Console AI Admin] Test Execution Report"));
            
            // Parse recipient emails
            String toEmails = props.getProperty("email.to", "");
            if (!toEmails.isEmpty()) {
                config.setToEmails(toEmails.split(","));
            }
            
            String ccEmails = props.getProperty("email.cc", "");
            if (!ccEmails.isEmpty()) {
                config.setCcEmails(ccEmails.split(","));
            }
            
            String bccEmails = props.getProperty("email.bcc", "");
            if (!bccEmails.isEmpty()) {
                config.setBccEmails(bccEmails.split(","));
            }
            
            logger.info("Email configuration loaded successfully from: {}", loadedPath);
            logger.info("SMTP Host: {}, Port: {}, Username: {}", 
                config.getSmtpHost(), config.getSmtpPort(), config.getUsername());
            
        } catch (Exception e) {
            logger.error("Failed to parse email configuration: {}", e.getMessage());
            // Set default values
            config.setSmtpHost("smtp.gmail.com");
            config.setSmtpPort(587);
            config.setFromName("Automation Team");
            config.setSubject("[Unified Console AI Admin] Test Execution Report");
        }
        
        return config;
    }
} 
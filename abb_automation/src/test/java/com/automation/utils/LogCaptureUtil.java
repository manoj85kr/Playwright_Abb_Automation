package com.automation.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class LogCaptureUtil {
    private static final Logger logger = LoggerFactory.getLogger(LogCaptureUtil.class);

    /**
     * Capture recent logs from log files
     */
    public static String captureRecentLogs(String testName, int maxLines) {
        StringBuilder logContent = new StringBuilder();
        
        try {
            // Try to capture logs from the logback log file
            String logFilePath = "logs/application.log";
            if (Files.exists(Paths.get(logFilePath))) {
                List<String> recentLogs = Files.lines(Paths.get(logFilePath))
                    .filter(line -> line.contains(testName) || line.contains("TestNG") || line.contains("Cucumber"))
                    .limit(maxLines)
                    .collect(Collectors.toList());
                
                if (!recentLogs.isEmpty()) {
                    logContent.append("=== Application Logs ===\n");
                    for (String log : recentLogs) {
                        logContent.append(log).append("\n");
                    }
                }
            }
            
            // Also capture console logs if available
            String consoleLogPath = "test-output/console.log";
            if (Files.exists(Paths.get(consoleLogPath))) {
                List<String> consoleLogs = Files.lines(Paths.get(consoleLogPath))
                    .filter(line -> line.contains(testName))
                    .limit(maxLines / 2)
                    .collect(Collectors.toList());
                
                if (!consoleLogs.isEmpty()) {
                    logContent.append("\n=== Console Logs ===\n");
                    for (String log : consoleLogs) {
                        logContent.append(log).append("\n");
                    }
                }
            }
            
        } catch (IOException e) {
            logger.warn("Could not capture logs: {}", e.getMessage());
            logContent.append("Error capturing logs: ").append(e.getMessage());
        }
        
        return logContent.toString();
    }

    /**
     * Format log entry with timestamp
     */
    public static String formatLogEntry(String level, String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
        return String.format("[%s] %s - %s", timestamp, level.toUpperCase(), message);
    }

    /**
     * Capture browser console logs (if available)
     */
    public static String captureBrowserLogs() {
        // This would need to be implemented based on your browser automation setup
        // For now, returning a placeholder
        return "Browser console logs capture not implemented yet";
    }

    /**
     * Capture network logs (if available)
     */
    public static String captureNetworkLogs() {
        // This would need to be implemented based on your browser automation setup
        // For now, returning a placeholder
        return "Network logs capture not implemented yet";
    }
} 
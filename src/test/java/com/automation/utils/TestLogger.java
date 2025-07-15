package com.automation.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestLogger {
    private static final Logger logger = LoggerFactory.getLogger(TestLogger.class);

    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    public static void warning(String message) {
        logger.warn(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void stepInfo(String stepName, String details) {
        logger.info("Step: {} - {}", stepName, details);
    }

    public static void testStart(String testName) {
        logger.info("=== Test Started: {} ===", testName);
    }

    public static void testEnd(String testName, String result) {
        logger.info("=== Test Ended: {} - Result: {} ===", testName, result);
    }
} 
package com.automation.utils;

public class ReportScreenshotRunner {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java ReportScreenshotRunner <reportPath> <outputImagePath>");
            return;
        }
        String reportPath = args[0];
        String outputImagePath = args[1];
        String result = ReportScreenshotUtil.takeSummaryScreenshot(reportPath, outputImagePath);
        System.out.println("Screenshot saved to: " + result);
    }
} 
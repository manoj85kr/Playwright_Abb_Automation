package com.automation.locators;

/**
 * Locators for AI Enhancement functionality
 */
public class AI_Enhancement_Locators {

	// Enhance with AI Button
	public static final String enhanceWithAIButton = "//p[text()='Enhance with AI']";

	// Success Message
	public static final String successMessage = "//p[@data-testid='autobot-notification-toast-success-description' and text()='Generated description enhanced by AI']";

	// Prompt Header
	public static final String promptHeader = "//h2[@id='modal-title' and contains(., 'Enhance with AI')]";

	// Insert Button
	public static final String insertButton = "//button[span[text()='Insert']]";

	// Alternative locators for better compatibility
	public static final String enhanceWithAIPromptDescriptionBox = "//div[@data-label='AI Description 1']//p";

	public static final String enhanceWithAIDescriptionBox = "//textarea[@data-testid='intent-description-input']";

}
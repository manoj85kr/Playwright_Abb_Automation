package com.automation.pages;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.ElementHandle;

public class CreateIntentPagePlaywright extends BasePage {

	private static final Logger logger = LogManager.getLogger(CreateIntentPagePlaywright.class);

	public CreateIntentPagePlaywright(Page page) {
		super(page);
	}

	/**
	 * Navigate to Intent tab
	 */
	public boolean navigateToIntentTab() {
		try {
			if (isDisplayed(tabSelection("Intents")) && clickIfVisible(tabSelection("Intents"))) {
				logger.info("Successfully navigated to Intent tab");
				return true;
			}
			logger.error("Failed to navigate to Intent tab");
			return false;
		} catch (Exception e) {
			logger.error("Error navigating to Intent tab: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Click on Create Intent button
	 */
	public boolean clickCreateIntentButton() {
		try {
			// Debug: log all matching buttons and take a screenshot before clicking
			List<ElementHandle> buttons = page.querySelectorAll(Create_Intent_Locators.intentCreateButton);
			System.out.println("Found " + buttons.size() + " Create Intent buttons");
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("before_create_intent.png")));

			if (clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				logger.info("Successfully clicked Create Intent button");
				return true;
			}
			logger.error("Failed to click Create Intent button");
			return false;
		} catch (Exception e) {
			logger.error("Error clicking Create Intent button: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Fill intent form with name and description
	 */
	public boolean fillIntentForm(String intentName, String intentDescription) {
		try {
			if (enterText(Create_Intent_Locators.intentNameField, intentName) &&
				enterText(Create_Intent_Locators.intentDescriptionField, intentDescription)) {
				logger.info("Successfully filled intent form with name: " + intentName);
				return true;
			}
			logger.error("Failed to fill intent form");
			return false;
		} catch (Exception e) {
			logger.error("Error filling intent form: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Generate utterances for the intent
	 */
	public boolean generateUtterances() {
		try {
			if (clickIfVisible(Create_Intent_Locators.intentGenerateUtteranceButton)) {
				logger.info("Successfully clicked Generate Utterances button");
				// Wait for utterances to be generated
				page.waitForTimeout(3000);
				return true;
			}
			logger.error("Failed to generate utterances");
			return false;
		} catch (Exception e) {
			logger.error("Error generating utterances: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Add manual utterances
	 */
	public boolean addManualUtterances(String utterances) {
		try {
			String[] utteranceArray = utterances.split(";");
			for (String utterance : utteranceArray) {
				if (enterText(Create_Intent_Locators.intentAddUtterance, utterance.trim()) &&
					clickIfVisible(Create_Intent_Locators.intentAddButton)) {
					logger.info("Added utterance: " + utterance.trim());
				} else {
					logger.error("Failed to add utterance: " + utterance.trim());
					return false;
				}
			}
			return true;
		} catch (Exception e) {
			logger.error("Error adding manual utterances: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Save and train the intent
	 */
	public boolean saveAndTrainIntent() {
		try {
			// Use the Save & Train button from Generic_Workspace_Locators
			if (clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
				logger.info("Successfully clicked Save & Train button");
				// Wait for save to complete
				page.waitForTimeout(2000);
				return true;
			}
			logger.error("Failed to save intent");
			return false;
		} catch (Exception e) {
			logger.error("Error saving intent: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Check if intent was created successfully
	 */
	public boolean verifyIntentCreated() {
		try {
			// Check for success message in toast notification
			if (isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)) {
				String successMessage = getText(Generic_Workspace_Locators.intentSuccessMessagePromptText);
				if (successMessage.contains("Intent created successfully")) {
					logger.info("Intent created successfully");
					return true;
				}
			}
			logger.error("Intent creation verification failed");
			return false;
		} catch (Exception e) {
			logger.error("Error verifying intent creation: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Skip to next step after intent creation
	 */
	public boolean skipToNextStep() {
		try {
			if (clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)) {
				logger.info("Successfully skipped to next step");
				return true;
			}
			logger.error("Failed to skip to next step");
			return false;
		} catch (Exception e) {
			logger.error("Error skipping to next step: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Complete intent creation workflow
	 */
	public boolean createIntentWithManualUtterances(String intentName, String intentDescription, String utterances) {
		try {
			// Navigate to Intent tab
			if (!navigateToIntentTab()) {
				return false;
			}

			// Click Create Intent button
			if (!clickCreateIntentButton()) {
				return false;
			}

			// Fill intent form
			if (!fillIntentForm(intentName, intentDescription)) {
				return false;
			}

			// Generate utterances
			if (!generateUtterances()) {
				return false;
			}

			// Add manual utterances
			if (!addManualUtterances(utterances)) {
				return false;
			}

			// Save and train
			if (!saveAndTrainIntent()) {
				return false;
			}

			// Verify creation
			if (!verifyIntentCreated()) {
				return false;
			}

			// Skip to next step
			if (!skipToNextStep()) {
				return false;
			}

			logger.info("Successfully completed intent creation workflow");
			return true;

		} catch (Exception e) {
			logger.error("Error in createIntentWithManualUtterances: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Edit existing intent
	 */
	public boolean editIntent(String intentName, String newDescription) {
		try {
			// Navigate to Intent tab
			if (!navigateToIntentTab()) {
				return false;
			}

			// Click on the intent to edit
			String intentXPath = getDynamicXPath(Create_Intent_Locators.IntentName, intentName);
			if (!clickIfVisible(intentXPath)) {
				logger.error("Failed to find intent: " + intentName);
				return false;
			}

			// Update description
			if (!enterText(Create_Intent_Locators.intentDescriptionField, newDescription)) {
				logger.error("Failed to update intent description");
				return false;
			}

			// Save changes
			if (!saveAndTrainIntent()) {
				return false;
			}

			logger.info("Successfully edited intent: " + intentName);
			return true;

		} catch (Exception e) {
			logger.error("Error editing intent: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Validate intent page elements
	 */
	public boolean validateIntentPage() {
		try {
			if (isDisplayed(Create_Intent_Locators.IntentHomePageWelcomeMessage) &&
				isDisplayed(Create_Intent_Locators.intentLabelName) &&
				isDisplayed(Create_Intent_Locators.intentLabelDescription) &&
				isDisplayed(Create_Intent_Locators.intentSeeSampleLink)) {
				
				String welcomeMessage = getText(Create_Intent_Locators.IntentHomePageWelcomeMessage);
				if (welcomeMessage.contains("Enter the details and generate AI-powered utterances instantly")) {
					logger.info("Intent page validation successful");
					return true;
				}
			}
			logger.error("Intent page validation failed");
			return false;
		} catch (Exception e) {
			logger.error("Error validating intent page: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Check intent name field validation
	 */
	public boolean validateIntentNameField(String testValue, String expectedError) {
		try {
			// Clear and enter test value
			clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
			enterText(Create_Intent_Locators.intentNameField, testValue);

			// Check for error message
			if (isDisplayed(Create_Intent_Locators.intentEmptyErrorMessage)) {
				String errorMessage = getText(Create_Intent_Locators.intentEmptyErrorMessage);
				if (errorMessage.contains(expectedError)) {
					logger.info("Intent name validation successful for: " + testValue);
					return true;
				}
			}
			logger.error("Intent name validation failed for: " + testValue);
			return false;
		} catch (Exception e) {
			logger.error("Error validating intent name field: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Check if no intents message is displayed
	 */
	public boolean verifyNoIntentsMessage() {
		try {
			if (isDisplayed(Create_Intent_Locators.noIntentCreatedMessage)) {
				String message = getText(Create_Intent_Locators.noIntentCreatedMessage);
				if (message.contains("You have not created any Intents")) {
					logger.info("No intents message displayed correctly");
					return true;
				}
			}
			logger.error("No intents message verification failed");
			return false;
		} catch (Exception e) {
			logger.error("Error verifying no intents message: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Get count of generated utterances
	 */
	public int getGeneratedUtterancesCount() {
		try {
			Locator utteranceElements = page.locator(Create_Intent_Locators.ListElementintentGeneratedUtterance);
			int count = utteranceElements.count();
			logger.info("Generated utterances count: " + count);
			return count;
		} catch (Exception e) {
			logger.error("Error getting generated utterances count: " + e.getMessage());
			return 0;
		}
	}

	/**
	 * Wait for workspace status to be Ready
	 */
	public boolean waitForWorkspaceReady() {
		try {
			String status = "";
			int maxAttempts = 30; // 30 seconds timeout
			int attempts = 0;

			while (attempts < maxAttempts) {
				if (isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
					status = getText(Generic_Workspace_Locators.workspace_Status);
					if (status.equals("Ready")) {
						logger.info("Workspace status is Ready");
						return true;
					} else if (status.equals("Failed")) {
						logger.error("Workspace status is Failed");
						return false;
					}
				}
				page.waitForTimeout(1000);
				attempts++;
			}
			logger.error("Timeout waiting for workspace to be Ready");
			return false;
		} catch (Exception e) {
			logger.error("Error waiting for workspace ready: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Complete workspace creation and intent setup workflow
	 */
	public boolean completeWorkspaceAndIntentWorkflow(String intentName, String intentDescription, String utterances) {
		try {
			// Navigate to AI Admin menu
			selectAIAdminMenu(page);
			
			// Search for workspace
			searchWorkspace(GlobalValues.getGeneric_Workspace_Name());
			
			// Create intent with utterances
			if (!createIntentWithManualUtterances(intentName, intentDescription, utterances)) {
				return false;
			}
			
			// Wait for workspace to be ready
			if (!waitForWorkspaceReady()) {
				return false;
			}
			
			logger.info("Successfully completed workspace and intent workflow");
			return true;
			
		} catch (Exception e) {
			logger.error("Error in completeWorkspaceAndIntentWorkflow: " + e.getMessage());
			return false;
		}
	}
} 
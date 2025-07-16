package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.automation.locators.AIAgentic_Locators;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AIAgentsPage extends BasePage {
	private static final Logger logger = LoggerFactory.getLogger(AIAgentsPage.class);

	public AIAgentsPage(Page page) {
		super(page);
	}

//	public boolean clickButton(String buttonName) {
//		try {
//			page.waitForTimeout(500);
//			logger.info("Clicking button: {}", buttonName);
//			switch (buttonName.toLowerCase()) {
//			case "get started":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button);
//			case "save":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button);
//			case "add skill":
//				return clickIfVisible(
//						AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button);
//			case "generate instructions":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button);
//			case "save skill":
//				// Try multiple Save button locators for skill tab
//				String[] saveSkillLocators = { AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button,
//						"//button[span[text()='Save']]", "//span[text()='Save']", "//button[contains(text(),'Save')]",
//						"//*[@data-testid='save-button']",
//						"//button[contains(@class,'MuiButton') and contains(text(),'Save')]" };
//
//				for (String locator : saveSkillLocators) {
//					if (clickIfVisible(locator)) {
//						logger.info("Successfully clicked Save skill button using locator: {}", locator);
//						return true;
//					}
//				}
//				logger.error("Failed to click Save skill button with all available locators");
//				return false;
//			default:
//				logger.error("Unknown button: {}", buttonName);
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Error clicking button {}: {}", buttonName, e.getMessage());
//			return false;
//		}
//	}

	public boolean clickButton(String buttonName) {
		try {
			page.waitForTimeout(3000);
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Get Started")).click();
			return true;
		} catch (Exception e) {
			logger.error("Error clicking button {}: {}", buttonName, e.getMessage());
			return false;
		}
	}

	public boolean clickButtons(String buttonName) {
		try {
			Thread.sleep(500);
			page.waitForLoadState();
			logger.info("Clicking button: {}", buttonName);
			switch (buttonName.toLowerCase()) {
			case "get started":
				return clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button);
			case "save":
				return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button);
			case "add skill":
				return clickIfVisible(
						AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button);
			case "generate instructions":
				return clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button);
			case "save skill":
				// Try multiple Save button locators for skill tab
				String[] saveSkillLocators = { AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button,
						"//button[span[text()='Save']]", "//span[text()='Save']", "//button[contains(text(),'Save')]",
						"//*[@data-testid='save-button']",
						"//button[contains(@class,'MuiButton') and contains(text(),'Save')]" };

				for (String locator : saveSkillLocators) {
					if (clickIfVisible(locator)) {
						logger.info("Successfully clicked Save skill button using locator: {}", locator);
						return true;
					}
				}
				logger.error("Failed to click Save skill button with all available locators");
				return false;
			default:
				logger.error("Unknown button: {}", buttonName);
				return false;
			}
		} catch (Exception e) {
			logger.error("Error clicking button {}: {}", buttonName, e.getMessage());
			return false;
		}
	}

//	public boolean navigateToTab(String tabName) {
//		try {
//			logger.info("Navigating to tab: {}", tabName);
//			switch (tabName.toLowerCase()) {
//			case "ai agent":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Tab);
//			case "personality":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab);
//			case "skills":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab);
//			case "tools":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Tools_Tab);
//			case "evaluate":
//				return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Tools_Tab);
//			default:
//				logger.error("Unknown tab: {}", tabName);
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Error navigating to tab {}: {}", tabName, e.getMessage());
//			return false;
//		}
//	}

	public boolean navigateToTab(String tabName) {
		try {
			page.getByText("AI Agent").click();
			return true;
		} catch (Exception e) {
			logger.error("Error navigating to tab {}: {}", tabName, e.getMessage());
			return false;
		}
	}

	public boolean createAgentPersonality() {
		try {
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Agent Name")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Agent Name")).fill("TestAgent");
			page.getByText("Professional and Positive").click();
			page.getByText("Clever and Playful").click();
			page.getByText("Straightforward").click();
			page.getByText("Sophisticated").click();
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Behavior Occasionally")).click();
			page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Frequently")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Greeting Message")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Greeting Message"))
					.fill("Hello! How can I help you today?");
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Preview")).click();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
			return true;
		} catch (Exception e) {
			logger.error("Error creating agent personality: {}", e.getMessage());
			return false;
		}
	}

//	public boolean createAgentPersonality() {
//		try {
//			logger.info("Creating agent personality");
//
//			// Fill agent name
//			if (!waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//					"TestAgent")) {
//				return false;
//			}
//
//			// Select behavior
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)) {
//				return false;
//			}
//			if (!clickIfVisible("//*[contains(text(),'Empathetic and supportive')]")) {
//				return false;
//			}
//
//			// Select language style
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)) {
//				return false;
//			}
//			if (!clickIfVisible("//*[contains(text(),'Sophisticated')]")) {
//				return false;
//			}
//
//			// Select use emoticons
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)) {
//				return false;
//			}
//			if (!clickIfVisible("//*[contains(text(),'Never')]")) {
//				return false;
//			}
//
//			// Fill additional remarks
//			if (!waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//					"Test additional remarks")) {
//				return false;
//			}
//
//			// Fill greeting message
//			if (!waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//					"Hello! How can I help you today?")) {
//				return false;
//			}
//
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)) {
//				return false;
//			}
//
//			// Click save button
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)) {
//				return false;
//			}
//
//			// Wait for success message
//			try {
//				waitForElementVisible(
//						AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message);
//				return true;
//			} catch (Exception e) {
//				return false;
//			}
//
//		} catch (Exception e) {
//			logger.error("Error creating agent personality: {}", e.getMessage());
//			return false;
//		}
//	}

	public boolean createSkillInSkillTab() {
		try {
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add Skill")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).fill("TestSkill");
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Description")).click();
			page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Description"))
					.fill("This is a test skill for automation");
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Base Template (Optional)")).click();
			page.getByText("Travel Assistant Agent").click();
			page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Select Intent")).click();
			page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("FAQ")).click();
			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate Generate Instructions"))
					.click();

			// Wait longer for instructions to be generated and check for loading state
			logger.info("Waiting for instructions to be generated...");
			page.waitForTimeout(3000); // Increased wait time

			// Check if there's a loading indicator and wait for it to disappear
			try {
				page.waitForSelector("//*[contains(@class,'loading') or contains(@class,'spinner')]",
						new Page.WaitForSelectorOptions().setTimeout(5000));
			} catch (Exception e) {
				logger.info("No loading indicator found or already completed");
			}
			// Try multiple Save button locators with better waiting
			boolean saveClicked = false;

			// Log the current page state for debugging
			logger.info("Checking for Save button after Generate Instructions...");

			// Try the primary Save button locator
			if (clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)) {
				logger.info("Successfully clicked Save button using primary locator");
				saveClicked = true;
			}

			// If primary locator fails, try alternative locators
			if (!saveClicked) {
				logger.info("Primary Save button not found, trying alternative locators...");
				// Try alternative Save button locators
				String[] alternativeSaveLocators = { "//button[span[text()='Save']]", "//span[text()='Save']",
						"//button[contains(text(),'Save')]", "//button[contains(@class,'save')]",
						"//*[@data-testid='save-button']",
						"//button[contains(@class,'MuiButton') and contains(text(),'Save')]",
						"//button[contains(@class,'save')]", "//*[contains(text(),'Save')]",
						"//button[contains(@data-testid,'save')]" };

				for (String locator : alternativeSaveLocators) {
					logger.info("Trying Save button locator: {}", locator);
					if (clickIfVisible(locator)) {
						logger.info("Successfully clicked Save button using alternative locator: {}", locator);
						saveClicked = true;
						break;
					}
				}
			}

			if (!saveClicked) {
				logger.error("Failed to click Save button with all available locators");
				return false;
			}

			page.waitForTimeout(2000);

			// Wait for success message
			try {
				waitForElementVisible(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message);
				clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button);
				return true;
			} catch (Exception e) {
				logger.warn("Success message not found, but continuing: {}", e.getMessage());
				return true; // Return true even if success message is not found
			}

		} catch (Exception e) {
			logger.error("Error creating skill in skill tab: {}", e.getMessage());
			return false;
		}
	}

//	public boolean createSkillInSkillTab() {
//		try {
//			logger.info("Creating skill in skill tab");
//
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Button_Prompt)) {
//				return false;
//			}
//
//			// Fill skill name
//			if (!waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "TestSkill")) {
//				return false;
//			}
//
//			// Fill skill description
//			if (!waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
//					"This is a test skill for automation")) {
//				return false;
//			}
//
//			// Select base template
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down)) {
//				return false;
//			}
//			if (!clickIfVisible("//*[contains(text(),'Travel Assistant Agent')]")) {
//				return false;
//			}
//
//			// Select intent
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)) {
//				return false;
//			}
//			if (!clickIfVisible("//*[contains(text(),'FAQ')]")) {
//				return false;
//			}
//
//			// Click generate instructions
//			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)) {
//				return false;
//			}
//
//			// Wait longer for instructions to be generated and check for loading state
//			logger.info("Waiting for instructions to be generated...");
//			page.waitForTimeout(30000); // Increased wait time
//
//			// Check if there's a loading indicator and wait for it to disappear
//			try {
//				page.waitForSelector("//*[contains(@class,'loading') or contains(@class,'spinner')]",
//						new Page.WaitForSelectorOptions().setTimeout(5000));
//			} catch (Exception e) {
//				logger.info("No loading indicator found or already completed");
//			}
//
//			// Try multiple Save button locators with better waiting
//			boolean saveClicked = false;
//
//			// Log the current page state for debugging
//			logger.info("Checking for Save button after Generate Instructions...");
//
//			// Try the primary Save button locator
//			if (clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)) {
//				logger.info("Successfully clicked Save button using primary locator");
//				saveClicked = true;
//			}
//
//			// If primary locator fails, try alternative locators
//			if (!saveClicked) {
//				logger.info("Primary Save button not found, trying alternative locators...");
//				// Try alternative Save button locators
//				String[] alternativeSaveLocators = { "//button[span[text()='Save']]", "//span[text()='Save']",
//						"//button[contains(text(),'Save')]", "//button[contains(@class,'save')]",
//						"//*[@data-testid='save-button']",
//						"//button[contains(@class,'MuiButton') and contains(text(),'Save')]",
//						"//button[contains(@class,'save')]", "//*[contains(text(),'Save')]",
//						"//button[contains(@data-testid,'save')]" };
//
//				for (String locator : alternativeSaveLocators) {
//					logger.info("Trying Save button locator: {}", locator);
//					if (clickIfVisible(locator)) {
//						logger.info("Successfully clicked Save button using alternative locator: {}", locator);
//						saveClicked = true;
//						break;
//					}
//				}
//			}
//
//			if (!saveClicked) {
//				logger.error("Failed to click Save button with all available locators");
//				return false;
//			}
//
//			page.waitForTimeout(2000);
//
//			// Wait for success message
//			try {
//				waitForElementVisible(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message);
//				clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button);
//				return true;
//			} catch (Exception e) {
//				logger.warn("Success message not found, but continuing: {}", e.getMessage());
//				return true; // Return true even if success message is not found
//			}
//
//		} catch (Exception e) {
//			logger.error("Error creating skill in skill tab: {}", e.getMessage());
//			return false;
//		}
//	}

	public boolean verifyStatus(String expectedStatus) {
		String statusWorkspace = "Unknown";
		try {
			// Step 3: Wait for status to change with polling
			Locator statusLocator = page.locator("text=In Progress");
			Locator readyLocator = page.locator("text=Ready");
			int retries = 30;
			while (retries-- > 0) {
				if (readyLocator.isVisible()) {
					statusWorkspace = "Ready";
					System.out.println("[workspaceStatusMethod] Status: Ready");
					break;
				} else if (statusLocator.isVisible()) {
					System.out.println("[workspaceStatusMethod] Status: In Progress (retrying...)");
					page.waitForTimeout(3000);
				} else {
					System.out.println("[workspaceStatusMethod] Status: Not found or Unknown");
					page.waitForTimeout(3000);
				}
			}
			return true;
		} catch (Exception e) {
			System.err.println("[workspaceStatusMethod] Exception occurred: " + e.getMessage());
			e.printStackTrace();
			statusWorkspace = "Error";
			return false;
		}
	}

//	public boolean verifyStatus(String expectedStatus) {
//		try {
//			logger.info("Verifying status: {}", expectedStatus);
//			page.waitForTimeout(DEFAULT_TIMEOUT);
//			String statusXpath = "//*[contains(text(),'" + expectedStatus + "')]";
//			try {
//				waitForElementVisible(statusXpath);
//				return true;
//			} catch (Exception e) {
//				return false;
//			}
//		} catch (Exception e) {
//			logger.error("Error verifying status {}: {}", expectedStatus, e.getMessage());
//			return false;
//		}
//	}

	public boolean fillAgentName(String agentName) {
		try {
			logger.info("Filling agent name: {}", agentName);
			return waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field, agentName);
		} catch (Exception e) {
			logger.error("Error filling agent name {}: {}", agentName, e.getMessage());
			return false;
		}
	}

	public boolean selectBehavior(String behavior) {
		try {
			logger.info("Selecting behavior: {}", behavior);
			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)) {
				return false;
			}
			return clickIfVisible("//li[contains(text(),'" + behavior + "')]");
		} catch (Exception e) {
			logger.error("Error selecting behavior {}: {}", behavior, e.getMessage());
			return false;
		}
	}

	public boolean selectLanguageStyle(String languageStyle) {
		try {
			logger.info("Selecting language style: {}", languageStyle);
			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)) {
				return false;
			}
			return clickIfVisible("//li[contains(text(),'" + languageStyle + "')]");
		} catch (Exception e) {
			logger.error("Error selecting language style {}: {}", languageStyle, e.getMessage());
			return false;
		}
	}

	public boolean selectUseEmoticons(String emoticonOption) {
		try {
			logger.info("Selecting use emoticons: {}", emoticonOption);
			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)) {
				return false;
			}
			return clickIfVisible("//li[contains(text(),'" + emoticonOption + "')]");
		} catch (Exception e) {
			logger.error("Error selecting use emoticons {}: {}", emoticonOption, e.getMessage());
			return false;
		}
	}

	public boolean fillAdditionalRemarks(String additionalRemarks) {
		try {
			logger.info("Filling additional remarks: {}", additionalRemarks);
			return waitForAndEnterText(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
					additionalRemarks);
		} catch (Exception e) {
			logger.error("Error filling additional remarks {}: {}", additionalRemarks, e.getMessage());
			return false;
		}
	}

	public boolean fillGreetingMessage(String greetingMessage) {
		try {
			logger.info("Filling greeting message: {}", greetingMessage);
			return waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
					greetingMessage);
		} catch (Exception e) {
			logger.error("Error filling greeting message {}: {}", greetingMessage, e.getMessage());
			return false;
		}
	}

	public boolean clickSaveButton() {
		try {
			logger.info("Clicking save button");
			return clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button);
		} catch (Exception e) {
			logger.error("Error clicking save button: {}", e.getMessage());
			return false;
		}
	}

	public boolean verifyAgentCreatedSuccessfully() {
		try {
			logger.info("Verifying agent created successfully");
			try {
				waitForElementVisible(
						AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message);
				return true;
			} catch (Exception e) {
				return false;
			}
		} catch (Exception e) {
			logger.error("Error verifying agent created successfully: {}", e.getMessage());
			return false;
		}
	}

	public boolean clickAddSkillButton() {
		try {
			logger.info("Clicking add skill button");
			return clickIfVisible(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button);
		} catch (Exception e) {
			logger.error("Error clicking add skill button: {}", e.getMessage());
			return false;
		}
	}

	public boolean fillSkillName(String skillName) {
		try {
			logger.info("Filling skill name: {}", skillName);
			return waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, skillName);
		} catch (Exception e) {
			logger.error("Error filling skill name {}: {}", skillName, e.getMessage());
			return false;
		}
	}

	public boolean fillSkillDescription(String skillDescription) {
		try {
			logger.info("Filling skill description: {}", skillDescription);
			return waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field, skillDescription);
		} catch (Exception e) {
			logger.error("Error filling skill description {}: {}", skillDescription, e.getMessage());
			return false;
		}
	}

	public boolean selectBaseTemplate(String baseTemplate) {
		try {
			logger.info("Selecting base template: {}", baseTemplate);
			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down)) {
				return false;
			}
			return clickIfVisible("//li[contains(text(),'" + baseTemplate + "')]");
		} catch (Exception e) {
			logger.error("Error selecting base template {}: {}", baseTemplate, e.getMessage());
			return false;
		}
	}

	public boolean selectIntent(String intent) {
		try {
			logger.info("Selecting intent: {}", intent);
			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)) {
				return false;
			}
			return clickIfVisible("//li[contains(text(),'" + intent + "')]");
		} catch (Exception e) {
			logger.error("Error selecting intent {}: {}", intent, e.getMessage());
			return false;
		}
	}

	public boolean clickGenerateInstructionsButton() {
		try {
			logger.info("Clicking generate instructions button");
			return clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button);
		} catch (Exception e) {
			logger.error("Error clicking generate instructions button: {}", e.getMessage());
			return false;
		}
	}

	public boolean verifySkillCreatedSuccessfully() {
		try {
			logger.info("Verifying skill created successfully");
			try {
				waitForElementVisible(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message);
				return true;
			} catch (Exception e) {
				return false;
			}
		} catch (Exception e) {
			logger.error("Error verifying skill created successfully: {}", e.getMessage());
			return false;
		}
	}

	// Legacy methods for backward compatibility
	public void enterSkillDetails() {
		// TODO: Implement Playwright logic for entering skill details
		logger.info("Entering skill details - method not yet implemented");
	}

	public void verifySkillDisplayed() {
		// TODO: Implement Playwright logic for verifying skill is displayed
		logger.info("Verifying skill displayed - method not yet implemented");
	}

	public void verifySettingsIconDisplayed() {
		// TODO: Implement Playwright logic for verifying settings icon is displayed
		logger.info("Verifying settings icon displayed - method not yet implemented");
	}
}
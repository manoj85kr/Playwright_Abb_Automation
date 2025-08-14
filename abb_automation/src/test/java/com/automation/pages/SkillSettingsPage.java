package com.automation.pages;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.config.Configuration;
import com.automation.locators.AIAgentic_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.SkillsSettingsLocators;
import com.automation.utils.CommonUiFunctions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class SkillSettingsPage extends BasePage {

	String globalWorkspaceName = "";
	static Map<String, String> settings = new HashMap<>();
	static Map<String, String> skill_settings = new HashMap<>();

	private static final Logger logger = LogManager.getLogger(SkillSettingsPage.class);
	private final TestContext testContext;

	public SkillSettingsPage(Page page, TestContext testContext) {
		super(page);
		this.testContext = testContext;
	}

	public boolean clicksOnSettingsIconSkillListPage() {
		try {
			page.waitForTimeout(2000);
			page.getByTestId("workspace-tabs").getByRole(AriaRole.IMG).nth(3).click();
			return true;
		} catch (Exception e) {
			logger.error("Exception in clicksOnTheCreateWorkspaceButton: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean userShouldSeeSettingsSideHugAppears() {
		try {
			page.getByText("Skill Settings").isVisible();
			page.getByText("Inherit Agent Setting").isVisible();
			return true;
		} catch (Exception e) {
			logger.error("Exception in Side Hug Appears: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean verifyToggleButtonDisplayed() {
		try {
			boolean isVisible = page.getByRole(AriaRole.CHECKBOX).isVisible();
			return isVisible;
		} catch (Exception e) {
			logger.error("Toogle button is not displayed: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean AgentLevelSettingShouldBeDisplayedInSkillLevelSettingsByDefault() {
		try {
			boolean isVisible = page.getByRole(AriaRole.CHECKBOX).isVisible();
			return isVisible;
		} catch (Exception e) {
			logger.error("Toogle button is not displayed: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean settingsSubTab(String Name) {
		try {
			page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName(Name)).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickTabByName(String tabName) {
		try {
			page.getByText(tabName, new Page.GetByTextOptions().setExact(true)).click();
			return true;
		} catch (Exception e) {
			System.err.println("Exception while clicking tab: " + tabName);
			e.printStackTrace();
			return false;
		}
	}

	public boolean slideSlider(String sliderName, String tokenSlider, String tokenValueDisplay, int from, int to) {
		try {
			setValueInSlider(String.format(tokenSlider, sliderName), tokenValueDisplay, from);
			setValueInSlider(String.format(tokenSlider, sliderName), tokenValueDisplay, to);
			moveMouseAway();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	// Move mouse away to dismiss any open tooltip
	public void moveMouseAway() {
		page.mouse().move(0, 0);
		page.waitForTimeout(200); // Wait for tooltip to disappear
	}

	public boolean slideSlider(String sliderName, String tokenSlider, String tokenValueDisplay, double from,
			double to) {
		try {
			setValueInSlider(String.format(tokenSlider, sliderName), tokenValueDisplay, from);
			setValueInSlider(String.format(tokenSlider, sliderName), tokenValueDisplay, to);
			moveMouseAway();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean setValueInSlider(String sliderLocator, String valueDisplayLocator, double value) {
		try {
			Locator slider = page.locator(sliderLocator);
			// Focus the slider
			slider.focus();
			// Get current value as double
			double currentValue = Double.parseDouble(slider.getAttribute("value"));
			double stepSize = Double.parseDouble(slider.getAttribute("step"));
			int steps = (int) Math.round((value - currentValue) / stepSize);
			String key = steps > 0 ? "ArrowRight" : "ArrowLeft";
			for (int i = 0; i < Math.abs(steps); i++) {
				slider.press(key);
			}
			// Wait for the value to be reflected in the display
			Locator valueDisplay = page.locator(valueDisplayLocator);
			valueDisplay.waitFor(new Locator.WaitForOptions().setTimeout(3000));
			String displayedValue = valueDisplay.innerText().trim();
			logger.info("Slider set to: " + value + ", UI displays: " + displayedValue);
			// Compare as double, allowing for minor formatting differences
			double displayed = Double.parseDouble(displayedValue);
			return Math.abs(displayed - value) < 0.0001; // Tolerance for float comparison
		} catch (Exception e) {
			logger.error("Failed to set or validate slider", e);
			return false;
		}
	}

	public boolean setValueInSlider(String sliderLocator, String valueDisplayLocator, int value) {
		try {
			Locator slider = page.locator(sliderLocator);
			// Focus the slider
			slider.focus();
			// Get current value
			int currentValue = Integer.parseInt(slider.getAttribute("value"));
			int step = value > currentValue ? 1 : -1;
			int steps = Math.abs(value - currentValue);
			String key = step > 0 ? "ArrowRight" : "ArrowLeft";
			for (int i = 0; i < steps; i++) {
				slider.press(key);
			}
			// Wait for the value to be reflected in the display
			Locator valueDisplay = page.locator(valueDisplayLocator);
			valueDisplay.waitFor(new Locator.WaitForOptions().setTimeout(3000));
			String displayedValue = valueDisplay.innerText().trim();
			logger.info("Slider set to: " + value + ", UI displays: " + displayedValue);
			return Integer.toString(value).equals(displayedValue);
		} catch (Exception e) {
			logger.error("Failed to set or validate Max Tokens slider", e);
			return false;
		}
	}

	public void pressEscape() {
		try {
			page.keyboard().press("Escape");
			logger.info("Pressed Escape key.");
		} catch (Exception e) {
			logger.error("Failed to press Escape key", e);
		}
	}

	public String getInfoIconTooltipText(String toolXpath, int index) {
		Locator infoIcons = page.locator("xpath=" + toolXpath);
		int count = infoIcons.count();
		if (index < 0 || index >= count) {
			logger.error("Index {} out of bounds for info icons (found {}).", index, count);
			return null;
		}
		infoIcons.nth(index).hover();
		Locator tooltip = page.locator("div[role='tooltip']");
		tooltip.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
		pressEscape();
		return tooltip.first().innerText().trim();
	}

	public Map<String, String> parseSettingsString(String settingsString) {
		Map<String, String> tooltipMap = new HashMap<>();
		String[] lines = settingsString.split("\n");
		for (String line : lines) {
			int colonIndex = line.indexOf(":");
			if (colonIndex != -1) {
				String key = line.substring(0, colonIndex).trim();
				String value = line.substring(colonIndex + 1).trim();
				tooltipMap.put(key, value);
			}
		}
		return tooltipMap;
	}

	public boolean mapComparison(Map<String, String> agent, Map<String, String> skill) {
		ArrayList<String> agents = new ArrayList<String>();
		ArrayList<String> skills = new ArrayList<String>();
		for (Map.Entry<String, String> entry : agent.entrySet()) {
			agents.add(entry.getValue());
		}
		for (Map.Entry<String, String> entries : skill.entrySet()) {
			skills.add(entries.getValue());
		}
		Collections.sort(agents);
		Collections.sort(skills);
		boolean areEqual = agents.equals(skills);
		return areEqual;
	}

	public boolean sameSettingsInTheAIAgentIsReflectedInTheInheritTheAgentLevelSettingsIsDisplayed() {
		try {
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_AGENT_TAB)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_AGENT_TAB)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !isDisplayed(String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM,
							"ACE Flash Agent Premium (gemini-2.0-flash)"))
					|| !clickIfVisible(String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM,
							"ACE Flash Agent Premium (gemini-2.0-flash)"))
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, 2000)
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, 0.2)
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, 0.2)) {
				return false;
			}

			Locator timeoutTextarea = page.locator(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TIMEOUT_MESSAGE_TEXTAREA);
			timeoutTextarea.fill("");
			timeoutTextarea.fill(
					"Editied Sorry, it's taking longer than expected to get an answer. Please hold on for a moment while we try again.");

			if (!isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_SAVE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_SAVE_BUTTON)
					|| !isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_SAVE_SUCCESS_MESSAGE)) {
				return false;
			}

			settings.put("Model", "ACE Flash Agent Premium (gemini-2.0-flash)");
			settings.put("Max Tokens", "2000");
			settings.put("Temp", "0.2");
			settings.put("Top p", "0.2");
			settings.put("Time Out Response",
					"Editied Sorry, it's taking longer than expected to get an answer. Please hold on for a moment while we try again.");

			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					// || !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)) {
				return false;
			}
			if (!mapComparison(settings, parseSettingsString(getInfoIconTooltipText("(//*[@name='info'])[2]", 0)))) {
				return false;
			}

			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean openSettingsPanel() {
		try {
			Locator settingsButton = page.locator(com.automation.locators.Generic_Workspace_Locators.settings_Button);
			logger.info("Waiting for Settings button to be visible...");
			settingsButton
					.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			settingsButton.scrollIntoViewIfNeeded();
			for (int i = 0; i < 3; i++) {
				try {
					settingsButton.click();
					logger.info("Clicked Settings button on attempt {}", i + 1);
					break;
				} catch (Exception e) {
					logger.warn("Failed to click Settings button on attempt {}: {}", i + 1, e.getMessage());
					page.waitForTimeout(1000);
				}
			}
			return true;
		} catch (Exception e) {
			logger.error("Exception in openSettingsPanel: {}", e.getMessage(), e);
			return false;
		}
	}

	public boolean usershouldbeabletoturnoffthetogglebutton() {
		if (!openSettingsPanel()) {
			logger.error("Failed to open the Settings panel, cannot access the toggle.");
			return false;
		}
		Locator toggleInput = page.locator("//input[@name='inheritFromAgent']");
		Locator switchBase = page.locator("span.MuiSwitch-switchBase:has(input[name='inheritFromAgent'])");
		try {
			logger.info("[AIAgentsPage] Attempting to switch OFF the 'Inherit Agent Setting' toggle.");
			toggleInput.setChecked(false);
			logger.info("[AIAgentsPage] Ensured toggle is in the OFF state.");
			PlaywrightAssertions.assertThat(switchBase).not().hasClass("Mui-checked",
					new LocatorAssertions.HasClassOptions().setTimeout(5000));
			logger.info("[AIAgentsPage] Verification SUCCESS: Toggle color is correct (Mui-checked class is absent).");
			return true;
		} catch (AssertionError e) {
			logger.error(
					"[AIAgentsPage] Verification FAILED: 'Mui-checked' class was still present after switching toggle off.",
					e);
			return false;
		} catch (Exception e) {
			logger.error("[AIAgentsPage] An error occurred while switching off the toggle and verifying its state.", e);
			return false;
		}
	}

	public boolean toggleButtonIsSwitchOff() {
		try {
			page.waitForTimeout(2000);
			page.getByRole(AriaRole.CHECKBOX).uncheck();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean closingTheSideHug() {
		try {
			page.getByTestId("skill-setting-close-icon-testId").click();
			return true;
		} catch (Exception e) {
			logger.error("Side Hug is Closed: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean setTheSettingsInTheSkillSettings(String LLM, int token, double temp, double topp) {
		try {

			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	////
	///
	public boolean openPersonalityTab() throws InterruptedException, IOException {
		try {
			System.err.println("entered in personality tab");
			logger.info("[openPersonalityTab] Starting personality tab navigation...");

			// Step 1: Wait for and click the Get Started button
			logger.info("[openPersonalityTab] Waiting for Get Started button to be visible...");
			int maxWaitAttempts = 10;
			boolean getStartedClicked = false;

			for (int attempt = 1; attempt <= maxWaitAttempts; attempt++) {
				logger.info("[openPersonalityTab] Attempt {} of {} to find Get Started button", attempt,
						maxWaitAttempts);
				System.err.println("entered in personality tab 1");

				if (isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)) {
					logger.info("[openPersonalityTab] Get Started button is visible, attempting to click...");
					if (clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)) {
						logger.info("[openPersonalityTab] Successfully clicked Get Started button");
						getStartedClicked = true;
						break;
					} else {
						logger.warn("[openPersonalityTab] Get Started button visible but click failed on attempt {}",
								attempt);
					}
				} else {
					logger.info(
							"[openPersonalityTab] Get Started button not visible on attempt {}, waiting 1 second...",
							attempt);
				}

				if (attempt < maxWaitAttempts) {
					Thread.sleep(1000);
				}
			}

			if (!getStartedClicked) {
				logger.error("[openPersonalityTab] Failed to click Get Started button after {} attempts",
						maxWaitAttempts);
				// Take a screenshot for debugging
				String screenshotPath = "test-output/screenshots/getStartedButton_failed_" + System.currentTimeMillis()
						+ ".png";
				page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
				logger.info("[openPersonalityTab] Screenshot saved to: {}", screenshotPath);
				return false;
			}

			// Step 2: Wait for and click the Agent Personality tab
			logger.info("[openPersonalityTab] Waiting for Agent Personality tab...");
			Thread.sleep(2000); // Wait for page to load after Get Started click

			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)) {
				logger.error("[openPersonalityTab] Agent Personality tab not visible");
				return false;
			}

			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)) {
				logger.error("[openPersonalityTab] Failed to click Agent Personality tab");
				return false;
			}
			logger.info("[openPersonalityTab] Successfully clicked Agent Personality tab");

			// Step 3: Wait for and click the Agent Name field
			logger.info("[openPersonalityTab] Waiting for Agent Name field...");
			Thread.sleep(1000);

			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)) {
				logger.error("[openPersonalityTab] Agent Name field not visible");
				return false;
			}

			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)) {
				logger.error("[openPersonalityTab] Failed to click Agent Name field");
				return false;
			}
			logger.info("[openPersonalityTab] Successfully clicked Agent Name field");

			// Step 4: Enter the agent name
			if (!waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field, "Clara")) {
				logger.error("[openPersonalityTab] Failed to enter agent name 'Clara'");
				return false;
			}
			logger.info("[openPersonalityTab] Successfully entered agent name 'Clara'");

			logger.info("[openPersonalityTab] Personality tab navigation completed successfully");
			return true;

		} catch (Exception e) {
			logger.error("[openPersonalityTab] Exception occurred: {}", e.getMessage(), e);
			return false;
		}
	}

	public boolean switchOnTheToggleButton() {
		if (!openSettingsPanel()) {
			logger.error("Failed to open the Settings panel, cannot access the toggle.");
			return false;
		}
		Locator toggleInput = page.locator("//input[@name='inheritFromAgent']");
		Locator switchBase = page.locator("span.MuiSwitch-switchBase:has(input[name='inheritFromAgent'])");
		try {
			logger.info("[AIAgentsPage] Attempting to switch ON the 'Inherit Agent Setting' toggle.");
			toggleInput.setChecked(true);
			logger.info("[AIAgentsPage] Ensured toggle is in the ON state.");
			PlaywrightAssertions.assertThat(switchBase).hasClass("Mui-checked",
					new LocatorAssertions.HasClassOptions().setTimeout(5000));
			logger.info("[AIAgentsPage] Verification SUCCESS: Toggle color is correct (Mui-checked class is present).");
			return true;
		} catch (AssertionError e) {
			logger.error(
					"[AIAgentsPage] Verification FAILED: 'Mui-checked' class was not present after switching toggle on.",
					e);
			return false;
		} catch (Exception e) {
			logger.error("[AIAgentsPage] An error occurred while switching on the toggle and verifying its state.", e);
			return false;
		}
	}

	public boolean switchOnTheToggleButtonWithOutColorChange() throws InterruptedException {
		Thread.sleep(1000);
		if (!openSettingsPanel()) {
			logger.error("Failed to open the Settings panel, cannot access the toggle.");
			return false;
		}
		Locator toggleInput = page.locator("//input[@name='inheritFromAgent']");
		Locator switchBase = page.locator("span.MuiSwitch-switchBase:has(input[name='inheritFromAgent'])");
		try {
			logger.info("[AIAgentsPage] Attempting to switch ON the 'Inherit Agent Setting' toggle.");
			Thread.sleep(1000);
			toggleInput.setChecked(true);
			logger.info("[AIAgentsPage] Ensured toggle is in the ON state.");
			return true;
		} catch (AssertionError e) {
			logger.error(
					"[AIAgentsPage] Verification FAILED: 'Mui-checked' class was not present after switching toggle on.",
					e);
			return false;
		} catch (Exception e) {
			logger.error("[AIAgentsPage] An error occurred while switching on the toggle and verifying its state.", e);
			return false;
		}
	}

	public boolean switchOffTheToggleButton() {
		if (!openSettingsPanel()) {
			logger.error("Failed to open the Settings panel, cannot access the toggle.");
			return false;
		}
		Locator toggleInput = page.locator("//input[@name='inheritFromAgent']");
		Locator switchBase = page.locator("span.MuiSwitch-switchBase:has(input[name='inheritFromAgent'])");
		try {
			logger.info("[AIAgentsPage] Attempting to switch OFF the 'Inherit Agent Setting' toggle.");
			toggleInput.setChecked(false);
			logger.info("[AIAgentsPage] Ensured toggle is in the OFF state.");
			PlaywrightAssertions.assertThat(switchBase).not().hasClass("Mui-checked",
					new LocatorAssertions.HasClassOptions().setTimeout(5000));
			logger.info("[AIAgentsPage] Verification SUCCESS: Toggle color is correct (Mui-checked class is absent).");
			return true;
		} catch (AssertionError e) {
			logger.error(
					"[AIAgentsPage] Verification FAILED: 'Mui-checked' class was still present after switching toggle off.",
					e);
			return false;
		} catch (Exception e) {
			logger.error("[AIAgentsPage] An error occurred while switching off the toggle and verifying its state.", e);
			return false;
		}
	}

	public boolean enterPersonalityDetails() throws InterruptedException, IOException {
		try {
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Empathetic and supportive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Support use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Respectful and Persuasive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Sales use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Marketing use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Generic use case"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Empathetic and supportive"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point."))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined."))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Technical"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Generally used for Developer tools, technical documentation, or IT support. Tone: Precise, Factual, and Objective"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Never"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
							"🤖 Hello, Human! 🌟 Welcome! I'm your friendly bot, here to assist you with whatever you need. 🚀💡 Ask me anything, and I'll do my best to help! ✨ Need info? I've got it! 🔍 Looking for answers? Let's find them! 🎉 Just here to chat? Let's have some fun! Type your question, and let's get started! ⌨️😊")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean savePersonality() {
		try {
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean openSkillsTab() {
		try {
			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickAddSkill() {
		try {
			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean enterSkillDetails() {
		try {
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !waitForElementInvisible(AIAgentic_Locators.skill_Page_Loader)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean saveSkill() {
		try {
			page.waitForTimeout(3000);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button))
				return false;
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean goToSkillListingPage() {
		try {
			if (!isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Travel Assistant"))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean isSkillDisplayed() {
		try {
			logger.info("Checking if skill 'Travel Assistant' is displayed...");
			String skillLocator = getDynamicXPath(AIAgentic_Locators.containsText, "Travel Assistant");
			logger.info("Skill locator: {}", skillLocator);
			boolean isDisplayed = isDisplayed(skillLocator);
			logger.info("Skill display check result: {}", isDisplayed);
			if (!isDisplayed) {
				logger.warn("Skill 'Travel Assistant' is not displayed on the page");
				return false;
			}
			logger.info("Skill 'Travel Assistant' is displayed successfully");
			return true;
		} catch (Exception e) {
			logger.error("Error checking skill display: {}", e.getMessage(), e);
			return false;
		}
	}

	public boolean settingsIconDisplayed() {
		try {
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean settingsIconClicked() {
		try {
			if (!clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean sideHugIsDisplayed() {
		try {
			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickOnSideHugCloseButton() {
		try {
			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickOnSettingsIconToOpenSideHug() {
		try {
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean inheritAgentSettingSubTextShouldDisplayedAsToApplyAgentSettingsOnYourSkill() {
		try {
			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL_SUBTEXT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm_Yes)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm_Yes)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean InheritAgentSettingsLabelAndToggleIsDisplayed() {
		try {
			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL_SUBTEXT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public String getSelectedModelName(String Locator) {
		String modelNameLocator = Locator;
		try {
			Locator modelNameElement = page.locator(modelNameLocator);
			modelNameElement
					.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(5000));
			String modelName = modelNameElement.innerText();
			logger.info("Retrieved selected model name: {}", modelName);
			return modelName;
		} catch (Exception e) {
			logger.error("Could not get the selected model name using locator: " + modelNameLocator, e);
			return null;
		}
	}

	public boolean skillSettingsInheritAgentLevelSettingsByDefultIsDisplayed() {
		logger.info(
				"[AIAgentsPage] ==> Starting execution of skillSettingsInheritAgentLevelSettingsByDefultIsDisplayed()");
		try {
			// Remove settings_Agent_Sub_Tab and use toggle label as section indicator
			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_MODEL_SELECTED)) {
				return false;
			}
			settings.put("Model", getSelectedModelName(AIAgentic_Locators.SKILL_SETTINGS_MODEL_SELECTED));
			settings.put("Max Tokens", getText(AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_VALUE));
			settings.put("Temp", getText(AIAgentic_Locators.SKILL_SETTINGS_TEMPERATURE_VALUE));
			settings.put("Top p", getText(AIAgentic_Locators.SKILL_SETTINGS_TOP_P_VALUE));
			settings.put("Time Out Response", getText(AIAgentic_Locators.SKILL_SETTINGS_TIMEOUT_RESPONSE_TEXTAREA));

			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)) {
				return false;
			}

			if (!isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm_Yes)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm_Yes)) {
				return false;
			}

			// Remove skill_Settings_Icon and use toggle as section indicator
			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)) {
				return false;
			}
			if (!mapComparison(settings, parseSettingsString(getInfoIconTooltipText("(//*[@name='info'])[2]", 0)))) {
				logger.warn("[AIAgentsPage] ==> mapComparison returned false.");
				return false;
			}
			logger.info(
					"[AIAgentsPage] ==> Execution of skillSettingsInheritAgentLevelSettingsByDefultIsDisplayed() completed successfully.");
			return true;
		} catch (Exception e) {
			logger.error("[AIAgentsPage] ==> Exception in skillSettingsInheritAgentLevelSettingsByDefultIsDisplayed()",
					e);
			e.printStackTrace();
			return false;
		}
	}

	public boolean inheritAgentSettingsToggleButtonIsInEnabledAndToggleButtonIsONDisplayed() {
		try {
			// !isInheritFromAgentToggleEnabled(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
			if (!isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_SIDE_HUG_CLOSE_BUTTON)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm_Yes)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm_Yes)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public String getValueFromSliderTextBox(String valueDisplayLocator) {
		try {
			Thread.sleep(1000);
			// Wait for the value to be reflected in the display
			Locator valueDisplay = page.locator(valueDisplayLocator);
			valueDisplay.waitFor(new Locator.WaitForOptions().setTimeout(3000));
			String displayedValue = valueDisplay.innerText().trim();
			return displayedValue;
		} catch (Exception e) {
			logger.error("Failed to set or validate Max Tokens slider", e);
			return null;
		}
	}

	private String normalizeQuotes(String text) {
		if (text == null)
			return null;
		// Replace curly single and double quotes with straight ones
		return text.replace("‘", "'").replace("’", "'").replace("“", "\"").replace("”", "\"");
	}

	public boolean toolTipValueComparison(String locator, String expectedText, int index) {
		try {
			String actualText = getInfoIconTooltipText(locator, index);
			if (actualText == null) {
				logger.error("Tooltip text is null for locators: {}", locator);
				return false;
			}
			// Normalize whitespace and quotes for robust comparison
			String actualNormalized = normalizeQuotes(actualText.trim().replaceAll("\\s+", " "));
			String expectedNormalized = normalizeQuotes(expectedText.trim().replaceAll("\\s+", " "));
			boolean match = actualNormalized.contains(expectedNormalized);
			if (!match) {
				logger.error("Tooltip text mismatch. Expected: '{}', Actual: '{}'", expectedNormalized,
						actualNormalized);
			}
			return match;
		} catch (Exception e) {
			logger.error("Exception during tooltip value comparison for locator: {}", locator, e);
			return false;
		}
	}

	// Helper method to map expected text to index
	public int getHelperTextIndex(String expectedText) {
		switch (expectedText) {
		case "Sets the maximum length of the response; higher values allow longer responses.":
			return 2;
		case "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both.":
			return 3;
		case "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both.":
			return 4;
		default:
			throw new IllegalArgumentException("Unknown helper text: " + expectedText);
		}
	}

	public boolean isInheritFromAgentToggleEnabled(String locator) {
		Locator toggle = page.locator(locator);
		return toggle.isChecked(); // Returns true if the toggle is ON (checked)
	}

//	public boolean Verify_New_Tab_AI_Agent_in_Newly_Created_Workspaces() throws InterruptedException, IOException {
//		globalWorkspaceName = generic_Workspace_Creation_Name_Return();
//		try {
//			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//							.contains("Build your first AI Agent")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
//							"Easily build and deploy no-code conversational AI agents using natural language.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field, "Au")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Minimum_Character_Limit_Error_Message)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field, "Aut")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Minimum_Character_Limit_Error_Message)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Automotive Services Automotive Services Automotive Services ")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Limit_Exceed_Error_Message)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Automotive Services Automotive Services Automotive")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Limit_Exceed_Error_Message)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Automotive Services Automotive Services Autom&(*&")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Special_Character_Error_Message)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Automotive Services Automotive Services Autom    ")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Special_Character_Error_Message)
//					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Required_Error_Message)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Required_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Empathetic and supportive"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Support use case"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Respectful and Persuasive"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Sales use case"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Marketing use case"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Generic use case"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point."))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined."))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Technical"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Generally used for Developer tools, technical documentation, or IT support. Tone: Precise, Factual, and Objective"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, "S")
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample Text")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, " ")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Hello, this is a test. こんにちは")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
//					|| !actionMoveToElement(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
//									"AI Agent will refer the user provided greetings message while generating the final response.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field, " ")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Empty_Error_Message)
//					|| !clearTextBoxInActions(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Required_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varai")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Never")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Occasionally")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Frequently")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//							.contains("Build your first AI Agent")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
//							"Easily build and deploy no-code conversational AI agents using natural language.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, "S")
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample Text")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, " ")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Hello, this is a test. こんにちは")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
//					|| !actionMoveToElement(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
//									"AI Agent will refer the user provided greetings message while generating the final response.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field, " ")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Empty_Error_Message)
//					|| !clearTextBoxInActions(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Required_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varai")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Never")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Occasionally")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Frequently")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//							.contains("Build your first AI Agent")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
//							"Easily build and deploy no-code conversational AI agents using natural language.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, "S")
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample Text")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, " ")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Hello, this is a test. こんにちは")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
//					|| !actionMoveToElement(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
//									"AI Agent will refer the user provided greetings message while generating the final response.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field, " ")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Empty_Error_Message)
//					|| !clearTextBoxInActions(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Required_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varai")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Never")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Occasionally")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Frequently")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//							.contains("Build your first AI Agent")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
//							"Easily build and deploy no-code conversational AI agents using natural language.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, "S")
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample Text")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, " ")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Hello, this is a test. こんにちは")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
//					|| !actionMoveToElement(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
//									"AI Agent will refer the user provided greetings message while generating the final response.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field, " ")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Empty_Error_Message)
//					|| !clearTextBoxInActions(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Required_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions")
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varai")
//					|| !waitForElementInvisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Never")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Occasionally")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Frequently")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Cancel)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
//					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//							.contains("Build your first AI Agent")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
//							"Easily build and deploy no-code conversational AI agents using natural language.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Hello, this is a test. こんにちは")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"🤖 Hello, Human! 🌟 Welcome! I'm your friendly bot, here to assist you with whatever you need. 🚀💡 Ask me anything, and I'll do my best to help! ✨ Need info? I've got it! 🔍 Looking for answers? Let's find them! 🎉 Just here to chat? Let's have some fun! Type your question, and let's get started! ⌨️😊")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Frequently")
//					|| !isDisplayed(
//							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
//									"Sophisticated"))
//					|| !getText(
//							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
//									"Sophisticated"))
//							.contains("Sophisticated")
//					|| !isDisplayed(
//							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
//									"Clever And Playful"))
//					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
//							"Clever And Playful")).contains("Clever And Playful")
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name, "Clara"))
//					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name,
//							"Clara")).contains("Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"ClaraEdited")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//							.contains("Clever and Playful")
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//							.contains("Sophisticated")
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//							.contains("Frequently")
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
//					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()
//
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
//							.contains("Hello, this is a test. こんにちは")
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
//							"Hello, this is a test in Hindi")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name, "ClaraEdited"))
//					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name,
//							"ClaraEdited")).contains("ClaraEdited")
//					|| !isDisplayed(
//							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
//									"Professional And Positive"))
//					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
//							"Professional And Positive")).contains("Professional And Positive")
//					|| !isDisplayed(
//							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
//									"Straightforward"))
//					|| !getText(
//							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
//									"Straightforward"))
//							.contains("Straightforward")
//					|| !isDisplayed(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//					|| !getText(getDynamicXPath(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
//							.contains("Emoticon: Occasionally")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message_Sub_Text)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Edit_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Edit_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Agent personality successfully updated."))) {
//				return false;
//			}
//			return true;
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			return false;
//		}
//	}

	public boolean Verify_New_Tab_AI_Agent_Skills_in_Newly_Created_Workspaces() {
		// searchWorkspace("AutoL1GPUbuCls");
		try {
			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "C")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Minimum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field,
							"cakbmanfxblanlbfnalfnblanfblanlfjnblafnblanlbnaljbnalblanlbnaljbnal")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Maximum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field,
							"cakbmanfxblanlbfnalfnblanf(*&^%anlbnaljbnal")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Invalid_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "       ")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Invalid_Error_Message)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !waitForElementInvisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Invalid_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field, "c")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Minimum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"aadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljn")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Maximum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field, "          ")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Minimum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Invalid_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Invalid_Character_Error_Message)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Label)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Note: The description should clearly define the task and specify the actions the agent is required to perform."))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)) {
				return false;
			}

			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Travel Assistant Agent"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Travel Assistant Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Label)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.toast_Close_Button)) {
				return false;
			}

			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down_Close_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down_Close_Button)
					|| !escButton() || !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Description and base template both cannot be empty"))
					|| !clickIfVisible(AIAgentic_Locators.toast_Close_Button)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Sub_text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Popup_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !clearTextBoxInActions(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)) {
				return false;
			}
			enterLargeText(page, AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field, "   ")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Popup_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field,
							"*&(^*%$&#$^%&^*^(")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !waitForElementInvisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)) {
				return false;
			}

			if (!waitForElementInvisible(getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles, "Travel Assistant"))) {
				return false;
			}

			if (!isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !clickIfVisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant")).contains("FAQ")
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !clickIfVisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Intent_DropDown_Values, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)) {
				return false;
			}

			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant2")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isEnabled(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)) {
				return false;
			}

			if (!isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !clickIfVisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !escButton() || !waitForElementInvisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !waitForElementInvisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles, "Travel Assistant"))) {
				return false;
			}

			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant2")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isEnabled(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant2"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant2")).contains("FAQ")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean skillvalidatonWithoutIntent() {
		try {

			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Restaurant Reservation")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"Planning a meal at Restaurant has never been easier. Reserve your table online in just a few clicks and guarantee a seamless dining experience. Choose the date and time that suits you best, and let us take care of the rest. We'll send you a confirmation so you can relax and anticipate a wonderful meal with us.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !waitForElementInvisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
									"Restaurant Reservation"))) {
				return false;
			}

			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))) {
				return false;
			}

			page.locator(Generic_Workspace_Locators.importExportFileUpload).setInputFiles(
					Paths.get(Configuration.getInstance().getProperty("Intent_Entities_FileToUpload_Valid")));

			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			Thread.sleep(1000);

			if (!isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Ready")) {
				return false;
			}

			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			if (!isDisplayed(
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Restaurant Reservation"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Restaurant Reservation")).contains("Order_Food")
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !waitForElementInvisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
									"Restaurant Reservation"))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean skillvalidatonWithEngagementRules() {
		try {
			if (!isDisplayed(
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Restaurant Reservation"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.containsText, "Minimum 25 characters are required"))
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"THE")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.containsText, "Minimum 25 characters are required"))
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"THEajbvkabevkhjbaksebvknm&*(^*%&$&^*(")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"), "")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"THEajbvkabevkhjbaksebvknm&*(^*%&$&^*(")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Restaurant Reservation")).contains("Order_Food")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean skillvalidatonWithEngagementRulesGuardRailsWithMaximumCharacterLimit() {
		try {
			if (!isDisplayed(
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Restaurant Reservation"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Restaurant Reservation")).contains("Order_Food")
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"")) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"1"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "1"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"2"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "2"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"3"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "3"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"4"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "4"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"), "")) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "1"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "1"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "2"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "2"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "3"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "3"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "4"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "4"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"0"), "")) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "0"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"1"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "1"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"2"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "2"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"3"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "3"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"4"))) {
				return false;
			}
			enterLargeTextwithIteration(page, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "4"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

//	public boolean Verify_Skill_Limits_Validations() {
//		String skills = "";
//		try {
//			globalWorkspaceName = generic_Workspace_Creation_Name_Return();
//			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
//							.contains("Build your first AI Agent")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
//					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
//							"Easily build and deploy no-code conversational AI agents using natural language.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
//					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
//							"Clara")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Empathetic and supportive"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Support use case"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Respectful and Persuasive"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Sales use case"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Marketing use case"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Generic use case"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point."))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined."))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Technical"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
//							"Generally used for Developer tools, technical documentation, or IT support. Tone: Precise, Factual, and Objective"))
//					|| !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
//					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
//					|| !actionMoveToElement(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
//									"AI Agent will refer the user provided greetings message while generating the final response.")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
//					|| !waitForAndEnterText(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
//							"🤖 Hello, Human! 🌟 Welcome! I'm your friendly bot, here to assist you with whatever you need. 🚀💡 Ask me anything, and I'll do my best to help! ✨ Need info? I've got it! 🔍 Looking for answers? Let's find them! 🎉 Just here to chat? Let's have some fun! Type your question, and let's get started! ⌨️😊")
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
//					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
//					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message_Sub_Text)
//					|| !isDisplayed(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
//					|| !clickIfVisible(
//							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)) {
//				return false;
//			}
//
//			for (int i = 1; i <= 25; i++) {
//				skills = "Auto" + textGenerator();
//				if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
//						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
//						|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Add Skill"))
//						|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Add Skill"))) {
//					return false;
//				}
//				if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
//						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
//						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
//						|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
//						|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, skills)
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
//						|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
//								"Planning a meal at Restaurant has never been easier. Reserve your table online in just a few clicks and guarantee a seamless dining experience. Choose the date and time that suits you best, and let us take care of the rest. We'll send you a confirmation so you can relax and anticipate a wonderful meal with us.")
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
//						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
//						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
//						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
//						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
//						|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, skills))
//						|| !waitForElementInvisible(getDynamicXPath(
//								AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles, skills))) {
//					return false;
//				}
//			}
//			return true;
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			return false;
//		}
//	}

//	public boolean Verify_user_able_to_add_Agent_Personality_System_Prompt_Defined_at_Workspace_Level_for_a_single_agent() {
//		// TODO Auto-generated method stub
//		return false;
//	}
	public boolean llmConfigurationIsDisplayed() {
		try {
			Locator configHeader = page.locator(AIAgentic_Locators.SKILL_SETTINGS_LLM_CONFIGURATION);
			Locator configSubtext = page.locator(AIAgentic_Locators.SKILL_SETTINGS_LLM_CONFIGURATION_SUBTEXT);
			// Assert both are visible
			if (!configHeader.isVisible() || !configSubtext.isVisible()) {
				logger.error("LLM Configuration header or subtext not visible");
				return false;
			}
			// Assert correct text
			String headerText = configHeader.innerText().trim();
			String subtext = configSubtext.innerText().trim();
			boolean headerOk = "LLM Configuration".equals(headerText);
			boolean subtextOk = "Key LLM parameters for response optimization".equals(subtext);
			if (!headerOk)
				logger.error("Header text mismatch: {}", headerText);
			if (!subtextOk)
				logger.error("Subtext mismatch: {}", subtext);
			return headerOk && subtextOk;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean customAgentIsLiveIsDisplayed() {
		try {
			// Wait for the popup to appear with a timeout
			logger.info("Waiting for Custom Settings popup to appear...");

			// Wait for either the header or subtext to be visible first
			page.waitForSelector(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP,
					new Page.WaitForSelectorOptions().setTimeout(10000));
			page.waitForSelector(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP_SUBTEXT,
					new Page.WaitForSelectorOptions().setTimeout(10000));

			Locator customHeader = page.locator(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP);
			Locator customHeaderSubtext = page.locator(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP_SUBTEXT);

			// Wait a bit more for elements to be fully visible
			Thread.sleep(1000);

			// Assert both are visible
			if (!customHeader.isVisible() || !customHeaderSubtext.isVisible()) {
				logger.error("Custom settings header or subtext not visible after waiting");
				// Take a screenshot for debugging
				takeDebugScreenshot("custom_settings_popup_not_visible");
				return false;
			}

			// Assert correct text
			String headerText = customHeader.innerText().trim();
			String subtext = customHeaderSubtext.innerText().trim();

			logger.info("Found header text: '{}'", headerText);
			logger.info("Found subtext: '{}'", subtext);

			boolean headerOk = "Custom Settings are already live".equals(headerText);
			boolean subtextOk = "Do you wish to inherit agent settings for your skill?".equals(subtext);

			if (!headerOk)
				logger.error("Header text mismatch: expected 'Custom Settings are already live', found '{}'",
						headerText);
			if (!subtextOk)
				logger.error(
						"Subtext mismatch: expected 'Do you wish to inherit agent settings for your skill?', found '{}'",
						subtext);

			return headerOk && subtextOk;
		} catch (Exception e) {
			logger.error("Exception in customAgentIsLiveIsDisplayed: ", e);
			takeDebugScreenshot("custom_settings_popup_exception");
			return false;
		}
	}

//	public boolean customAgentIsLiveIsDisplayed() {
//		try {
//			Locator customHeader = page.locator(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP);
//			Locator customHeaderSubtext = page.locator(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP_SUBTEXT);
//			// Assert both are visible
//			if (!customHeader.isVisible() || !customHeaderSubtext.isVisible()) {
//				logger.error("Custom settings header or subtext not visible");
//				return false;
//			}
//			// Assert correct text
//			String headerText = customHeader.innerText().trim();
//			String subtext = customHeaderSubtext.innerText().trim();
//			boolean headerOk = "Custom Settings are already live".equals(headerText);
//			boolean subtextOk = "Do you wish to inherit agent settings for your skill?".equals(subtext);
//			if (!headerOk)
//				logger.error("Header text mismatch: {}", headerText);
//			if (!subtextOk)
//				logger.error("Subtext mismatch: {}", subtext);
//			return headerOk && subtextOk;
//		} catch (Exception e) {
//			e.printStackTrace();
//			return false;
//		}
//	}

	public boolean modelConfigurationSectionNaviagted() {
		try {
			Locator configHeader = page.locator(AIAgentic_Locators.SKILL_SETTINGS_MODEL_DROPDOWN);
			// Assert both are visible
			if (!configHeader.isVisible()) {
				logger.error("LLM Configuration Model Is Displayed");
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickModelDropdown() {
		return CommonUiFunctions.clickWithRetry(page, AIAgentic_Locators.SKILL_SETTINGS_MODEL_DROPDOWN, 3, logger);
	}

	// --- Skill Settings LLM Configuration Methods ---
	public boolean clickOnCustomSettingsPromptButton(String buttonText) {
		try {
			logger.info("Attempting to click '{}' button on Custom Settings prompt", buttonText);

			switch (buttonText) {
			case "Yes":
				page.locator(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP_YES_BUTTON).click();
				break;
			case "No":
				page.locator(AIAgentic_Locators.CUSTOM_SETTINGS_POPUP_NO_BUTTON).click();
				break;
			default:
				logger.warn("Button '{}' not handled in clickOnCustomSettingsPromptButton()", buttonText);
				return false;
			}

			logger.info("Successfully clicked '{}' button on Custom Settings prompt", buttonText);
			return true;

		} catch (Exception e) {
			logger.error("Failed to click '{}' button on Custom Settings prompt", buttonText, e);
			return false;
		}
	}

	public boolean selectModelFromList(String modelName) {
		try {
			pressEscape();
			page.locator(AIAgentic_Locators.SKILL_SETTINGS_MODEL_DROPDOWN).click();
			page.locator(String.format(AIAgentic_Locators.SKILL_SETTINGS_MODEL_OPTION, modelName)).click();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean isSelectedModelDisplayed(String modelName) {
		try {
			Locator selected = page.locator(AIAgentic_Locators.SKILL_SETTINGS_MODEL_SELECTED);
			return selected.innerText().contains(modelName);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean userNavigatesToTheMaxTokens() {
		try {
			Locator selected = page.locator(AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_SLIDER);
			return selected.isVisible();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//	setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_SLIDER,
//			AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, 1000);
//	setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_TEMPERATURE_SLIDER,
//			AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, 0.5);
//	setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_TOP_P_SLIDER,
//			AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, 0.5);
//	// Change Timeout Response
//	updateTimeoutResponseMessage("Updated timeout response for custom settings !!");

//	public boolean slideSlider(String sliderName, double from, double to) {
//		try {
//			selectModelFromList("ACE Agentic pro (gpt-4o-mini)");
//			// Change sliders to new values.
//			setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_SLIDER,
//					AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, 1000);
//			setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_TEMPERATURE_SLIDER,
//					AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, 0.5);
//			setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_TOP_P_SLIDER,
//					AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, 0.5);
//			// Change Timeout Response
//			updateTimeoutResponseMessage("Updated timeout response for custom settings !!");
//			return true;
//		} catch (Exception e) {
//			e.printStackTrace();
//			return false;
//		}
//	}

	public boolean isSliderValueUpdated(String sliderName, double expectedValue) {
		try {
			String valueLocator = null;
			if (sliderName.equalsIgnoreCase("Max Tokens")) {
				valueLocator = AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_VALUE;
			} else if (sliderName.equalsIgnoreCase("Temperature")) {
				valueLocator = AIAgentic_Locators.SKILL_SETTINGS_TEMPERATURE_VALUE;
			} else if (sliderName.equalsIgnoreCase("Top P")) {
				valueLocator = AIAgentic_Locators.SKILL_SETTINGS_TOP_P_VALUE;
			}
			if (valueLocator == null)
				return false;
			Locator valueBox = page.locator(valueLocator);
			return valueBox.inputValue().equals(String.valueOf(expectedValue));
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean isHelperTextDisplayed(String sliderName, String expectedText) {
		try {
			String helperLocator = null;
			if (sliderName.equalsIgnoreCase("Max Tokens")) {
				helperLocator = AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_HELPER;
			} else if (sliderName.equalsIgnoreCase("Temperature")) {
				helperLocator = AIAgentic_Locators.SKILL_SETTINGS_TEMPERATURE_HELPER;
			} else if (sliderName.equalsIgnoreCase("Top P")) {
				helperLocator = AIAgentic_Locators.SKILL_SETTINGS_TOP_P_HELPER;
			}
			if (helperLocator == null)
				return false;
			Locator helper = page.locator(helperLocator);
			return helper.innerText().trim().equals(expectedText.trim());
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean updateTimeoutResponseMessage(String message) {
		try {
			Locator textarea = page.locator(AIAgentic_Locators.SKILL_SETTINGS_TIMEOUT_RESPONSE_TEXTAREA);
			textarea.fill("");
			textarea.fill(message);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean isTimeoutMessageSaved() {
		try {
			Locator success = page.locator(AIAgentic_Locators.SKILL_SETTINGS_TIMEOUT_RESPONSE_TEXTAREA);
			return success.isVisible();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean clickButton(String buttonName) {
		try {
			Locator button = page.locator("//button[normalize-space()='" + buttonName + "' and not(@disabled)]");
			button.scrollIntoViewIfNeeded();
			button.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));
			button.click();
			return true;
		} catch (Exception e) {
			page.screenshot(new Page.ScreenshotOptions()
					.setPath(Paths.get("test-output/screenshots/" + buttonName + "_button_error.png")));
			logger.error("Could not click '" + buttonName + "' button", e);
			return false;
		}
	}

	public boolean isSaveButtonEnabled() {
		try {
			Locator saveButton = page.locator(AIAgentic_Locators.SKILL_SETTINGS_SAVE_BUTTON_ENABLED);
			return saveButton.isEnabled();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//			Locator close = page.locator(AIAgentic_Locators.SKILL_SETTINGS_SUCCESS_MESSAGE_TOAST_CLOSE);
//			close.click();
//			return message.innerText().contains(expectedMessage);
//		} catch (Exception e) {
//			e.printStackTrace();
//			return false;
//		}
//	}

	public boolean isSuccessMessageDisplayed(String expectedMessage) {
		try {
			Thread.sleep(2000);
			Locator message = page.locator(AIAgentic_Locators.SKILL_SETTINGS_SUCCESS_MESSAGE);
			Locator close = page.locator(AIAgentic_Locators.SKILL_SETTINGS_SUCCESS_MESSAGE_TOAST_CLOSE);

			// Wait for the message to be visible (timeout: 5 seconds)
			if (!message.isVisible(new Locator.IsVisibleOptions().setTimeout(5000))) {
				System.err.println("Success message not visible within timeout.");
				return false;
			}

			String actualMessage = message.innerText().trim();
			boolean isMatch = actualMessage.contains(expectedMessage);

			if (!isMatch) {
				System.err.printf("Expected message '%s' not found. Actual: '%s'%n", expectedMessage, actualMessage);
			}

			// Wait for the close button to be visible and enabled before clicking
			if (close.isVisible() && close.isEnabled()) {
				close.click();
			} else {
				System.err.println("Close button not visible or not enabled.");
			}
			Thread.sleep(1000);
			return isMatch;
		} catch (Exception e) {
			System.err.println("Exception in isSuccessMessageDisplayed: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}

	// Debug helpers for SkillSettingsSteps
	public String getSelectedModel() {
		try {
			// Assumes the selected model is shown in a dropdown button/span
			Locator modelDropdown = page.locator("[data-testid='model-dropdown-selected']");
			if (modelDropdown.isVisible()) {
				return modelDropdown.textContent();
			}
		} catch (Exception e) {
			logger.warn("Could not get selected model: {}", e.getMessage());
		}
		return "(not found)";
	}

	public String getSliderValue(String sliderName) {
		try {
			// Map sliderName to its textbox or value display locator
			String locator = null;
			switch (sliderName.toLowerCase()) {
			case "max tokens":
				locator = "input[name='maxTokens']";
				break;
			case "temperature":
				locator = "input[name='temperature']";
				break;
			case "top p":
				locator = "input[name='topP']";
				break;
			default:
				return "(unknown slider)";
			}
			Locator valueBox = page.locator(locator);
			if (valueBox.isVisible()) {
				return valueBox.inputValue();
			}
		} catch (Exception e) {
			logger.warn("Could not get slider value for {}: {}", sliderName, e.getMessage());
		}
		return "(not found)";
	}

	public String getTimeoutResponseValue() {
		try {
			Locator textarea = page.locator("textarea[name='timeoutResponse']");
			if (textarea.isVisible()) {
				return textarea.inputValue();
			}
		} catch (Exception e) {
			logger.warn("Could not get timeout response value: {}", e.getMessage());
		}
		return "(not found)";
	}

	public void takeDebugScreenshot(String name) {
		try {
			String path = "test-output/screenshots/debug_" + name + ".png";
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)));
			logger.info("Debug screenshot saved: {}", path);
		} catch (Exception e) {
			logger.warn("Could not take debug screenshot: {}", e.getMessage());
		}
	}

	// Ensures all required fields are changed so Save button is enabled
	public void updateAllSettingsForSave() {
		// Select a different model first, then the desired one
		selectModelFromList("ACE Agent Premium (gpt-4o)");
		selectModelFromList("ACE Agentic pro (gpt-4o-mini)");
		// Change sliders to new values.
		setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_MAX_TOKENS_SLIDER,
				AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, 1000);
		setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_TEMPERATURE_SLIDER,
				AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, 0.5);
		setValueInSlider(AIAgentic_Locators.SKILL_SETTINGS_TOP_P_SLIDER,
				AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, 0.5);
		// Change Timeout Response
		updateTimeoutResponseMessage("Updated timeout response " + System.currentTimeMillis());
	}

	public boolean SettingsInTheAIAgentIsReflectedInTheInheritTheAgentLevelSettingsIsDisplayed() {
		try {
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_AGENT_TAB)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_AGENT_TAB)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !isDisplayed(String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM,
							"ACE Flash Agent Pro (gemini-2.0-flash-lite)"))
					|| !clickIfVisible(String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM,
							"ACE Flash Agent Pro (gemini-2.0-flash-lite)"))
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, 1500)
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, 0.4)
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, 0.4)) {
				return false;
			}

			Locator timeoutTextarea = page.locator(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TIMEOUT_MESSAGE_TEXTAREA);
			timeoutTextarea.fill("");
			timeoutTextarea.fill("Updated the agent skills fall back message!!!!!");

			if (!isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_SAVE_BUTTON)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_SAVE_BUTTON)
					|| !isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_SAVE_SUCCESS_MESSAGE)) {
				return false;
			}

			settings.put("Model", "ACE Flash Agent Pro (gemini-2.0-flash-lite)");
			settings.put("Max Tokens", "1500");
			settings.put("Temp", "0.4");
			settings.put("Top p", "0.4");
			settings.put("Time Out Response", "Updated the agent skills fall back message!!!!!");

			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Settings_Icon)
					// || !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					// || !clickIfVisible(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_INHERIT_AGENT)
					|| !isDisplayed(AIAgentic_Locators.SKILL_SETTINGS_TOGGLE_LABEL)) {
				return false;
			}

			skill_settings.put("Model", getText(AIAgentic_Locators.SKILL_SETTINGS_MODEL_SELECTED));
			skill_settings.put("Max Tokens",
					getValueFromSliderTextBox(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY));
			skill_settings.put("Temp",
					getValueFromSliderTextBox(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY));
			skill_settings.put("Top p",
					getValueFromSliderTextBox(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY));
			skill_settings.put("Time Out Response",
					getText(AIAgentic_Locators.SKILL_SETTINGS_TIMEOUT_RESPONSE_TEXTAREA));

			if (!mapComparison(settings, skill_settings)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
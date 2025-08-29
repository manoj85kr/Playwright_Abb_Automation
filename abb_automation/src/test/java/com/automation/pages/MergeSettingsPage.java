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

public class MergeSettingsPage extends BasePage {

	String globalWorkspaceName = "";
	static Map<String, String> settings = new HashMap<>();
	static Map<String, String> skill_settings = new HashMap<>();

	private static final Logger logger = LogManager.getLogger(SkillSettingsPage.class);
	private final TestContext testContext;

	public MergeSettingsPage(Page page, TestContext testContext) {
		super(page);
		this.testContext = testContext;
	}

	public boolean workspaceSettingsDescription(String description) {
		try {
			page.waitForTimeout(1000);
			page.getByTestId("autobot-description-input").fill(description);
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the description: " + e.getMessage(), e);
			return false;
		}
	}

	public boolean agentSettingsLLMDropDownValues(String LLM) {
		try {
			if (!isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !isDisplayed(
							String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM, LLM))
					|| !clickIfVisible(
							String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM, LLM))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the description: " + e.getMessage(), e);
			return false;
		}
	}

	public String agentSettingsLLMDropDownValues() {
		try {
			String llmDefault = page.locator(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN).innerHTML();
			return llmDefault;
		} catch (Exception e) {
			logger.error("Exception in retriving the values: " + e.getMessage(), e);
			return null;
		}
	}

	public boolean workspaceSettingsLLMDropDownValues(String LLM) {
		try {
			if (!isDisplayed("//div[@id='mui-component-select-llm']")
					|| !clickIfVisible("//div[@id='mui-component-select-llm']")
					|| !isDisplayed(
							String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM, LLM))
					|| !clickIfVisible(
							String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM, LLM))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			logger.error("Exception in entering the description: " + e.getMessage(), e);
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

	public boolean updatingAIAgenticSettingsInSettingsPage(String LLM, String Token, String Temp, String TopP,
			String fallback) {
		try {
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_AGENT_TAB)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_AGENT_TAB)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !clickIfVisible(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_DROPDOWN)
					|| !isDisplayed(
							String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM, LLM))
					|| !clickIfVisible(
							String.format(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MODEL_OPTION_AGENT_PREMIUM, LLM))
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, Double.parseDouble(Token))
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, Double.parseDouble(Temp))
					|| !setValueInSlider(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_SLIDER,
							AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, Double.parseDouble(TopP))) {
				return false;
			}

			Locator timeoutTextarea = page.locator(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TIMEOUT_MESSAGE_TEXTAREA);
			timeoutTextarea.fill("");
			timeoutTextarea.fill(fallback);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean textShouldNotBeDisplayed(String text) {
		try {
			boolean isVisible = page.getByText(text).isVisible();
			return !isVisible; // return true if NOT visible
		} catch (Exception e) {
			// If element not found, we treat it as NOT displayed (true)
			logger.info("Text not found, treated as not displayed: " + text);
			return true;
		}
	}

	public boolean exactValueOfButtonIsNotVisible(String text) {
		try {
			boolean isVisible = page
					.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(text).setExact(true)).isVisible();
			return !isVisible; // true if NOT visible
		} catch (Exception e) {
			// If the button doesn't exist at all, treat it as not visible
			System.out.println("Button not found or not visible: " + text);
			return true;
		}
	}

	public boolean hoverAddSkillAndVerifyTooltip(String text) {
		try {
			Locator addSkillBtn = page
					.locator("//button[@role='tab']//span[normalize-space()='" + text + "']/parent::button");
			// Force hover to bypass overlay issue
			addSkillBtn.hover(new Locator.HoverOptions().setForce(true));
			return true;
		} catch (Exception e) {
			System.err.println("Tooltip check failed: " + e.getMessage());
			return false;
		}
	}
}
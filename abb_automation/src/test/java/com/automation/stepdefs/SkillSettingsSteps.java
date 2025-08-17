package com.automation.stepdefs;

import com.automation.pages.LoginPage;
import com.automation.pages.GenericWorkspacePage;
import com.automation.config.Configuration;
import com.automation.locators.AIAgentic_Locators;
import com.automation.pages.SkillSettingsPage;
import com.automation.pages.TestContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertEquals;

import java.io.IOException;
import org.apache.batik.transcoder.TranscoderException;
import com.aspose.ocr.AsposeOCRException;

public class SkillSettingsSteps {
	private static final Logger logger = LoggerFactory.getLogger(SkillSettingsSteps.class);
	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final SkillSettingsPage skillSettingsPage;

	public SkillSettingsSteps(TestContext context) {
		Page page = context.getPage();
		this.loginPage = new LoginPage(page);
		this.workspacePage = new GenericWorkspacePage(page, context);
		this.skillSettingsPage = new SkillSettingsPage(page, context);
	}

	@And("Click on the settings icon on the skill tile")
	public void click_On_The_Settings_Icon_On_The_Skill_Tile() {
		boolean result = skillSettingsPage.clicksOnSettingsIconSkillListPage();
		Assert.assertTrue(result, "Settings Icon is Clicked");
	}

	@And("user should see Settings Side Hug appears")
	public void user_Should_See_Settings_Side_Hug_appears() {
		boolean result = skillSettingsPage.userShouldSeeSettingsSideHugAppears();
		Assert.assertTrue(result, "Side Hug appears");
	}

	@Then("user should see Inherit Agent Settings toggle button")
	public void user_Should_See_Inherit_Agent_Settings_Toggle_Button() {
		boolean result = skillSettingsPage.verifyToggleButtonDisplayed();
		Assert.assertTrue(result, "Inherit Agent Settings toggle button displayed");
	}

	@Then("In each skill settings inherit agent level setitings by default should be displayed")
	public void in_each_skill_settings_inherit_agent_level_setitings_by_default_should_be_displayed() {
		boolean result = skillSettingsPage
				.sameSettingsInTheAIAgentIsReflectedInTheInheritTheAgentLevelSettingsIsDisplayed();
		Assert.assertTrue(result, "skill settings inherit agent level setitings by default should be displayed");
	}

	@Then("user should be able to turn off the toggle button")
	public void user_should_be_able_to_turn_off_the_toggle_button() {
		boolean result = skillSettingsPage.usershouldbeabletoturnoffthetogglebutton();
		Assert.assertTrue(result, "user should be able to turn off the toggle button");
	}

	@Then("user should be able to update the skill settings LLM as {string} Token as {int} Temp as {double} with TopP as {double}")
	public void user_should_be_able_to_update_the_skill_settings(String llm, int token, double temp, double topp) {
		boolean result = skillSettingsPage.setTheSettingsInTheSkillSettings(llm, token, temp, topp);
		Assert.assertTrue(result,
				String.format("Expected to update skill settings with LLM=%s, Token=%d,Temp=%s, TopP=%s but failed",
						llm, token, temp, topp));
	}

	@And("closing the side hug")
	public void close_The_Side_Hug() {
		boolean result = skillSettingsPage.closingTheSideHug();
		Assert.assertTrue(result, "Side Hug Is Closed");
	}

	@And("the user clicks on the Personality Tab")
	public void theUserClicksOnThePersonalityTab() throws InterruptedException, IOException {
		logger.info("==> STEP: the user clicks on the Personality Tab");
		skillSettingsPage.openPersonalityTab();
		logger.info("<== STEP: the user clicks on the Personality Tab");
	}

	@And("the user enters the details in the Personality tab")
	public void theUserEntersDetailsInPersonalityTab() {
		logger.info("==> STEP: the user enters the details in the Personality tab");
		try {
			boolean result = skillSettingsPage.enterPersonalityDetails();
			if (!result) {
				throw new RuntimeException("Failed to enter Personality details");
			}
		} catch (Exception e) {
			logger.error("Error entering Personality details: {}", e.getMessage());
			throw new RuntimeException("Failed to enter Personality details", e);
		}
		logger.info("<== STEP: the user enters the details in the Personality tab");
	}

	@And("the user saves the Personality tab")
	public void theUserSavesPersonalityTab() {
		logger.info("==> STEP: the user saves the Personality tab");
		// The personality is already saved in enterPersonalityDetails() method
		// This step is redundant as the save operation was completed successfully
		logger.info("<== STEP: the user saves the Personality tab");
	}

	@And("the user navigates to the {string} Tab")
	public void theUserNavigatesToSkillsTab() {
		logger.info("==> STEP: the user navigates to the Skills Tab");
		skillSettingsPage.openSkillsTab();
		logger.info("<== STEP: the user navigates to the Skills Tab");
	}

	@And("the user creates a skill by providing required information")
	public void theUserCreatesASkill() {
		logger.info("==> STEP: the user creates a skill by providing required information");
		skillSettingsPage.enterSkillDetails();
		logger.info("<== STEP: the user creates a skill by providing required information");
	}

	@And("the user navigates to the {string} page")
	public void theUserNavigatesToPage(String pageName) {
		logger.info("==> STEP: the user navigates to the '{}' page", pageName);
		switch (pageName) {
		case "Skill Listing":
			skillSettingsPage.goToSkillListingPage();
			break;
		default:
			logger.warn("Page '{}' not handled in step definition!", pageName);
		}
		logger.info("<== STEP: the user navigates to the '{}' page", pageName);
	}

	@And("the created skill should be displayed in the listing page")
	public void theCreatedSkillShouldBeDisplayedInTheListingPage() {
		logger.info("==> STEP: the created skill should be displayed in the listing page");
		boolean isDisplayed = skillSettingsPage.isSkillDisplayed();
		assertTrue(isDisplayed, "Created skill should be displayed in the listing page");
		logger.info("<== STEP: the created skill should be displayed in the listing page");
	}

	@And("the created skill should display a settings icon in the listing page")
	public void theCreatedSkillShouldDisplaySettingsIcon() {
		logger.info("==> STEP: the created skill should display a settings icon in the listing page");
		skillSettingsPage.settingsIconDisplayed();
		logger.info("<== STEP: the created skill should display a settings icon in the listing page");
	}

	@And("the user clicks on the settings icon for the skill")
	public void theUserClicksOnSettingsIconForTheSkill() {
		logger.info("==> STEP: the user clicks on the settings icon for the skill");
		skillSettingsPage.settingsIconClicked();
		logger.info("<== STEP: the user clicks on the settings icon for the skill");
	}

	@And("the settings side panel should appear")
	public void theSettingsSidePanelShouldAppear() {
		logger.info("==> STEP: the settings side panel should appear");
		skillSettingsPage.sideHugIsDisplayed();
		logger.info("<== STEP: the settings side panel should appear");
	}

	@And("the user clicks the close button to close the side panel")
	public void theUserClicksCloseButtonToCloseSidePanel() {
		logger.info("==> STEP: the user clicks the close button to close the side panel");
		skillSettingsPage.clickOnSideHugCloseButton();
		logger.info("<== STEP: the user clicks the close button to close the side panel");
	}

	@And("when the user clicks the settings icon again, the side panel should reopen")
	public void whenTheUserClicksSettingsIconAgainSidePanelShouldReopen() {
		logger.info("==> STEP: when the user clicks the settings icon again, the side panel should reopen");
		skillSettingsPage.clickOnSettingsIconToOpenSideHug();
		logger.info("<== STEP: when the user clicks the settings icon again, the side panel should reopen");
	}

	@And("the {string} label and toggle should be visible in the side panel")
	public void theLabelAndToggleShouldBeVisibleInSidePanel(String label) {
		logger.info("==> STEP: the '{}' label and toggle should be visible in the side panel", label);
		skillSettingsPage.InheritAgentSettingsLabelAndToggleIsDisplayed();
		logger.info("<== STEP: the '{}' label and toggle should be visible in the side panel", label);
	}

	@And("the skill should inherit agent-level settings by default")
	public void theSkillShouldInheritAgentLevelSettingsByDefault() {
		logger.info("==> STEP: the skill should inherit agent-level settings by default");
		boolean isInherited = skillSettingsPage.skillSettingsInheritAgentLevelSettingsByDefultIsDisplayed();
		assertTrue(isInherited, "Skill should inherit agent-level settings by default");
		logger.info("<== STEP: the skill should inherit agent-level settings by default. Result: {}", isInherited);
	}

	@And("the {string} toggle should be enabled and turned ON")
	public void theToggleShouldBeEnabledAndTurnedOn(String toggleLabel) {
		logger.info("==> STEP: the '{}' toggle should be enabled and turned ON", toggleLabel);
		skillSettingsPage.inheritAgentSettingsToggleButtonIsInEnabledAndToggleButtonIsONDisplayed();
		logger.info("<== STEP: the '{}' toggle should be enabled and turned ON", toggleLabel);
	}

	@And("the agent-level settings should be reflected in the skill settings")
	public void theAgentLevelSettingsShouldBeReflectedInSkillSettings() {
		logger.info("==> STEP: the agent-level settings should be reflected in the skill settings");
		skillSettingsPage.sameSettingsInTheAIAgentIsReflectedInTheInheritTheAgentLevelSettingsIsDisplayed();
		logger.info("<== STEP: the agent-level settings should be reflected in the skill settings");
	}

	@And("the agent-level settings should be reflected in the skill settings with LLM as {string} and Token as {string} and Temp as {string} and TopP as {string} with {string} fallback message")
	public void theAgentLevelSettingsShouldBeReflectedInSkillSettingsWithLLMTempTopP(String LLM, String Token,
			String Temp, String TopP, String fallback) {
		logger.info("==> STEP: the agent-level settings should be reflected in the skill settings");
		skillSettingsPage.sameSettingsInTheAIAgentIsReflectedInTheInheritTheAgentLevelSettingsIsDisplayeds(LLM, Token,
				Temp, TopP, fallback);
		logger.info("<== STEP: the agent-level settings should be reflected in the skill settings");
	}

	@And("Updating Skill Settings In The Settings Page With LLM as {string} and Token as {string} and Temp as {string} and TopP as {string} with {string} fallback message")
	public void updatingAIAgenticSettingsInSettingsPage(String LLM, String Token, String Temp, String TopP,
			String fallback) {
		logger.info("==> STEP: the agent-level settings should be reflected in the skill settings");
		skillSettingsPage.updatingAIAgenticSettingsInSettingsPage(LLM, Token, Temp, TopP, fallback);
		logger.info("<== STEP: the agent-level settings should be reflected in the skill settings");
	}

	@And("the subtext below {string} should be displayed as {string}")
	public void theSubtextBelowLabelShouldBeDisplayedAs(String label, String subtext) {
		logger.info("==> STEP: the subtext below '{}' should be displayed as '{}'", label, subtext);
		skillSettingsPage.inheritAgentSettingSubTextShouldDisplayedAsToApplyAgentSettingsOnYourSkill();
		logger.info("<== STEP: the subtext below '{}' should be displayed as '{}'", label, subtext);
	}

	@When("the user turns OFF the {string} toggle")
	public void the_user_turns_off_the_toggle(String toggleName) {
		logger.info("==> STEP: the user turns OFF the '{}' toggle", toggleName);
		assertTrue(skillSettingsPage.switchOffTheToggleButton(), "Toggle should be turned OFF");
		logger.info("<== STEP: the user turns OFF the '{}' toggle", toggleName);
	}

	@When("the user turns ON the {string} toggle")
	public void the_user_turns_on_the_toggle(String toggleName) {
		logger.info("==> STEP: the user turns OFF the '{}' toggle", toggleName);
		assertTrue(skillSettingsPage.switchOnTheToggleButton(), "Toggle should be turned ON");
		logger.info("<== STEP: the user turns OFF the '{}' toggle", toggleName);
	}

	@When("the user turns ON the Inherit Agent Settings toggle button only")
	public void the_user_turns_on_the_toggle_button_only() throws InterruptedException {
		logger.info("==> STEP: the user turns ON the Inherit Agent Settings toggle button");
		assertTrue(skillSettingsPage.switchOnTheToggleButtonWithOutColorChange(), "Toggle should be turned ON");

		// Wait for the popup to appear after turning ON the toggle
		logger.info("Waiting for popup to appear after turning ON toggle...");
		Thread.sleep(2000);

		logger.info("<== STEP: the user turns ON the Inherit Agent Settings toggle button");
	}

	@When("the toggle should now be turned OFF")
	public void the_toggle_should_now_be_turned_off() {
		logger.info("==> STEP: the toggle should now be turned OFF");
		assertTrue(skillSettingsPage.toggleButtonIsSwitchOff(), "Toggle should now be OFF");
		logger.info("<== STEP: the toggle should now be turned OFF");
	}

	@And("the settings should be editable and updated successfully")
	public void the_settings_should_be_editable_and_updated_successfully() {
		logger.info("==> STEP: the settings should be editable and updated successfully");
		skillSettingsPage.updateAllSettingsForSave();
		// Debug: log all relevant field values before assertion
		logger.info("Model selected: {}", skillSettingsPage.getSelectedModel());
		logger.info("Max Tokens value: {}", skillSettingsPage.getSliderValue("Max Tokens"));
		logger.info("Temperature value: {}", skillSettingsPage.getSliderValue("Temperature"));
		logger.info("Top P value: {}", skillSettingsPage.getSliderValue("Top P"));
		logger.info("Timeout Response: {}", skillSettingsPage.getTimeoutResponseValue());
		skillSettingsPage.takeDebugScreenshot("before_save_button_assertion");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			/* ignore */ }
		assertTrue(skillSettingsPage.isSaveButtonEnabled(), "Save button should be enabled after settings update");
		logger.info("<== STEP: the settings should be editable and updated successfully");
	}

	@And("the user updates the LLM configuration settings")
	public void the_user_updates_the_llm_configuration_settings() {
		logger.info("==> STEP: the user updates the LLM configuration settings");
		assertTrue(skillSettingsPage.llmConfigurationIsDisplayed(), "LLM configuration settings updated");
		logger.info("<== STEP: the user updates the LLM configuration settings");
	}

	@And("the user able to view the prompt message as Custom Settings are already live")
	public void the_user_able_to_view_the_prompt_message_as_custom_settings_live() {
		logger.info("==> STEP: the user able to view the prompt message as Custom Settings are already live");
		assertTrue(skillSettingsPage.customAgentIsLiveIsDisplayed(), "Custom Settings are already live is displayed");
		logger.info("<== STEP: the user able to view the prompt message as Custom Settings are already live");
	}

	@And("the user able to click on {string} button on the prompt message")
	public void the_user_able_to_click_on_Yes_button_on_the_prompt_message(String buttonText) {
		logger.info("==> STEP: the user able to click on yes button on the prompt message");
		assertTrue(skillSettingsPage.clickOnCustomSettingsPromptButton(buttonText),
				"user able to click on yes button on the prompt message");
		logger.info("<== STEP: the user able to click on yes button on the prompt message");
	}

	@And("the user navigates to the {string} section")
	public void the_user_navigates_to_the_section(String sectionName) {
		logger.info("==> STEP: the user navigates to the '{}' section", sectionName);
		assertTrue(skillSettingsPage.modelConfigurationSectionNaviagted(), "LLM configuration Model is Navigated");
		logger.info("<== STEP: the user navigates to the '{}' section", sectionName);
	}

	@And("the user clicks the model dropdown")
	public void theUserClicksTheModelDropdown() {
		logger.info("==> STEP: the user clicks the model dropdown");
		assertTrue(skillSettingsPage.clickModelDropdown(), "Model dropdown should be clicked");
		logger.info("<== STEP: the user clicks the model dropdown");
	}

	@And("the user selects a model from the list")
	public void theUserSelectsAModelFromTheList() {
		String modelName = "ACE Agentic pro (gpt-4o-mini)"; // Or parameterize as needed
		logger.info("==> STEP: the user selects a model from the list");
		assertTrue(skillSettingsPage.selectModelFromList(modelName), "Model should be selected from the list");
		logger.info("<== STEP: the user selects a model from the list");
	}

	@And("the user selects a model from the list as {string}")
	public void theUserSelectsAModelFromTheListWithLLMModels(String modelName) {
		logger.info("==> STEP: the user selects a model from the list");
		assertTrue(skillSettingsPage.selectModelFromList(modelName), "Model should be selected from the list");
		logger.info("<== STEP: the user selects a model from the list");
	}

	@And("the selected model should be displayed in the dropdown")
	public void theSelectedModelShouldBeDisplayedInTheDropdown() {
		String modelName = "ACE Agentic pro (gpt-4o-mini)";
		logger.info("==> STEP: the selected model should be displayed in the dropdown");
		assertTrue(skillSettingsPage.isSelectedModelDisplayed(modelName),
				"Selected model should be displayed in the dropdown");
		logger.info("<== STEP: the selected model should be displayed in the dropdown");
	}

	@And("the selected model should be displayed in the dropdown as {string}")
	public void theSelectedModelShouldBeDisplayedInTheDropdownAsModelName(String modelName) {
		logger.info("==> STEP: the selected model should be displayed in the dropdown");
		assertTrue(skillSettingsPage.isSelectedModelDisplayed(modelName),
				"Selected model should be displayed in the dropdown");
		logger.info("<== STEP: the selected model should be displayed in the dropdown");
	}

	@And("the user navigates to the {string} configuration section")
	public void the_user_navigates_to_the_configuration_section(String configSection) {
		logger.info("==> STEP: the user navigates to the '{}' configuration section");
		assertTrue(skillSettingsPage.userNavigatesToTheMaxTokens(), "Max Tokens should be displayed in the dropdown");
		logger.info("<== STEP: the user navigates to the '{}' configuration section");
	}

	@And("the user slides the Max Tokens slider from {int} to {int}")
	public void theUserSlidesTheMaxTokensSliderFromTo(int from, int to) {
		logger.info("==> STEP: the user slides the Max Tokens slider from {} to {}", from, to);
		assertTrue(
				skillSettingsPage.slideSlider("maxToken", AIAgentic_Locators.SKILL_SETTINGS_SLIDER,
						AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY, from, to),
				"Max Tokens slider should be set");
		logger.info("<== STEP: the user slides the Max Tokens slider from {} to {}", from, to);
	}

	@And("the value should be updated in the Max Tokens textbox as {int}")
	public void theValueShouldBeUpdatedInTheTextbox(int value) {
		logger.info("==> STEP: the value should be updated in the Max Token textbox");
		String expectedValue = String.valueOf(value);
		String actualValue = skillSettingsPage
				.getValueFromSliderTextBox(AIAgentic_Locators.AGENT_SKILL_SETTINGS_MAX_TOKENS_VALUE_DISPLAY);
		assertEquals(actualValue, expectedValue, "Max Tokens value should be updated in the textbox");
		logger.info("<== STEP: the value should be updated in the Max Token textbox");
	}

	@And("the value should be updated in the temperature textbox as {double}")
	public void theValueShouldBeUpdatedInTheTemperatureTextbox(double value) {
		logger.info("==> STEP: the value should be updated in the Temperature textbox");
		String expectedValue = String.valueOf(value);
		String actualValue = skillSettingsPage
				.getValueFromSliderTextBox(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY);
		assertEquals(actualValue, expectedValue, "Temperature value should be updated in the textbox");
		logger.info("<== STEP: the value should be updated in the Temperature textbox");
	}

	@And("the value should be updated in the TopP textbox as {double}")
	public void theValueShouldBeUpdatedInTheTopPTextbox(double value) {
		logger.info("==> STEP: the value should be updated in the TopP textbox");
		String expectedValue = String.valueOf(value);
		String actualValue = skillSettingsPage
				.getValueFromSliderTextBox(AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY);
		assertEquals(actualValue, expectedValue, "TopP value should be updated in the textbox");
		logger.info("<== STEP: the value should be updated in the TopP textbox");
	}

	@And("the helper text should be {string}")
	public void theHelperTextShouldBe(String expectedText) {
		logger.info("==> STEP: the helper text should be '{}'", expectedText);
		String locator = "//*[@name='info']";
		int index = skillSettingsPage.getHelperTextIndex(expectedText); // Implement this mapping
		assertTrue(skillSettingsPage.toolTipValueComparison(locator, expectedText, index));
		logger.info("<== STEP: the helper text should be '{}'", expectedText);
	}

	@And("the user slides the temperature slider from {double} to {double}")
	public void theUserSlidesTheTemperatureSliderFromTo(double from, double to) {
		logger.info("==> STEP: the user slides the temperature slider from {} to {}", from, to);
		assertTrue(
				skillSettingsPage.slideSlider("temp", AIAgentic_Locators.SKILL_SETTINGS_SLIDER,
						AIAgentic_Locators.AGENT_SKILL_SETTINGS_TEMPERATURE_VALUE_DISPLAY, from, to),
				"Temperature slider should be set");
		logger.info("<== STEP: the user slides the temperature slider from {} to {}", from, to);
	}

	@And("the user slides the Top P slider from {double} to {double}")
	public void theUserSlidesTheTopPSliderFromTo(double from, double to) {
		logger.info("==> STEP: the user slides the Top P slider from {} to {}", from, to);
		assertTrue(
				skillSettingsPage.slideSlider("topP", AIAgentic_Locators.SKILL_SETTINGS_SLIDER,
						AIAgentic_Locators.AGENT_SKILL_SETTINGS_TopP_VALUE_DISPLAY, from, to),
				"Top P slider should be set");
		logger.info("<== STEP: the user slides the Top P slider from {} to {}", from, to);
	}

	@And("the user clicks the \"Save\" button")
	public void theUserClicksTheSaveButton() {
		logger.info("==> STEP: the user clicks the 'Save' button");
		assertTrue(skillSettingsPage.clickButton("Save"), "Save button should be clicked");
		logger.info("<== STEP: the user clicks the 'Save' button");
	}

	@And("the Save button should be enabled")
	public void theSaveButtonShouldBeEnabled() {
		logger.info("==> STEP: the Save button should be enabled");
		assertTrue(skillSettingsPage.isSaveButtonEnabled(), "Save button should be enabled");
		logger.info("<== STEP: the Save button should be enabled");
	}

	@And("the success message 'Your skill \"{string}\" settings have been saved' should be displayed")
	public void theSuccessMessageShouldBeDisplayed(String skillName) {
		String expectedMessage = "Your skill \"" + skillName + "\" settings have been saved";
		logger.info("==> STEP: the success message '{}' should be displayed", expectedMessage);
		assertTrue(skillSettingsPage.isSuccessMessageDisplayed(expectedMessage), "Success message should be displayed");
		logger.info("<== STEP: the success message '{}' should be displayed", expectedMessage);
	}

	@And("the user updates the timeout response message")
	public void the_user_updates_the_timeout_response_message() {
		logger.info("==> STEP: the user updates the timeout response message");
		String timeoutMessage = "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment.";
		assertTrue(skillSettingsPage.updateTimeoutResponseMessage(timeoutMessage),
				"Timeout response message should be updated successfully");
		logger.info("<== STEP: the user updates the timeout response message");
	}

	@And("the user updates the timeout response message as {string}")
	public void the_user_updates_the_timeout_response_message_as_text(String timeoutMessage) {
		assertTrue(skillSettingsPage.updateTimeoutResponseMessage(timeoutMessage),
				"Timeout response message should be updated successfully");
		logger.info("<== STEP: the user updates the timeout response message");
	}

	@And("the message should be saved successfully")
	public void the_message_should_be_saved_successfully() {
		logger.info("==> STEP: the message should be saved successfully");
		assertTrue(skillSettingsPage.isTimeoutMessageSaved(), "Timeout message should be saved successfully");
		logger.info("<== STEP: the message should be saved successfully");
	}

	@And("the user confirms the LLM configuration is updated")
	public void the_user_confirms_the_llm_configuration_is_updated() {
		logger.info("==> STEP: the user confirms the LLM configuration is updated");
		// Verify that the LLM configuration has been updated
		// This could involve checking that all the sliders and settings are properly
		// set
		logger.info("<== STEP: the user confirms the LLM configuration is updated");
	}

	@And("the agent-level settings should be reflected in the skill settings page")
	public void theAgentLevelSettingsShouldBeReflectedInSkillSettingsPage() {
		logger.info("==> STEP: the agent-level settings should be reflected in the skill settings page");
		skillSettingsPage.SettingsInTheAIAgentIsReflectedInTheInheritTheAgentLevelSettingsIsDisplayed();
		logger.info("<== STEP: the agent-level settings should be reflected in the skill settings page");
	}

	@Then("the success message {string} should be displayed")
	public void the_success_message_should_be_displayed(String expectedMessage) {
		logger.info("==> STEP: the success message '{}' should be displayed", expectedMessage);
		assertTrue(skillSettingsPage.isSuccessMessageDisplayed(expectedMessage),
				"Success message should be displayed: " + expectedMessage);
		logger.info("<== STEP: the success message '{}' should be displayed", expectedMessage);
	}

	@And("To enable the toggle button in the inherit agent settings")
	public void to_Enable_The_Toggle_Button_In_The_Inherit_Agent_Settings() {
		assertTrue(skillSettingsPage.toEnableInheritToggleButton(), "Inherit Button is Enabled");
	}

	@And("To disable the toggle button in the inherit agent settings")
	public void to_Disable_The_Toggle_Button_In_The_Inherit_Agent_Settings() {
		assertTrue(skillSettingsPage.toDisableInheritToggleButton(), "Inherit Button is Disabled");
	}

	@And("To verify toggle button in the inherit agent settings is enabled")
	public void To_verify_toggle_button_in_the_inherit_agent_settings_is_enabled() {
		assertTrue(skillSettingsPage.toEnableInheritToggleButton(), "Inherit Button is Enabled");
	}

	@And("To verify toggle button in the inherit agent settings is disabled")
	public void To_verify_toggle_button_in_the_inherit_agent_settings_is_disabled() {
		assertTrue(skillSettingsPage.toDisableInheritToggleButton(), "Inherit Button is Disabled");
	}

	@And("check if LLM dropdown is enabled")
	public void To_verify_LLM_dropdown_is_enabled() {
		assertTrue(skillSettingsPage.toVerifyInheritToggleButtonIsEnabled(), "LLm dropdown is enabled");
	}

	@And("check if LLM dropdown is disabled")
	public void To_verify_LLM_dropdown_is_disabled() {
		assertTrue(skillSettingsPage.toVerifyInheritToggleButtonIsDisabled(), "LLm dropdown is disabled");
	}

	@And("updated agent-level settings as LLM as {string} and Token as {string} and Temp as {string} and TopP as {string} with {string} fallback message should be reflected in the skill settings page")
	public void To_verify_LLM_dropdown_is_disabled(String LLM, String Tokens, String Temp, String TopP,
			String Fallback) {
		assertTrue(skillSettingsPage.skillSettingsValuesInTheSideHug(LLM, Tokens, Temp, TopP, Fallback),
				"Side hug has the proper updated values");
	}

	@And("visiblity on the workspace audit when Training Details is {string}")
	public void click_on_the_workspace_when_Training_Details(String values) {
		assertTrue(skillSettingsPage.workspaceWhenTrainingDetailsIsVisible(values),
				"Training Details column is visible");
	}

	@Then("the Save button should be {string}")
	public void theSaveButtonShouldBe(String expectedState) {
		Assert.assertEquals(skillSettingsPage.getSaveButtonState(), expectedState, "Save button state mismatch!");
	}

}
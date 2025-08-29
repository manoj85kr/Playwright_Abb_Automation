package com.automation.stepdefs;

import com.automation.pages.LoginPage;
import com.automation.pages.MergeSettingsPage;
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

public class MergeSettingSteps {
	private static final Logger logger = LoggerFactory.getLogger(MergeSettingSteps.class);
//  private final LoginPage loginPage;
//	private final GenericWorkspacePage workspacePage;
//	private final SkillSettingsPage skillSettingsPage;
	private final MergeSettingsPage mergeSettingsPage;

	public MergeSettingSteps(TestContext context) {
		Page page = context.getPage();
//		this.loginPage = new LoginPage(page);
//		this.workspacePage = new GenericWorkspacePage(page, context);
//		this.skillSettingsPage = new SkillSettingsPage(page, context);
		this.mergeSettingsPage = new MergeSettingsPage(page, context);
	}

	@And("user to enter the settings description as {string}")
	public void user_To_Enter_The_Settings_Description(String description) {
		boolean result = mergeSettingsPage.workspaceSettingsDescription(description);
		Assert.assertTrue(result, "Settings description is entered");
	}

	@And("user to enter the agent settings LLM dropdown as {string}")
	public void user_To_Enter_The_Agent_Settings_LLM_DropDown(String llm) {
		boolean result = mergeSettingsPage.agentSettingsLLMDropDownValues(llm);
		Assert.assertTrue(result, "LLM settings values is updated");
	}

	@And("user to enter the workspace settings LLM dropdown as {string}")
	public void user_To_Enter_The_Workspace_Settings_LLM_DropDown(String llm) {
		boolean result = mergeSettingsPage.workspaceSettingsLLMDropDownValues(llm);
		Assert.assertTrue(result, "LLM workspace settings values is updated");
	}

	@And("Updating Settings In The Settings Page With LLM as {string} and Token as {string} and Temp as {string} and TopP as {string} with {string} fallback message")
	public void user_update_the_information_in_the_agentic_settings(String llm, String token, String temp, String topp,
			String fallback) {
		boolean result = mergeSettingsPage.updatingAIAgenticSettingsInSettingsPage(llm, token, temp, topp, fallback);
		Assert.assertTrue(result, "agentic settings is updated");
	}

	@And("llm model settings values are not updated with {string}")
	public void default_values_are_not_same(String llm) {
		boolean status = false;
		String result = mergeSettingsPage.agentSettingsLLMDropDownValues();
		if (!result.equalsIgnoreCase(llm)) {
			status = true;
		}
		Assert.assertTrue(status, "agentic settings is not updated");
	}

	@And("text {string} is not visible")
	public void text_is_not_visible(String text) {
		boolean result = mergeSettingsPage.textShouldNotBeDisplayed(text);
		Assert.assertTrue(result, "text should not be visible");
	}

	@And("verify {string} button is not visible")
	public void button_is_not_visible(String text) {
		boolean result = mergeSettingsPage.exactValueOfButtonIsNotVisible(text);
		Assert.assertTrue(result, "button is not be visible");
	}
	
	@And("on Hovering the {string}")
	public void on_hovering_the_text(String text) {
		boolean result = mergeSettingsPage.hoverAddSkillAndVerifyTooltip(text);
		Assert.assertTrue(result, "hovering is success");
	}
	
	
	

}

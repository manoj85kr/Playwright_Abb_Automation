package com.automation.stepdefs;

import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.config.Configuration;
import com.automation.locators.AIAgentic_Locators;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.genericWorkspaceCreationLogicPage;
import com.automation.utils.TabNavigationHelper;
import com.automation.pages.AIAgenticPage;
import com.automation.pages.AIAgentsPage;
import com.automation.pages.CreateIntentPagePlaywright;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;

/**
 * Step definitions for AI Agent functionality
 */
public class AIAgenticSteps {

	private static final Logger logger = LoggerFactory.getLogger(AIAgenticSteps.class);

	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final CreateIntentPagePlaywright intentPage;
	private final TestContext testContext;
	private final TabNavigationHelper tabNavigationHelper;
	private final genericWorkspaceCreationLogicPage genericWorkspacePageCreationLogicPage;
	private final AIAgenticPage agenticPage;
	private Scenario scenario;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public AIAgenticSteps(TestContext testContext) {
		this.testContext = testContext;
		this.loginPage = new LoginPage(testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
		this.intentPage = new CreateIntentPagePlaywright(testContext.getPage());
		this.tabNavigationHelper = new TabNavigationHelper(testContext.getPage());
		this.genericWorkspacePageCreationLogicPage = new genericWorkspaceCreationLogicPage(testContext.getPage(),
				testContext);
		this.agenticPage = new AIAgenticPage(testContext.getPage(), testContext);
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@And("I click on the {string} button")
	public void user_Clicks_On_The_Get_Started_Button(String btnName) {
		boolean result = genericWorkspacePageCreationLogicPage.clickOnGetStartedButton(btnName);
		Assert.assertTrue(result, "Tab is selected");
	}

	@Given("I am on the {string} section")
	public void user_navigates_to_the_AI_Agents_sub_tab(String subTabName) {
		boolean result = agenticPage.clicksOnTheAiAgentSubTab(subTabName);
		Assert.assertTrue(result, "" + subTabName + " is selected");
	}

	@When("I enter {string} in the {string} Field")
	public void user_enters_text_in_the_agent_Name_Field(String agentName, String field) {
		boolean result = agenticPage.enterTextInTheAgentNameField(agentName, field);
		Assert.assertTrue(result, "" + agentName + " is entered");
	}

//	@When("I enter {string} in the {string} field")
//	public void user_enters_text_in_any_field(String text, String fieldName) {
//		boolean result = agenticPage.enterTextInAnyField(text, fieldName);
//		Assert.assertTrue(result, "" + text + " is entered in " + fieldName);
//	}

	@Then("it should show error message as {string}")
	public void user_able_to_view_error_message(String errorvalidation) {
		String result = agenticPage.showErrorMessageAs(errorvalidation);
		System.err.println("Expected Error message as :" + errorvalidation);
		System.err.println("Actual Error message as :" + result);

		// Comprehensive character normalization for comparison
		String normalizedExpected = normalizeText(errorvalidation);
		String normalizedActual = result != null ? normalizeText(result) : null;

		// Compare normalized strings
		Assert.assertEquals(normalizedActual, normalizedExpected, "Error message validation failed");
	}

	/**
	 * Normalizes text by replacing various Unicode characters with standard ASCII
	 * equivalents Handles apostrophes, quotes, and other common encoding variations
	 */
	private String normalizeText(String text) {
		if (text == null)
			return null;

		return text
				// Normalize apostrophes - handle all possible variations
				.replace("'", "'") // curly apostrophe to straight
				.replace("'", "'") // smart apostrophe to straight
				.replace("'", "'") // other apostrophe variants
				.replace("\u2018", "'") // smart quote to apostrophe
				.replace("\u2019", "'") // smart quote to apostrophe
				// Normalize quotes
				.replace("\u201C", "\"") // curly quotes to straight
				.replace("\u201D", "\"") // curly quotes to straight
				.replace("\u2018", "\"") // smart quotes to straight
				.replace("\u2019", "\"") // smart quotes to straight
				// Normalize dashes
				.replace("\u2013", "-") // en dash to hyphen
				.replace("\u2014", "-") // em dash to hyphen
				// Remove extra whitespace
				.trim();
	}

	@Then("it should accept the character with Agent name Field")
	public void user_able_to_accept_the_character_with_agent_name_field() {
		boolean result = agenticPage.areAgentNameErrorsNotVisible();
		Assert.assertTrue(result, "Error message is displayed");
	}
	
	@Then("it should accept the character with Greeting Message Field")
	public void user_able_to_accept_the_character_with_greeting_message_field() {
		boolean result = agenticPage.areGreetingMessageErrorsNotVisible();
		Assert.assertTrue(result, "Error message is displayed");
	}
	

	@And("I am on the {string} sub tab")
	public void user_Navigates_To_The_AI_Sub_tab(String tab) {
		boolean result = agenticPage.clickAISubTabByName(tab);
		Assert.assertTrue(result, "Tab is selected");
	}

	@When("I locate the {string} options")
	public void user_able_to_view_dropdown(String dropdown) {
		boolean result = agenticPage.userAbleToViewTheDropDown(dropdown);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@Then("dropdown should display {string} as {string}")
	public void user_able_to_view_the_dropdown_values(String values, String val) {
		boolean result = agenticPage.userAbleToViewTheDropDownvalues(values, val);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@Then("dropdown should display as {string}")
	public void user_able_to_view_the_use_emoticons(String values) {
		boolean result = agenticPage.userAbleToViewTheDropDownvalues(values);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@Then("dropdown should display {string} as {string} subtext")
	public void user_able_to_view_the_behavior_dropdown_values_subtext(String values, String val) {
		boolean result = agenticPage.userAbleToViewTheDropDownSubValues(values, val);
		Assert.assertTrue(result, "Dropdown is visible");
	}

	@And("I click on the back button")
	public void user_click_on_back_button_from_preview_page() {
		boolean result = agenticPage.clicksOnTheBackButtonPreviewPage();
		Assert.assertTrue(result, "Preview button is selected");
	}

}
package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.pages.CreateIntentPagePlaywright;
import com.automation.pages.TestContext;
import com.microsoft.playwright.Page;
import com.automation.values.Console_Intent_Entities_Config_Values;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class IntentSteps {

	private final Page page;
	private final CreateIntentPagePlaywright intentPage;
	private Scenario scenario;
	private final TestContext testContext;

	/**
	 * Constructor for dependency injection.
	 * PicoContainer will inject the TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public IntentSteps(TestContext testContext) {
		this.testContext = testContext;
		this.page = testContext.getPage();
		this.intentPage = new CreateIntentPagePlaywright(page);
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@When("the user navigates to the Intent tab")
	public void the_user_navigates_to_the_Intent_tab() throws Exception {
		boolean result = intentPage.navigateToIntentTab();
		Assert.assertTrue(result, "Failed to navigate to Intent tab");
	}

	@When("the user clicks on Create Intent button")
	public void the_user_clicks_on_Create_Intent_button() throws Exception {
		boolean result = intentPage.clickCreateIntentButton();
		Assert.assertTrue(result, "Failed to click Create Intent button");
	}

	@When("the user fills the intent form with name {string} and description {string}")
	public void the_user_fills_the_intent_form_with_name_and_description(String intentName, String intentDescription) throws Exception {
		boolean result = intentPage.fillIntentForm(intentName, intentDescription);
		Assert.assertTrue(result, "Failed to fill intent form");
	}

	@When("the user generates utterances for the intent")
	public void the_user_generates_utterances_for_the_intent() throws Exception {
		boolean result = intentPage.generateUtterances();
		Assert.assertTrue(result, "Failed to generate utterances");
	}

	@When("the user adds manual utterances {string}")
	public void the_user_adds_manual_utterances(String utterances) throws Exception {
		boolean result = intentPage.addManualUtterances(utterances);
		Assert.assertTrue(result, "Failed to add manual utterances");
	}

	@When("the user saves and trains the intent")
	public void the_user_saves_and_trains_the_intent() throws Exception {
		boolean result = intentPage.saveAndTrainIntent();
		Assert.assertTrue(result, "Failed to save and train intent");
	}

	@Then("the intent should be created successfully")
	public void the_intent_should_be_created_successfully() throws Exception {
		boolean result = intentPage.verifyIntentCreated();
		Assert.assertTrue(result, "Intent was not created successfully");
	}

	@And("the user skips to the next step")
	public void the_user_skips_to_the_next_step() throws Exception {
		boolean result = intentPage.skipToNextStep();
		Assert.assertTrue(result, "Failed to skip to next step");
	}

	@When("the user creates an intent with default values")
	public void the_user_creates_an_intent_with_default_values() throws Exception {
		boolean result = intentPage.createIntentWithManualUtterances(
			Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
			Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription,
			Console_Intent_Entities_Config_Values.OrderFood_Utterances
		);
		Assert.assertTrue(result, "Failed to create intent with default values");
	}

	@When("the user edits the intent {string} with new description {string}")
	public void the_user_edits_the_intent_with_new_description(String intentName, String newDescription) throws Exception {
		boolean result = intentPage.editIntent(intentName, newDescription);
		Assert.assertTrue(result, "Failed to edit intent");
	}

	@Then("the intent page should be validated")
	public void the_intent_page_should_be_validated() throws Exception {
		boolean result = intentPage.validateIntentPage();
		Assert.assertTrue(result, "Intent page validation failed");
	}

	@Then("the workspace should be ready")
	public void the_workspace_should_be_ready() throws Exception {
		boolean result = intentPage.waitForWorkspaceReady();
		Assert.assertTrue(result, "Workspace did not become ready");
	}

	@Then("the number of generated utterances should be {int}")
	public void the_number_of_generated_utterances_should_be(int expectedCount) throws Exception {
		int actualCount = intentPage.getGeneratedUtterancesCount();
		Assert.assertEquals(actualCount, expectedCount, "Generated utterances count mismatch");
	}
} 
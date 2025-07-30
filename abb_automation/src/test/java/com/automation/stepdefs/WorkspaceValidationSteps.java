package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.config.Configuration;
import com.automation.locators.Teach_Screen_Locators;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.CreateIntentPagePlaywright;
import com.automation.pages.GenericValidationPage;
import com.automation.utils.TabNavigationHelper;
import com.automation.values.Console_Intent_Entities_Config_Values;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Step definitions for workspace creation functionality
 */
public class WorkspaceValidationSteps {

	private final LoginPage loginPage;
	private final GenericValidationPage workspacevalidationPage;
	private final CreateIntentPagePlaywright intentPage;
	private final TestContext testContext;
	private final TabNavigationHelper tabNavigationHelper;
	private Scenario scenario;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public WorkspaceValidationSteps(TestContext testContext) {
		this.testContext = testContext;
		this.loginPage = new LoginPage(testContext.getPage());
		this.workspacevalidationPage = new GenericValidationPage(testContext.getPage());
		this.intentPage = new CreateIntentPagePlaywright(testContext.getPage());
		this.tabNavigationHelper = new TabNavigationHelper(testContext.getPage());
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}
//    And the user observes"Content Missing in Content section" in the"Warnings"
//	tab 
//	Andthe user observes"Instructions for answers  missing in Settings section"
//	in the"Warnings"
//	tab And
//	And the
//	user observes"Manual Utterance not added for intent"
//	in the"Recommendation"tab And

	@And("the user naviagtes to the workspace validation icon by clicking on it")
	public void the_user_navigates_to_workspace_validation_icon_by_clicking_on_it() throws Exception {
		boolean result = workspacevalidationPage.validationIconIsClicked();
		Assert.assertTrue(result, "Failed to navigate to workspace validation icon");
	}

	@And("the user observes the Warnings and Recommendation tabs")
	public void the_user_observes_warnings_and_recommendation_tabs() throws Exception {
		boolean result = workspacevalidationPage.validationOfWarningRecommendationTab();
		Assert.assertTrue(result, "Failed to observe warnings and recommendation tabs");
	}

	@And("the user observes {string} in the {string} tab")
	public void the_user_observes_intent_entity_mapping_missing(String Inst, String tab) throws Exception {
		boolean result = workspacevalidationPage.validateMissingValidationIntheTabs(Inst, tab);
		Assert.assertTrue(result, "Failed to observe intent-entity mapping missing");
	}

	@And("the user navigate to the {string} tabs by clicking on it")
	public void the_user_navigates_to_validation_tabs(String tab) throws Exception {
		boolean result = workspacevalidationPage.validationTabsIsClicked(tab);
		Assert.assertTrue(result, "Failed to navigate to recommendation tabs");
	}

	@And("the user close the workspace validation popup by click on the close button")
	public void the_user_closes_workspace_validation_popup() throws Exception {
		boolean result = workspacevalidationPage.validationPopupCloseIconIsClicked();
		Assert.assertTrue(result, "Failed to close workspace validation popup");
	}
}
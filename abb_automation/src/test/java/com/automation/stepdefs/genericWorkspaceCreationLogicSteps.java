package com.automation.stepdefs;

import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.automation.config.Configuration;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.pages.CreateIntentPagePlaywright;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.genericWorkspaceCreationLogicPage;
import com.automation.utils.TabNavigationHelper;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class genericWorkspaceCreationLogicSteps {

	private static final Logger logger = LoggerFactory.getLogger(genericWorkspaceCreationLogicSteps.class);
	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final CreateIntentPagePlaywright intentPage;
	private final TestContext testContext;
	private final TabNavigationHelper tabNavigationHelper;
	private Scenario scenario;
	private final genericWorkspaceCreationLogicPage genericWorkspacePageCreationLogicPage;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public genericWorkspaceCreationLogicSteps(TestContext testContext) {
		// Use singleton TestContext to ensure data consistency
		this.testContext = testContext != null ? testContext : TestContext.getCurrentInstance();
		logger.info("genericWorkspaceCreationLogicSteps initialized with TestContext for thread: {}",
				Thread.currentThread().getId());

		this.loginPage = new LoginPage(this.testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(this.testContext.getPage(), this.testContext);
		this.intentPage = new CreateIntentPagePlaywright(this.testContext.getPage());
		this.tabNavigationHelper = new TabNavigationHelper(this.testContext.getPage());
		this.genericWorkspacePageCreationLogicPage = new genericWorkspaceCreationLogicPage(this.testContext.getPage(),
				this.testContext);
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@Given("the user is logged into the application")
	public void the_user_is_logged_into_the_application() throws Exception {
		loginPage.navigateToLoginPage();
		loginPage.login(Configuration.getInstance().getProperty("userName"),
				Configuration.getInstance().getProperty("passWord"));
	}

	@Given("the user is logged into the application and project as {string}")
	public void the_user_is_logged_into_the_application_and_project(String project) throws Exception {
		loginPage.navigateToLoginPage();
		loginPage.loginMod(Configuration.getInstance().getProperty("userName"),
				Configuration.getInstance().getProperty("passWord"), project);
	}

	@When("the user clicks on the create workspace button")
	public void the_user_clicks_on_the_create_workspace_button() throws Exception {
		boolean result = genericWorkspacePageCreationLogicPage.clicksOnTheCreateWorkspaceButton();
		Assert.assertTrue(result, "Failed to click Create Workspace button");
	}

	@When("the user creates a generic workspace")
	public void the_user_creates_a_workspace() throws Exception {
		boolean result = genericWorkspacePageCreationLogicPage.userCreatesGenericTemplate();
		Assert.assertTrue(result, "Failed to create workspace");
	}

	@When("the user creates a generic workspace name as {string}")
	public void the_user_creates_a_workspace(String name) throws Exception {
		boolean result = genericWorkspacePageCreationLogicPage.userCreatesGenericTemplate(name);
		Assert.assertTrue(result, "Failed to create workspace");
	}

	@When("the user navigates to content tab and creates category {string}")
	public void the_user_navigates_to_content_tab_and_creates_category(String categoryName) throws Exception {
		boolean result = genericWorkspacePageCreationLogicPage.workspaceContentNavigationCreation(categoryName);
		Assert.assertTrue(result, "Failed to navigate to content tab or create category");
	}

	@When("the user adds a link to the workspace with {string} depth")
	public void the_user_adds_a_link_to_the_workspace(String depth) throws Exception {
		boolean result = genericWorkspacePageCreationLogicPage.theUserAddsLinkToTheWorkspace(depth);
		Assert.assertTrue(result, "Failed to add link to workspace");
	}

	@Then("the workspace status should be {string}")
	public void the_workspace_status_should_be(String expectedStatus) throws Exception {
		boolean result = genericWorkspacePageCreationLogicPage.isWorkspaceStatusReady();
		Assert.assertTrue(result, "Workspace status did not become Ready");
	}

	@And("I am on the {string} tab")
	public void user_Navigates_To_The_Specific_tab(String tab) {
		boolean result = genericWorkspacePageCreationLogicPage.clickTabByName(tab);
		Assert.assertTrue(result, "Tab is selected");
	}

	@Then("confirmation popup should be displayed")
	public void user_views_the_confirmation_popup_is_displayed() {
		boolean result = genericWorkspacePageCreationLogicPage.confirmationPopupIsDisplayed();
		Assert.assertTrue(result, "Tab is selected");
	}

	@And("Navigate to AI Admin Screen")
	public void navigate_To_AI_Admin_Screen() {
		boolean result = genericWorkspacePageCreationLogicPage.navigateToAdmin();
		Assert.assertTrue(result, "Tab is selected");
	}

	@And("Navigate to Settings subtabs of {string}")
	public void navigate_To_Settings_Sub_tab(String name) {
		boolean result = genericWorkspacePageCreationLogicPage.settingsSubTab(name);
		Assert.assertTrue(result, "Settings Sub tab is Clicked");
	}

	@And("Navigate to Workspace Audit page")
	public void navigate_To_Workspace_Audit_Page() {
		boolean result = genericWorkspacePageCreationLogicPage.navigateToAuditWorkspace();
		Assert.assertTrue(result, "Settings Sub tab is Clicked");
	}

	@And("UnSaved confirmation Popup close button")
	public void UnSaved_Confirmation_PopUp_Close_Button() {
		boolean result = genericWorkspacePageCreationLogicPage.UnSavedConfirmationPopUpCloseButton();
		Assert.assertTrue(result, "UnSaved Confirmation Popup Close Button is Clicked");
	}

	@And("user able to change the project as {string}")
	public void user_able_to_change_the_project(String project) {
		boolean result = genericWorkspacePageCreationLogicPage.projectSelection(project);
		Assert.assertTrue(result, "user able to change the project");
	}

	@And("user able to click on the Bot Studio menu")
	public void user_able_to_click_on_the_bot_studio() {
		boolean result = genericWorkspacePageCreationLogicPage.clickOnTheBotStudioMenu();
		Assert.assertTrue(result, "user able to select the bot studio");
	}

	@And("user able to click on the AI Admin menu")
	public void user_able_to_click_on_the_AI_Admin_Menu() {
		boolean result = genericWorkspacePageCreationLogicPage.clickOnTheAIAdminMenu();
	}

}

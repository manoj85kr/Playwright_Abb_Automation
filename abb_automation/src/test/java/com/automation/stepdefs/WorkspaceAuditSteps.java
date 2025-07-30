package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.config.Configuration;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.CreateIntentPagePlaywright;
import com.automation.pages.WorkspaceAuditPage;
import com.automation.utils.TabNavigationHelper;
import com.automation.values.Console_Intent_Entities_Config_Values;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Step definitions for workspace audit functionality
 */
public class WorkspaceAuditSteps {

	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final CreateIntentPagePlaywright intentPage;
	private final WorkspaceAuditPage workspaceAuditPage;
	private final TestContext testContext;
	private final TabNavigationHelper tabNavigationHelper;
	private Scenario scenario;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public WorkspaceAuditSteps(TestContext testContext) {
		this.testContext = testContext;
		this.loginPage = new LoginPage(testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
		this.intentPage = new CreateIntentPagePlaywright(testContext.getPage());
		this.workspaceAuditPage = new WorkspaceAuditPage(testContext.getPage(), testContext);
		this.tabNavigationHelper = new TabNavigationHelper(testContext.getPage());
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@And("the user naviagtes to the workspace audit icon by clicking on it")
	public void the_user_navigates_to_the_workspace_audit_icon_by_clicking_on_it() throws Exception {
		boolean result = workspaceAuditPage.clickWorkspaceAuditIcon();
		Assert.assertTrue(result, "Failed to navigate to workspace audit icon");
	}

	@And("the user observes the workspace audit tab")
	public void the_user_observes_the_workspace_audit_tab() throws Exception {
		boolean result = workspaceAuditPage.observeWorkspaceAuditTab();
		Assert.assertTrue(result, "Failed to observe workspace audit tab");
	}

	@And("the user observes workspace name in the workspace audit tab")
	public void the_user_observes_workspace_name_in_the_workspace_audit_tab() throws Exception {
		boolean result = workspaceAuditPage.observeWorkspaceNameInAuditTab();
		Assert.assertTrue(result, "Failed to observe workspace name in audit tab");
	}

	@And("the user clicks on workspace name in the workspace audit tab")
	public void the_user_clicks_on_workspace_name_in_the_workspace_audit_tab() throws Exception {
		boolean result = workspaceAuditPage.clickOnWorkspaceNameInAuditTab();
		Assert.assertTrue(result, "Failed to click on workspace name in audit tab");
	}

	@And("the user observes side hug is opened")
	public void the_user_observes_side_hug_is_opened() throws Exception {
		boolean result = workspaceAuditPage.observeSideHugOpened();
		Assert.assertTrue(result, "Failed to observe side hug opened");
	}

	@Then("the module name should be {string}")
	public void the_module_name_should_be(String expectedModuleName) throws Exception {
		boolean result = workspaceAuditPage.verifyModuleName(expectedModuleName);
		Assert.assertTrue(result, "Module name is not " + expectedModuleName);
	}

	@And("the training details should be {string}")
	public void the_training_details_should_be(String expectedTrainingDetails) throws Exception {
		boolean result = workspaceAuditPage.verifyTrainingDetails(expectedTrainingDetails);
		Assert.assertTrue(result, "Training details are not " + expectedTrainingDetails);
	}

	@And("the training status should be {string}")
	public void the_training_status_should_be(String expectedTrainingStatus) throws Exception {
		boolean result = workspaceAuditPage.verifyTrainingStatus(expectedTrainingStatus);
		Assert.assertTrue(result, "Training status is not " + expectedTrainingStatus);
	}

	@And("the user close the workspace audit sidehug")
	public void the_user_close_the_workspace_audit_sidehug() throws Exception {
		boolean result = workspaceAuditPage.closeWorkspaceAuditSideHug();
		Assert.assertTrue(result, "Failed to close workspace audit sidehug");
	}
}
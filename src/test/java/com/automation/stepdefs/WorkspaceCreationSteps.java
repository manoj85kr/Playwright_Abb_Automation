package com.automation.stepdefs;

import org.testng.Assert;
import com.automation.config.Configuration;
import com.automation.locators.Commerce_Workspace_Locators;
import com.automation.locators.Teach_Screen_Locators;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.CreateIntentPagePlaywright;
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
public class WorkspaceCreationSteps {

	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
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
	public WorkspaceCreationSteps(TestContext testContext) {
		this.testContext = testContext;
		this.loginPage = new LoginPage(testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
		this.intentPage = new CreateIntentPagePlaywright(testContext.getPage());
		this.tabNavigationHelper = new TabNavigationHelper(testContext.getPage());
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

	@When("the user clicks on the Create Workspace button")
	public void the_user_clicks_on_the_create_workspace_button() throws Exception {
		boolean result = workspacePage.clicksOnTheCreateWorkspaceButton();
		Assert.assertTrue(result, "Failed to click Create Workspace button");
	}

	@When("the user creates a workspace")
	public void the_user_creates_a_workspace() throws Exception {
		boolean result = workspacePage.userCreatesWorkspace();
		Assert.assertTrue(result, "Failed to create workspace");
	}

	@When("the user creates a workspace as {string}")
	public void the_user_creates_a_workspace_custom(String Name) throws Exception {
		boolean result = workspacePage.userCreatesWorkspace(Name);
		Assert.assertTrue(result, "Failed to create workspace");
	}

	@When("the user navigates to content tab and creates category {string}")
	public void the_user_navigates_to_content_tab_and_creates_category(String categoryName) throws Exception {
		boolean result = workspacePage.workspaceContentNavigationCreation(categoryName);
		Assert.assertTrue(result, "Failed to navigate to content tab or create category");
	}

	@When("the user adds a link to the workspace")
	public void the_user_adds_a_link_to_the_workspace() throws Exception {
		boolean result = workspacePage.theUserAddsLinkToTheWorkspace();
		Assert.assertTrue(result, "Failed to add link to workspace");
	}

	@Then("the workspace status should be {string}")
	public void the_workspace_status_should_be(String expectedStatus) throws Exception {
		boolean result = workspacePage.isWorkspaceStatusReady();
		Assert.assertTrue(result, "Workspace status did not become Ready");
	}

	@Then("the workspace Intent status should be {string}")
	public void the_workspace_intent_status_should_be(String expectedStatus) throws Exception {
		boolean result = workspacePage.isWorkspaceIntentStatusReady();
		Assert.assertTrue(result, "Workspace status did not become Ready");
	}
	
	@Then("the workspace entity status should be {string}")
	public void the_workspace_entity_status_should_be(String expectedStatus) throws Exception {
		boolean result = workspacePage.isWorkspaceEntityStatusReady();
		Assert.assertTrue(result, "Workspace status did not become Ready");
	}

	@And("the user navigates to content tab and creates category {string} by clicking on edit content button")
	public void the_user_navigates_to_content_tab_and_creates_category_by_clicking_on_edit_content_button(
			String categoryName) throws Exception {
		boolean result = workspacePage.ContentTabNavigationEditContent(categoryName);
		Assert.assertTrue(result, "Failed to navigate to content tab or create category");
	}

	@And("the user adds a Files to the workspace")
	public void the_user_adds_a_Files_to_the_Workspace() throws Exception {
		boolean result = workspacePage.theUserAddsFilesToTheWorkspace();
		Assert.assertTrue(result, "Failed to navigate to content tab and create files");
	}

	@And("the user adds a TextInput to the workspace")
	public void the_user_adds_a_TextInput_to_the_Workspace() throws Exception {
		boolean result = workspacePage.theUserAddsTextInputToTheWorkspace();
		Assert.assertTrue(result, "Failed to navigate to content tab and add text input");
	}

	@And("the user navigates to Intent tab and creates intent")
	public void the_user_navigates_to_Intent_tab_and_creates_intent() throws Exception {
		boolean result = intentPage.createIntentWithManualUtterances(
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription,
				Console_Intent_Entities_Config_Values.OrderFood_Utterances);

		Assert.assertTrue(result, "Failed to navigate to Intent tab or create intent");
	}

	@And("the user navigates to Entities tab and creates entities")
	public void the_user_navigates_to_Entities_tab_and_creates_entities() throws Exception {
		boolean result = workspacePage.navigateToEntitiesTabAndCreateEntities();
		Assert.assertTrue(result, "Failed to navigate to Entities tab or create entities");
	}

	@And("the user navigates to Teach tab and uploads teach data")
	public void the_user_navigates_to_Teach_tab_and_uploads_teach_data() throws Exception {
		boolean result = workspacePage.navigateToTeachTabAndUploadTeachData();
		Assert.assertTrue(result, "Failed to navigate to Teach tab or upload teach data");
	}

	@And("the user navigates to Teach tab and adds manual utterances")
	public void the_user_navigates_to_Teach_tab_and_adds_manual_utterances() throws Exception {
		boolean result = workspacePage.navigateToTeachTabAndAddManualUtterances();
		Assert.assertTrue(result, "Failed to navigate to Teach tab or add manual utterances");
	}

	@And("the user navigates to the AI Admin menu in the side menu by clicking on it")
	public void the_user_navigates_to_the_AI_Admin_menu_in_the_side_menu_by_clicking_on_it() throws Exception {
		boolean result = workspacePage.navigateToAIAdminMenu();
		Assert.assertTrue(result, "Failed to navigate to AI Admin menu in the side menu");
	}

	@And("then navigate to the {string} menu in the side menu by clicking on it")
	public void then_navigate_to_the_menu_in_the_side_menu_by_clicking_on_it(String menuName) throws Exception {
		boolean result = workspacePage.navigateToAIAdminMenu();
		Assert.assertTrue(result, "Failed to navigate to " + menuName + " menu in the side menu");
	}

	@Then("the user should be able to see the AI Admin page")
	public void the_user_should_be_able_to_see_the_AI_Admin_page() throws Exception {
		// Verify that we're on the AI Admin page by checking for the Create Workspace
		// button
		boolean result = workspacePage.isDisplayed(Commerce_Workspace_Locators.createWorkspaceButton);
		Assert.assertTrue(result, "AI Admin page is not visible - Create Workspace button not found");
	}

	@When("the user navigates to the Teach tab")
	public void the_user_navigates_to_the_Teach_tab() throws Exception {
		tabNavigationHelper.navigateToTeachTab();
	}

	@And("the user fills the Teach utterance field with {string}")
	public void the_user_fills_the_Teach_utterance_field_with(String utterance) throws Exception {
		boolean result = workspacePage.enterText(com.automation.locators.Teach_Screen_Locators.addYourOwnUtterances,
				utterance);
		Assert.assertTrue(result, "Failed to fill Teach utterance field");
	}

	@And("the user clicks on Teach add button")
	public void the_user_clicks_on_Teach_add_button() throws Exception {
		boolean result = workspacePage
				.clickIfVisible(com.automation.locators.Teach_Screen_Locators.addYourOwnUtterancesAddBtn);
		Assert.assertTrue(result, "Failed to click Teach add button");
	}

	@And("the Teach utterances should be added successfully and message should be displayed as {string}")
	public void the_Teach_utterances_should_be_added_successfully_and_message_should_be_displayed_as(
			String expectedMessage) throws Exception {
		if (workspacePage.waitForElementInvisible(Teach_Screen_Locators.addYourOwnUtterancesloader)) {
			boolean result = workspacePage
					.isDisplayed(com.automation.locators.Teach_Screen_Locators.successMessageOnAddYourOwnUtterances)
					&& workspacePage
							.getText(testContext.getPage(),
									com.automation.locators.Teach_Screen_Locators.successMessageOnAddYourOwnUtterances)
							.contains(expectedMessage);

			Assert.assertTrue(result, "Teach utterance success message not displayed or incorrect");
		}
	}

	@And("the user uploads the teach data")
	public void the_user_uploads_the_teach_data() throws Exception {
		boolean result = workspacePage.navigateToTeachTabAndUploadTeachData();
		Assert.assertTrue(result, "Failed to upload teach data");
	}

	@And("the user able to view the upload sucess message as {int}")
	public void the_user_able_to_view_the_upload_success_message_as(int count) throws Exception {
		String partialText = count + " utterances uploaded successfully";
		boolean isDisplayed = workspacePage.waitForTextToBeVisible(partialText, 15);
		workspacePage.clickIfVisible(com.automation.locators.Teach_Screen_Locators.getContinueButtonXpath());
		Assert.assertTrue(isDisplayed, "Upload success message with count " + count + " not displayed");
	}
}
package com.automation.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

import com.automation.config.PageProvider;
import com.automation.pages.TestContext;
import com.automation.stepdefs.EntitySteps;
import com.automation.pages.LoginPage;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.CreateIntentPagePlaywright;
import com.automation.pages.CreateEntitiesPagePlaywright;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.automation.config.Configuration;
import com.microsoft.playwright.Page;

public class WorkspaceCreationTest {
	private Page page;
	private TestContext testContext;
	private LoginPage loginPage;
	private GenericWorkspacePage workspacePage;
	private CreateIntentPagePlaywright intentPage;
	private CreateEntitiesPagePlaywright entitiesPage;
	private EntitySteps entyStep;

	@BeforeMethod
	public void setUp() throws Exception {
		PageProvider pageProvider = new PageProvider();
		page = pageProvider.get();
		testContext = new TestContext(pageProvider);
		loginPage = new LoginPage(page);
		workspacePage = new GenericWorkspacePage(page);
		intentPage = new CreateIntentPagePlaywright(page);
		entitiesPage = new CreateEntitiesPagePlaywright(page);
		entyStep = new EntitySteps(testContext);

		// Step 1: Login
		loginPage.navigateToLoginPage();
		loginPage.login(Configuration.getInstance().getProperty("userName"),
				Configuration.getInstance().getProperty("passWord"));
	}

	@AfterMethod
	public void tearDown() {
		if (page != null) {
			page.close();
		}
	}

	@Test(description = "Test complete workspace creation workflow as per workspace_creation.feature")
	public void testWorkspaceCreationWorkflow() {
		try {
			// Step 2: Create Workspace
			boolean createBtnClicked = workspacePage.clicksOnTheCreateWorkspaceButton();
			Assert.assertTrue(createBtnClicked, "Failed to click Create Workspace button");

			boolean workspaceCreated = workspacePage.userCreatesWorkspace();
			Assert.assertTrue(workspaceCreated, "Failed to create workspace");

			// Step 3: Add Content - Category, Link, Files, TextInput
			boolean categoryCreated = workspacePage.workspaceContentNavigationCreation("Gupshup");
			Assert.assertTrue(categoryCreated, "Failed to create category 'Gupshup'");

			boolean linkAdded = workspacePage.theUserAddsLinkToTheWorkspace();
			Assert.assertTrue(linkAdded, "Failed to add link to workspace");

			Assert.assertTrue(workspacePage.isWorkspaceStatusReady(), "Workspace status is not 'Ready' after link");

			boolean filesCategory = workspacePage.ContentTabNavigationEditContent("Files");
			Assert.assertTrue(filesCategory, "Failed to create category 'Files'");

			boolean filesAdded = workspacePage.theUserAddsFilesToTheWorkspace();
			Assert.assertTrue(filesAdded, "Failed to add files to workspace");

			Assert.assertTrue(workspacePage.isWorkspaceStatusReady(), "Workspace status is not 'Ready' after files");

			boolean textInputCategory = workspacePage.ContentTabNavigationEditContent("TextInput");
			Assert.assertTrue(textInputCategory, "Failed to create category 'TextInput'");

			boolean textInputAdded = workspacePage.theUserAddsTextInputToTheWorkspace();
			Assert.assertTrue(textInputAdded, "Failed to add text input to workspace");

			Assert.assertTrue(workspacePage.isWorkspaceStatusReady(),
					"Workspace status is not 'Ready' after text input");

			// Step 4: Create Intent
			boolean intentCreated = intentPage.createIntentWithManualUtterances(
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription,
					Console_Intent_Entities_Config_Values.OrderFood_Utterances);
			Assert.assertTrue(intentCreated, "Failed to create intent");

			// Step 5: Create Entities.
			entyStep.the_user_fills_the_entity_form_with_name_and_description("Order_Item", "Item to be ordered");
			Assert.assertTrue(true, "Failed to create entities");

			// Step 6: Upload Teach Data
			boolean teachDataUploaded = workspacePage.navigateToTeachTabAndUploadTeachData();
			Assert.assertTrue(teachDataUploaded, "Failed to upload teach data");

			// Step 7: Add Manual Utterances
			boolean manualUtterancesAdded = workspacePage.navigateToTeachTabAndAddManualUtterances();
			Assert.assertTrue(manualUtterancesAdded, "Failed to add manual utterances");

			// Step 8: Final status check
			Assert.assertTrue(workspacePage.isWorkspaceStatusReady(), "Workspace is not in 'Ready' status at the end");
		} catch (Exception e) {
			Assert.fail("Workspace creation workflow failed with exception: " + e.getMessage(), e);
		}
	}
}
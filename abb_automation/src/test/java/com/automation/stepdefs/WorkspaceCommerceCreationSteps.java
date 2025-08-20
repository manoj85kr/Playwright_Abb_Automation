package com.automation.stepdefs;

import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.automation.config.Configuration;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.LoginPage;
import com.automation.pages.TestContext;
import com.automation.pages.genericWorkspaceCreationLogicPage;
import com.automation.pages.CommerceWorkspacePage;
import com.automation.pages.CreateIntentPagePlaywright;
import com.automation.utils.TabNavigationHelper;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.automation.utils.ExtentReportManager;
import com.microsoft.playwright.Page;
import com.automation.utils.Console_8_0_Config;
import com.microsoft.playwright.Locator;
import com.automation.locators.Generic_Workspace_Locators;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Step definitions for commerce workspace creation functionality
 */
public class WorkspaceCommerceCreationSteps {

	private static final Logger logger = LogManager.getLogger(WorkspaceCommerceCreationSteps.class);
	private final LoginPage loginPage;
	private final GenericWorkspacePage workspacePage;
	private final CommerceWorkspacePage commerceWorkspacePage;
	private final CreateIntentPagePlaywright intentPage;
	private final TestContext testContext;
	private final TabNavigationHelper tabNavigationHelper;
	private final genericWorkspaceCreationLogicPage genericWorkspacePageCreationLogicPage;
	private Scenario scenario;
	private Page page;

	/**
	 * Constructor for dependency injection. PicoContainer will inject the
	 * TestContext instance.
	 * 
	 * @param testContext The test context containing the Page instance
	 */
	public WorkspaceCommerceCreationSteps(TestContext testContext) {
		this.testContext = testContext;
		this.loginPage = new LoginPage(testContext.getPage());
		this.workspacePage = new GenericWorkspacePage(testContext.getPage(), testContext);
		this.commerceWorkspacePage = new CommerceWorkspacePage(testContext.getPage(), testContext);
		this.intentPage = new CreateIntentPagePlaywright(testContext.getPage());
		this.tabNavigationHelper = new TabNavigationHelper(testContext.getPage());
		this.genericWorkspacePageCreationLogicPage = new genericWorkspaceCreationLogicPage(testContext.getPage(),
				testContext);
		this.page = testContext.getPage();
	}

	@Before
	public void beforeScenario(Scenario scenario) {
		this.scenario = scenario;
	}

	@When("the user clicks on the Create Commerce Workspace button")
	public void the_user_clicks_on_the_create_commerce_workspace_button() throws Exception {
		boolean result = workspacePage.clicksOnTheCommerceCreateWorkspaceButton();
		Assert.assertTrue(result, "Failed to click Create Workspace button");
	}

	@When("the user creates a commerce workspace name as {string}")
	public void the_user_creates_a_workspace(String name) throws Exception {
		boolean result = commerceWorkspacePage.userCreatesCommerceTemplate(name);
		Assert.assertTrue(result, "Failed to create workspace");
	}

	@Then("the commerce workspace status should be {string}")
	public void the_commerce_workspace_status_should_be(String expectedStatus) throws Exception {
		logger.info("[the_commerce_workspace_status_should_be] Validating commerce workspace status: {}",
				expectedStatus);

		// Enhanced validation with timeout and retry logic
		boolean statusValid = false;
		int maxAttempts = 3;
		int attempt = 0;

		while (!statusValid && attempt < maxAttempts) {
			attempt++;
			logger.info("[the_commerce_workspace_status_should_be] Attempt {}/{} - checking workspace status", attempt,
					maxAttempts);

			try {
				// Use the enhanced status validation method
				boolean result = workspacePage.isWorkspaceStatusReadyForCommerce();

				if (result) {
					logger.info(
							"[the_commerce_workspace_status_should_be] Workspace status validation successful on attempt {}",
							attempt);
					statusValid = true;
				} else {
					logger.warn(
							"[the_commerce_workspace_status_should_be] Workspace status validation failed on attempt {}",
							attempt);

					// Wait before retry
					if (attempt < maxAttempts) {
						logger.info("[the_commerce_workspace_status_should_be] Waiting 5 seconds before retry...");
						page.waitForTimeout(5000);
					}
				}
			} catch (Exception e) {
				logger.error(
						"[the_commerce_workspace_status_should_be] Exception during status validation attempt {}: {}",
						attempt, e.getMessage());

				if (attempt < maxAttempts) {
					logger.info("[the_commerce_workspace_status_should_be] Waiting 5 seconds before retry...");
					page.waitForTimeout(5000);
				}
			}
		}

		// Final assertion with detailed error message
		if (!statusValid) {
			logger.error("[the_commerce_workspace_status_should_be] All {} attempts failed - workspace status did not become Ready", maxAttempts);
			
			// Additional debugging information
			try {
				if (workspacePage.isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
					String currentStatus = workspacePage.getText(page, Generic_Workspace_Locators.workspace_Status);
					logger.error("[the_commerce_workspace_status_should_be] Final status from UI: {}", currentStatus);
				} else {
					logger.error("[the_commerce_workspace_status_should_be] Status element not visible in UI");
				}
			} catch (Exception e) {
				logger.error("[the_commerce_workspace_status_should_be] Error getting final status: {}", e.getMessage());
			}
		}

		Assert.assertTrue(statusValid, "Workspace status did not become Ready after " + maxAttempts + " attempts");
	}

//	@Then("the commerce workspace status should be {string}")
//	public void the_commerce_workspace_status_should_be(String expectedStatus) throws Exception {
//		logger.info("[the_commerce_workspace_status_should_be] Validating commerce workspace status: {}", expectedStatus);
//		
//		// Wait for any upload messages to disappear first
//		try {
//			page.waitForTimeout(3000); // Wait for UI to stabilize after catalog upload
//		} catch (Exception e) {
//			logger.warn("[the_commerce_workspace_status_should_be] Interrupted during initial wait");
//		}
//		
//		// Enhanced validation with timeout and retry logic
//		boolean statusValid = false;
//		int maxAttempts = 3;
//		int attempt = 0;
//		
//		while (!statusValid && attempt < maxAttempts) {
//			attempt++;
//			logger.info("[the_commerce_workspace_status_should_be] Attempt {}/{} - checking workspace status", attempt, maxAttempts);
//			
//			try {
//				// Use the enhanced status validation method
//				boolean result = workspacePage.isWorkspaceStatusReadyForCommerce();
//				
//				if (result) {
//					logger.info("[the_commerce_workspace_status_should_be] Workspace status validation successful on attempt {}", attempt);
//					statusValid = true;
//				} else {
//					logger.warn("[the_commerce_workspace_status_should_be] Workspace status validation failed on attempt {}", attempt);
//					
//					// Wait before retry
//					if (attempt < maxAttempts) {
//						logger.info("[the_commerce_workspace_status_should_be] Waiting 5 seconds before retry...");
//						page.waitForTimeout(5000);
//					}
//				}
//			} catch (Exception e) {
//				logger.error("[the_commerce_workspace_status_should_be] Exception during status validation attempt {}: {}", attempt, e.getMessage());
//				
//				if (attempt < maxAttempts) {
//					logger.info("[the_commerce_workspace_status_should_be] Waiting 5 seconds before retry...");
//					page.waitForTimeout(5000);
//				}
//			}
//		}
//		
//		// Final assertion with detailed error message
//		if (!statusValid) {
//			logger.error("[the_commerce_workspace_status_should_be] All {} attempts failed - workspace status did not become Ready", maxAttempts);
//			
//			// Additional debugging information
//			try {
//				if (workspacePage.isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
//					String currentStatus = workspacePage.getText(page, Generic_Workspace_Locators.workspace_Status);
//					logger.error("[the_commerce_workspace_status_should_be] Final status from UI: {}", currentStatus);
//				} else {
//					logger.error("[the_commerce_workspace_status_should_be] Status element not visible in UI");
//				}
//			} catch (Exception e) {
//				logger.error("[the_commerce_workspace_status_should_be] Error getting final status: {}", e.getMessage());
//			}
//		}
//		
//		Assert.assertTrue(statusValid, "Workspace status did not become Ready after " + maxAttempts + " attempts");
//	}

	@And("the user adds a catalog file to the workspace")
	public void the_user_adds_a_catalog_file_to_the_workspace() {
		try {
			// Navigate to Content tab and select Catalog
			String navigationResult = workspacePage.ContentTabNavigation("Catalog");
			if (navigationResult == null || navigationResult.isEmpty()) {
				ExtentReportManager.captureStepScreenshot("Navigate to Catalog Tab", "FAIL");
				ExtentReportManager.logFail("Failed to navigate to Catalog tab");
				throw new RuntimeException("Failed to navigate to Catalog tab");
			}

			// Capture screenshot after navigation
			ExtentReportManager.captureStepScreenshot("Navigate to Catalog Tab", "PASS");
			ExtentReportManager.logPass("Successfully navigated to Catalog tab");

			// Upload the catalog file
			boolean uploadResult = workspacePage
					.catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue);
			if (!uploadResult) {
				ExtentReportManager.captureStepScreenshot("Catalog File Upload", "FAIL");
				ExtentReportManager.logFail(
						"Failed to upload catalog file: " + Console_8_0_Config.Workspace_Commerce_Product_Catalogue);
				throw new RuntimeException("Failed to upload catalog file");
			}

			// Capture screenshot after successful upload
			ExtentReportManager.captureStepScreenshot("Catalog File Upload", "PASS");
			ExtentReportManager.logPass(
					"Successfully uploaded catalog file: " + Console_8_0_Config.Workspace_Commerce_Product_Catalogue);

		} catch (Exception e) {
			ExtentReportManager.captureStepScreenshot("Catalog File Upload", "FAIL");
			ExtentReportManager.logFail("Failed to add catalog file to workspace: " + e.getMessage());
			throw new RuntimeException("Failed to add catalog file to workspace", e);
		}
	}

	@When("the user creates commerce workspace")
	public void the_user_creates_commerce_workspace() {
		try {
			// Create commerce workspace
			String workspaceName = workspacePage.workspaceCommerceCreation();

			if (workspaceName == null || workspaceName.isEmpty()) {
				ExtentReportManager.captureStepScreenshot(page, "Create Commerce Workspace", "FAIL");
				ExtentReportManager.logFail("Failed to create commerce workspace - no workspace name returned");
				throw new RuntimeException("Failed to create commerce workspace");
			}

			// Capture screenshot after successful workspace creation
			ExtentReportManager.captureStepScreenshot(page, "Create Commerce Workspace", "PASS");
			ExtentReportManager.logPass("Successfully created commerce workspace: " + workspaceName);

			// Verify workspace creation success
			String successMessageXPath = "//*[contains(text(),'Workspace created successfully') or contains(text(),'workspace created')]";
			if (workspacePage.isDisplayed(successMessageXPath)) {
				ExtentReportManager.logInfo("Commerce workspace creation success message verified");
			} else {
				ExtentReportManager.logInfo("Commerce workspace created - success message not found but proceeding");
			}

			// Verify workspace is in Commerce domain
			String commerceDomainXPath = "//*[contains(text(),'Commerce') or contains(@class,'commerce')]";
			if (workspacePage.isDisplayed(commerceDomainXPath)) {
				ExtentReportManager.logPass("Commerce workspace domain verified successfully");
			} else {
				ExtentReportManager.logInfo("Commerce workspace created - domain verification element not found");
			}

		} catch (Exception e) {
			ExtentReportManager.captureStepScreenshot(page, "Create Commerce Workspace", "FAIL");
			ExtentReportManager.logFail("Failed to create commerce workspace: " + e.getMessage());
			throw new RuntimeException("Failed to create commerce workspace", e);
		}
	}

	@And("check the workspace is in {string} status")
	public void check_the_workspace_is_in_status(String expectedStatus) throws Exception {
		// Wait for upload message to disappear before checking status
		com.automation.stepdefs.ImportExportSteps.waitForUploadMessageToDisappear(page);

		// Wait for workspace status to become expected status with timeout and retry
		boolean statusReady = false;
		int maxAttempts = 30; // 30 seconds with 1-second intervals
		int attempt = 0;

		ExtentReportManager.logInfo("Waiting for workspace status to become '" + expectedStatus + "'...");

		while (!statusReady && attempt < maxAttempts) {
			try {
				Locator status = page
						.locator(com.automation.locators.Import_Export_Intent_Entities_Locators.workspaceReadyStatus);
				statusReady = status.isVisible();
				if (statusReady) {
					ExtentReportManager
							.logInfo("Workspace status is now '" + expectedStatus + "' after " + attempt + " seconds");
					break;
				}
			} catch (Exception e) {
				ExtentReportManager.logInfo("Attempt " + (attempt + 1) + ": Status check failed, retrying...");
			}

			attempt++;
			if (attempt < maxAttempts) {
				page.waitForTimeout(1000); // Wait 1 second before next attempt
			}
		}

		Assert.assertTrue(statusReady,
				"Workspace status did not become '" + expectedStatus + "' within " + maxAttempts + " seconds");
	}
}
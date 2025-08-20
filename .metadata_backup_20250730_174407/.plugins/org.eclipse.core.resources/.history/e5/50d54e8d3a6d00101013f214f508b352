package com.automation.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.lang.reflect.Method;

import com.automation.locators.Create_Entities_Locators;
import com.automation.pages.CommerceWorkspacePage;
import com.automation.pages.CreateEntitiesPage;
import com.automation.pages.CreateIntentPage;
import com.automation.pages.GenericWorkspacePage;
import com.automation.pages.TeachScreenPage;
import com.automation.pages.ValidateWorkspacePage;
import com.automation.utils.TestLogger;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.automation.utils.GlobalValues;
import com.automation.utils.ScreenshotUtil;

public class ValidateWorkSpaceTest extends BaseTest {

	@SuppressWarnings("unused")
	public ValidateWorkspacePage validateWorkspace;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		validateWorkspace = new ValidateWorkspacePage(driver);
		softAssert = new SoftAssert();
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE || softAssert != null) { // Check for soft assertion failures
			ScreenshotUtil.captureScreenshotOnFailure(driver, result.getName());
			TestLogger.error("Test failed: " + result.getName(), result.getThrowable());
		}
		TestLogger.testEnd(result.getName(), result.getStatus() == ITestResult.SUCCESS ? "PASSED" : "FAILED");
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 1, description = "Validate Workspace Health")
	public void validateWorkspaceHealth(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Health Validation");
		verifyAssertion(validateWorkspace.validationOfWorkspaceHealth(),
				"To verify user able to view the health of workspace configuration after save & Train operation"
						+ "To verify validate workspace icon on right side of Workspace name"
						+ "To verify validate workspace icon on right side of Workspace name edit icon inside the workspace"
						+ "To_verify_Icon_will_remain_hidden_in_default_state_when_there_is_no_warning_or_recommendation_related_to_workspace_health"
						+ "To verify Icon will be showmn when there is warning or recommendation related to workspace health"
						+ "To verify user able to check for W & R After each successful Save & Train"
						+ "To verify user will be notified for different warnings & recommendations."
						+ "To verify user able to clicks workspace configuration health icon present inside each workspace.",
				"Validate_Workspace_01/Validate_Workspace_02/Validate_Workspace_04/Validate_Workspace_05/Validate_Workspace_06/Validate_Workspace_07/Validate_Workspace_08/Validate_Workspace_09/Validate_Workspace_10",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 2, description = "Validate Error Icons")
	public void validateErrorIcons(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Error Icons");
		verifyAssertion(validateWorkspace.validationOfErrorIcons(),
				"To verify user able to view the error icon on the home page if the Workspace having warnings or recommendations"
						+ "To verify user able to view the UI Elements"
						+ "To verify user able to view the Validate Workspace icon & Error icon"
						+ "To verify user able to click on the Validate workspace Icon & Error Icon"
						+ "To verify user able to view the modal on click on the validate workspace icon"
						+ "To verify user able to view the Modal as : Showing Warning & Recommendation section in accordion design."
						+ "To verify user able to view the warning message based on condition",
				"Validate_Workspace_11/Validate_Workspace_12/Validate_Workspace_13/Validate_Workspace_14/Validate_Workspace_15/Validate_Workspace_16/Validate_Workspace_17",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 3, description = "Validate Scenarios")
	public void validateScenarios(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Scenario Validations");
		verifyAssertion(validateWorkspace.validationsBasedOnTheScenarios(),
				"To verify if user create workspace with No Content Uploaded in content section it shows warning message"
						+ "To verify if user create workspace with No Description in the Settings Tab"
						+ "To verify if user create entity with No Entity mapped to Intent"
						+ "To verify if user create workspace with Precision Threshold is lower than 30%"
						+ "To verify user able to click on the validation icon"
						+ "To verify user should be able to click on the validation icon"
						+ "To verify user able to view the modal" + "To verify user able to view two tabs in the modal"
						+ "To verify user able to view the Warning & Recommendation tabs in the modal"
						+ "To verify user able to view Tile & Description in tabs in the modal"
						+ "To verify user able to view the Tiles & Description in the accordion"
						+ "To verify user able to click on the accordion to expand the tile and description"
						+ "To verify user should be able to view the Warning and Recommendation as per the scenarios"
						+ "To verify user able to click on X icon." + "To verify user able to close the Modal"
						+ "To verify user able to click on the accordion to expand to view the values"
						+ "To verify user able to view Validation Icon"
						+ "To verify when user clicks on Save & Train action after each successful training warning and recommendation will be checked",
				"Validate_Workspace_18/Validate_Workspace_19/Validate_Workspace_20/Validate_Workspace_21/Validate_Workspace_28/Validate_Workspace_29/Validate_Workspace_32/Validate_Workspace_33/Validate_Workspace_34/Validate_Workspace_35/Validate_Workspace_36/Validate_Workspace_37/Validate_Workspace_38/Validate_Workspace_39/Validate_Workspace_40/Validate_Workspace_41/Validate_Workspace_42/Validate_Workspace_43",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 4, description = "Validate Warning/Recommendations")
	public void validateWarningRecommendations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Warning/Recommendations");
		verifyAssertion(validateWorkspace.validationsBasedOnTheWarningRecommendations(),
				"To verify if user create intent with less than 10 utterances ( AI + Manual) trained for a single Intent"
						+ "To verify if user create intent with No Manual Utterances mapped to Intent",
				"Validate_Workspace_22/Validate_Workspace_25", context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 5, description = "Validate Listing Page Warnings")
	public void validateListingPageWarnings(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Listing Page Warnings");
		verifyAssertion(validateWorkspace.validationsBasedOnTheWarningRecommendationsInTheListingPage(),
				"To verify user able to view the Error icon on the Workspace Listing Page"
						+ "To verify user able to view the error icon on the home page of workspace if that workspace has Warning in it."
						+ "To verify user able to view the error icon on the home page of workspace if that workspace has Recommendation in it."
						+ "To verify Error Icon is displayed in the Workspace Listing page"
						+ "To verify user able to mouse hover on Error Icon in the workspace listing page."
						+ "To verify user able to view the error message as Action Required: Check Workspace Validation on mouse hover"
						+ "To verify it shows error icon on workspace home page if atleast 1 W or R identified"
						+ "To verify if user create entity with No Sample Values:#Entity 1,#Entity2"
						+ "To verify if user create entity with No Extended Values:#Entity 1,#Entity2"
						+ "To verify user able to view the warning message as a sequence"
						+ "To verify user able to view the warning message as a sequence",
				"Validate_Workspace_47/Validate_Workspace_48/Validate_Workspace_49/Validate_Workspace_50/Validate_Workspace_51/Validate_Workspace_52/Validate_Workspace_62/Validate_Workspace_23/Validate_Workspace_24/Validate_Workspace_26/Validate_Workspace_27",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 6, description = "Validate Icon Color and Redirection")
	public void validateIconColorAndRedirection(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Icon Color and Redirection");
		verifyAssertion(validateWorkspace.validationsIconColorHiddenRedirectionValidations(),
				"To verify user able to view the orange colour validation icon will appear if there is at least 1 W or R"
						+ "To verify user able to view validation icon will be hidden to the user for all other scenario"
						+ "To verify user able to click user will be redirected to fix that W & R"
						+ "To verify in some cases user will not have accordion experience on a clickable tab."
						+ "To verify user will be redirected to the relevant section ( Settings, Content, etc) to fix that W or R."
						+ "To verify user able to view the Warning for the existing workspace"
						+ "To verify user able to view the Recommendation for the existing workspace"
						+ "To verify user able to view the backward comptability of the Warning and Recommendation for the existing workspace"
						+ "To verify for existing workspaces shows W & R (if any) when user enters into it."
						+ "To verify validation icon is hidden if no W or R is identified"
						+ "To verify system intents like FAQ also needs to be validated only for applicable W & R."
						+ "To verify user able to view W & R (if any) for each condition after every save & train",
				"Validate_Workspace_30/Validate_Workspace_31/Validate_Workspace_44/Validate_Workspace_45/Validate_Workspace_46/Validate_Workspace_53/Validate_Workspace_54/Validate_Workspace_55/Validate_Workspace_56/Validate_Workspace_59/Validate_Workspace_60/Validate_Workspace_61",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 7, description = "Validate Product Search QNA")
	public void validateProductSearchQNA(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Workspace Validation - Product Search QNA");
		verifyAssertion(validateWorkspace.validationsProductSearchQNA(),
				"To verify system intents like Product SearchQNA also needs to be validated only for applicable W & R."
						+ "To verify workspace validation is not available for the user with developer access",
				"Validate_Workspace_57/Validate_Workspace_03", context, test, softAssert);
	}
}
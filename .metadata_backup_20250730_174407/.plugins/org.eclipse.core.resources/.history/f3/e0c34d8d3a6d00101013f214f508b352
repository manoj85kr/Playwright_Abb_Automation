package com.automation.tests;

import java.io.IOException;
import java.lang.reflect.Method;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.automation.pages.ImportExportIntentEntitiesPage;
import com.automation.pages.MultiWorkspaceFailedValidationPage;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.TestLogger;

public class MultiWorkspaceFailedValidationTest extends BaseTest {

	public MultiWorkspaceFailedValidationPage MultiWorkspaceFailedValidationPage;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		MultiWorkspaceFailedValidationPage = new MultiWorkspaceFailedValidationPage(driver);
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

	@Test(groups = { "Sanity", "Regression" }, priority = 1)
	public void validationErrorMessage(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("validatioErrorMessageTestCasesFrom_TC_MW_649/TC_MW_650/TC_MW_651/TC_MW_652");
		verifyAssertion(
				MultiWorkspaceFailedValidationPage
						.To_verify_user_able_to_identify_specific_errors_occurring_in_the_Multiple_Workspace(),
				"To verify user able to identify specific errors occurring in the Multiple Workspace."
						+ "To verify user able to view the error icon as part of UI"
						+ "To verify user able to clicks on the icon, a modal gets opened with the list of errors"
						+ "To verify user able to view a modal with a table consisting as the workspace name as the header"
						+ "To verify user able to view the headers as Columns as Error,Category and Additional Details to be shown."
						+ "To verift by default the minimum errors that can be shown is 1.",
				"TC MW 649/TC MW 650/TC MW 651/TC MW 652/TC MW 653/TC MW 654", context, test, softAssert);

		verifyAssertion(
				MultiWorkspaceFailedValidationPage
						.To_verify_user_should_be_able_to_view_the_Maximum_errors_on_single_screen_to_be_shown_is_5(),
				"To verify user should be able to view the Maximum errors on single screen to be shown is 5."
						+ "To verify user able to scroll and view the error in the popup."
						+ "To verify user able to view the Okay button in the end will be given"
						+ "To verify user able to click on close icon on the top right is to be shown.",
				"TC MW 655/TC MW 656/TC MW 657/TC MW 658", context, test, softAssert);

		softAssert.assertAll();
	}
}

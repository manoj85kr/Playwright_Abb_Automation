package com.automation.tests;

import java.io.IOException;
import java.lang.reflect.Method;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.automation.pages.UntrainingIntentPage;
import com.automation.pages.UntrainingTeachPage;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.TestLogger;
import com.opencsv.exceptions.CsvException;

public class UnTrainingTeachTest extends BaseTest {

	private UntrainingTeachPage unTrainTeachPage;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		unTrainTeachPage = new UntrainingTeachPage(driver);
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
	public void Teach_Screen_Untrain_43_44(ITestContext context)
			throws InterruptedException, IOException, CsvException {
		test = extent.createTest("Untraining Teach Screen Test Case Teach_Screen_Untrain_43/Teach_Screen_Untrain_44");
		verifyAssertion(unTrainTeachPage.teachScreenUploadAndManuallyAddingUtterancesInCommerce(),
				"To verify user able to add the utterance manually in Teach Screen in Commerce workspace"
						+ "To verify user able to add the utterance upload in Teach Screen in Commerce workspace",
				"Teach_Screen_Untrain_43/Teach_Screen_Untrain_44", context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 2)
	public void Teach_Screen_Untrain_45_46_58_59_60(ITestContext context)
			throws InterruptedException, IOException, CsvException {
		test = extent.createTest("Untraining Teach Screen Test Case Teach_Screen_Untrain_45/46/58/59/60");
		verifyAssertion(unTrainTeachPage.teachScreenUploadAndManuallyAddingUtterancesInGeneric(),
				"To verify user able to add the utterance manually in Teach Screen in Generic workspace"
						+ "To verify user able to add the utterance upload in Teach Screen in Generic workspace"
						+ "To verify Upload more button should be enabled"
						+ "To verify user should be able to Upload more utterances."
						+ "To verify user able to view the Save & Train button enabled upon any changes in the teach screen",
				"Teach_Screen_Untrain_45/Teach_Screen_Untrain_46/Teach_Screen_Untrain_58/Teach_Screen_Untrain_59/Teach_Screen_Untrain_60",
				context, test, softAssert);
		softAssert.assertAll();
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 3)
	public void Teach_Screen_Untrain_47_to_57_61_to_70(ITestContext context)
			throws InterruptedException, IOException, CsvException {
		test = extent.createTest("Untraining Teach Screen Test Case Teach_Screen_Untrain_47_to_57_61_to_70");
		verifyAssertion(unTrainTeachPage.validationOnDeleteIconNextToTeachUtterances(),
				"To verify user able to view delete icon next to each utterance added."
						+ "To verify user able to remove the uploaded utterances by clicking on the delete icon next to each utterance added."
						+ "To verify user able to click on the delete icon"
						+ "To verify user once clicked on the delete icon, the deleted utterance will be disabled."
						+ "To verify user able to view undo icon next to disabled utterances."
						+ "To verify user able to click on the undo icon next to disabled utterances."
						+ "To verify when the utterances is deleted, then Export icon should be enabled."
						+ "To verify user able to click on export icon."
						+ "To verify If the export icon is clicked, all the utterances that are there in the review screen will be exported."
						+ "To verify exported file should not have the deleted utterances on export."
						+ "To verify user able to click the Save & Train button after deletion of any utterances."
						+ "To verify user able to view the modal message on click the Save & Train button after deletion of any utterances."
						+ "To verify user able to view the message as Deletion of Utterances can impact the Intent identification. Please choose Confirm to proceed."
						+ "To verify user able to view two button as Cancel and Confirm"
						+ "To verify user able to click on Confirm"
						+ "To verify on click on Confirm it should Save and Train utterances."
						+ "To verify user able to click on Cancel"
						+ "To verify on click on Cancel it should navigate back to Utterance Screen with the previous state"
						+ "To verify utterances should be deleted only after successful Save and Train"
						+ "To verify user able to view Utterances trained successfully message",
				"Teach_Screen_Untrain_47/Teach_Screen_Untrain_48/Teach_Screen_Untrain_49/Teach_Screen_Untrain_50/Teach_Screen_Untrain_51/Teach_Screen_Untrain_52/Teach_Screen_Untrain_53/Teach_Screen_Untrain_54/Teach_Screen_Untrain_55/Teach_Screen_Untrain_56/Teach_Screen_Untrain_57/Teach_Screen_Untrain_61/Teach_Screen_Untrain_62/Teach_Screen_Untrain_63/Teach_Screen_Untrain_64/Teach_Screen_Untrain_65/Teach_Screen_Untrain_66/Teach_Screen_Untrain_67/Teach_Screen_Untrain_68/Teach_Screen_Untrain_69/Teach_Screen_Untrain_70",
				context, test, softAssert);
		softAssert.assertAll();
	}
}

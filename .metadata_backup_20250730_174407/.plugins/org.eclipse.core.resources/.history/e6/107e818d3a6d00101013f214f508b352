package com.automation.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.lang.reflect.Method;
import com.automation.pages.CreateIntentPage;
import com.automation.utils.TestLogger;
import com.automation.utils.ScreenshotUtil;

public class CreateIntentWorkspaceTest extends BaseTest {

	private CreateIntentPage intent;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		intent = new CreateIntentPage(driver);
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

	@Test(priority = 1, description = "Test Cases: TC_MW_159/TC_MW_160/TC_MW_161/TC_MW_162")
	public void verifyIntentTabLandingAndDefaultMessages(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_159/TC_MW_160/TC_MW_161/TC_MW_162");
		verifyAssertion(intent.To_verify_user_able_to_land_on_Intents_tab(),
				"To verify user able to land on Intents tab"
						+ "To verify user able to view the FAQ intent in Intent tab is created by default for generic workspace"
						+ "To verify user able to view message as You have not created any Intents message is displayed if there is no intent is created."
						+ "To verify user able to view message as Describe the goal you have when typing in a query or comment. is displayed.",
				"TC_MW_159/TC_MW_160/TC_MW_161/TC_MW_162", context, test, softAssert);
	}

	@Test(priority = 2, description = "Test Cases: TC_MW_163 to TC_MW_168")
	public void verifyCreateIntentButtonValidations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_163/TC_MW_164/TC_MW_165/TC_MW_166/TC_MW_167/TC_MW_168");
		verifyAssertion(intent.verifyUserCanViewCreateIntentButton(), "To verify user able to view Create Intent button"
				+ "To verify user able to click on the Create Intent button"
				+ "To verify user able to view Enter the details and generate AI- powered utterances instantly text message in the page."
				+ "To verify user able to view Name,Description,See Sample,i button,Generate Utterances options are available."
				+ "To verify user able to click on the i button which is next to Create Intent Label"
				+ "To verify user click on the i button, it should display the message as Create an Intent by providing a name along with a detailed description of the goal behind the user input.",
				"TC_MW_163/TC_MW_164/TC_MW_165/TC_MW_166/TC_MW_167/TC_MW_168", context, test, softAssert);
	}

	@Test(priority = 3, description = "Test Cases: TC_MW_169 to TC_MW_172")
	public void verifyIntentPageFieldValidation(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_169/TC_MW_170/TC_MW_171/TC_MW_172");
		verifyAssertion(intent.intentPageFieldValidation(),
				"To verify user able to view the watermark message as Enter the intent name in the name field"
						+ "To verify user able to view the Description water mark text in the Description field as Describe the goal you want to achieve..."
						+ "To verify user able to view the See Sample link"
						+ "To verify user able to click the See Sample link",
				"TC_MW_169/TC_MW_170/TC_MW_171/TC_MW_172", context, test, softAssert);
	}

	@Test(priority = 4, description = "Test Cases: TC_MW_173 to TC_MW_180")
	public void verifyIntentNameFieldValidations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_173 to TC_MW_180");
		verifyAssertion(intent.intentNameFieldValidationsWithCharacters(),
				"To verify user should not be allow to enter empty space in the name field text box..."
						+ "To verify user able to view the message as To proceed ahead, please enter the Intent name. if Intent name is left empty",
				"TC_MW_173/TC_MW_174/TC_MW_175/TC_MW_176/TC_MW_177/TC_MW_178/TC_MW_179/TC_MW_180", context, test,
				softAssert);
	}

	@Test(priority = 5, description = "Test Cases: TC_MW_181 and TC_MW_226")
	public void verifyDuplicateIntentNameValidation(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_181/TC_MW_226");
		verifyAssertion(intent.To_Verify_user_able_to_view_the_message_if_user_enters_the_Duplicate_Intent_Name(),
				"To Verify user able to view the message if user enters the Duplicate Intent Name"
						+ "To verify user able to view error message for duplicate Intent.",
				"TC_MW_181/TC_MW_226", context, test, softAssert);
	}

	@Test(priority = 6, description = "Test Cases: TC_MW_182 to TC_MW_188")
	public void verifyDescriptionFieldValidations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_182 to TC_MW_188");
		verifyAssertion(intent.intentDescriptionFieldValidations(),
				"To verify user should not be submit the form without entering any text in the Description box..."
						+ "To verify user enter a description with special characters, numbers, and alphanumeric characters.",
				"TC_MW_181/TC_MW_182/TC_MW_183/TC_MW_184/TC_MW_185/TC_MW_186/TC_MW_187/TC_MW_188", context, test,
				softAssert);
	}

	@Test(priority = 7, description = "Test Cases: TC_MW_189 to TC_MW_196")
	public void verifyUtteranceGenerationValidations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_189 to TC_MW_196");
		verifyAssertion(intent.intentUtterancesGenerationRegenerationValidations(),
				"To verify user able to view the Generate Utterances button..."
						+ "To verify user able to enter up to 20 utterances in the Add Your Own Utterances field.",
				"TC_MW_189/TC_MW_190/TC_MW_191/TC_MW_192/TC_MW_193/TC_MW_194/TC_MW_195/TC_MW_196", context, test,
				softAssert);
	}

	@Test(priority = 8, description = "Test Cases: TC_MW_197 to TC_MW_204")
	public void verifyManualUtterancesAndSaveTrainValidations(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_197 to TC_MW_204");
		verifyAssertion(intent.intentManualUtterancesAdditionValidations(),
				"To verify user able to enter up to 20 utterances..."
						+ "To verify user navigates to the Entity page, if he clicks on the Create Entity button.",
				"TC_MW_197/TC_MW_198/TC_MW_199/TC_MW_200/TC_MW_201/TC_MW_202/TC_MW_203/TC_MW_204", context, test,
				softAssert);
	}

	@Test(priority = 9, description = "Test Cases: TC_MW_204 to TC_MW_209")
	public void verifyIntentListingPage(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_204 to TC_MW_209");
		verifyAssertion(intent.intentListingPagevalidations(),
				"To verify user clicks on the Skip button, it will navigate to the Intent list page..."
						+ "To verify user should be able to view the Intent Description in the tiles",
				"TC_MW_204/TC_MW_205/TC_MW_206/TC_MW_207/TC_MW_208/TC_MW_209", context, test, softAssert);
	}

	@Test(priority = 10, description = "Test Cases: TC_MW_210 to TC_MW_212")
	public void verifyEditIntentValidations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_210/TC_MW_211/TC_MW_212");
		verifyAssertion(intent.editIntentValidations(),
				"To verify user should be able to edit the intent tiles..."
						+ "To verify user able to view the page title as Edit Intent with i button...",
				"TC_MW_210/TC_MW_211/TC_MW_212", context, test, softAssert);
	}

	@Test(priority = 11, description = "Test Cases: TC_MW_213/TC_MW_214")
	public void verifyGenerateAndRegenerateButton(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_213/TC_MW_214");
		verifyAssertion(intent.generateUtterancesButtonValidations(),
				"To verify user able to view the generate utterances button until user generated utterances once..."
						+ "To verify Regenerate button will be available...",
				"TC_MW_213/TC_MW_214", context, test, softAssert);
	}

	@Test(priority = 12, description = "Test Cases: TC_MW_215/TC_MW_216/TC_MW_217/TC_MW_221")
	public void verifyUpdateDescriptionAndRegenerate(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_215/TC_MW_216/TC_MW_217/TC_MW_221");
		verifyAssertion(intent.intentGenerateUtterancesDescriptionValidations(),
				"To verify user able to update the Description of the Intent..."
						+ "To verify user able to view the generated utterances based on the updated description",
				"TC_MW_215/TC_MW_216/TC_MW_217/TC_MW_221", context, test, softAssert);
	}

	@Test(priority = 13, description = "Test Cases: TC_MW_218/TC_MW_219/TC_MW_220")
	public void verifyUnsavedChangesPrompt(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_218/TC_MW_219/TC_MW_220");
		verifyAssertion(intent.unSavedChangesValidations(),
				"To verify user able to view You have unsaved changes..."
						+ "To verify user clicks on Yes button will navigate to listing page",
				"TC_MW_218/TC_MW_219/TC_MW_220", context, test, softAssert);
	}

	@Test(priority = 14, description = "Test Case: TC_MW_225")
	public void verifyMaximum20IntentCreation(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_225");
		verifyAssertion(intent.To_verify_user_able_create_maximum_of_20_intent(),
				"To verify user able create maximum of 20 intent.", "TC_MW_225", context, test, softAssert);
	}

	@Test(priority = 15, description = "Test Case: TC_MW_227")
	public void verifyErrorMessageForFAQIntent(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Create Intent Test Case TC_MW_227");
		verifyAssertion(
				intent.To_verify_user_able_to_view_the_error_message_if_the_user_is_trying_to_create_a_FAQ_intent(),
				"To verify user able to view the error message if the user is trying to create a FAQ intent.",
				"TC_MW_227", context, test, softAssert);
	}
}
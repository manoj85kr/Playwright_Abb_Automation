package com.automation.tests;

import java.io.IOException;
import java.lang.reflect.Method;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import com.automation.pages.AIAgentsPage;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.TestLogger;

public class AIAgentsTest extends BaseTest {

	private AIAgentsPage aiagents;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		aiagents = new AIAgentsPage(driver);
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

	@Test(groups = { "Sanity",
			"Regression" }, priority = 1, description = "Verify New Tab (AI Agent) Personality functionality in Newly Created Workspaces")
	public void verifyNewTabAIAgentInNewlyCreatedWorkspaces(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("Verify New Tab (AI Agent) Personality functionality in Newly Created Workspaces");
		verifyAssertion(aiagents.Verify_New_Tab_AI_Agent_in_Newly_Created_Workspaces(),
				"Verify New Tab (AI Agent) in Newly Created Workspaces" + "Verify Components in AI Agent Tab"
						+ "Verify Constraints for Agent Name Field with fewer than 3 characters (e.g., \"AB\")"
						+ "Verify Constraints for Agent Name Field with exactly 3 characters (e.g., \"ABC\")"
						+ "Verify Constraints for Agent Name Field with more than 50 characters (e.g., \"A\" repeated 51 times)"
						+ "Verify Constraints for Agent Name Field with exactly 50 characters (e.g., \"A\" repeated 50 times)"
						+ "Verify Constraints for Agent Name Field with special characters (e.g., \"Agent@123\")"
						+ "Verify Constraints for Agent Name Field with spaces only (e.g., \"   \")"
						+ "Verify Constraints for Agent Name Field with field blank"
						+ "Verify Behavior dropdown options in Agent Personality Component"
						+ "Verify the presence of the following behavior options in dropdown as Empathetic and Supportive (For Support use case)"
						+ "Verify the presence of the following behavior options in dropdown as Respectful and Persuasive (For Sales use case)"
						+ "Verify the presence of the following behavior options in dropdown as Clever and Playful (For Marketing use case)"
						+ "Verify the presence of the following behavior options in dropdown as Professional & Positive (Default)"
						+ "Verify Language Style dropdown in Agent Personality Component"
						+ "Verify the presence of the following language style options available - Straightforward (Default Selection)"
						+ "Verify the presence of the following language style options available - Sophisticated"
						+ "Verify the presence of the following language style options available - Technical"
						+ "Verify Response Styling with Use Emoticons label dropdown"
						+ "Verify the presence of the following emoticon frequency option displayed in dropdown - Occasionally (Default Selection)"
						+ "Verify the presence of the following emoticon frequency option displayed in dropdown - Frequently"
						+ "Verify the presence of the following emoticon frequency option displayed in dropdown - Never"
						+ "Verify Additional Remark Field Constraints and Functionality"
						+ "Verify user able to enter a remark with fewer than 1 character (e.g., \"\") and attempt to save."
						+ "Verify user able to enter a remark with exactly 1 character (e.g., \"A\") and attempt to save."
						+ "Verify user able to enter a remark with exactly 100 characters (e.g., \"A\" repeated 100 times) and attempt to save."
						+ "Verify user able to enter a remark with more than 100 characters (e.g., \"A\" repeated 101 times) and attempt to save."
						+ "Verify user able to enter a multilingual remark (e.g., \"Hello, this is a test. こんにちは\") and attempt to save."
						+ "Verify Greetings Message Functionality and Constraints "
						+ "verify user able to enter a greetings message with fewer than 1 character (e.g., \"\") and attempt to save."
						+ "verify user able to enter a greetings message with exactly 1 character (e.g., \"A\") and attempt to save."
						+ "verify user able to enter a greetings message with exactly 1024 characters (e.g., \"A\" repeated 1024 times) and attempt to save (for WhatsApp)."
						+ "verify user able to enter a greetings message with more than 1024 characters (e.g., \"A\" repeated 1025 times) and attempt to save (for WhatsApp)."
						+ "verify user able to enter a greetings message with emojis (e.g., \"Hello! 😊\") and set the Emoticon field to \"Never\" and attempt to save."
						+ "verify user able to enter a greetings message with emojis (e.g., \"Hello! 😊\") and set the Emoticon field to \"Occasionally\" and attempt to save."
						+ "verify user able to enter a greetings message with emojis (e.g., \"Hello! 😊\") and set the Emoticon field to \"Frequently\" and attempt to save."
						+ "Verify Cancel Button Functionality and Confirmation Popup"
						+ "Verify if user clicks on the \\\"Cancel\\\" button, it shows the confirmation popup"
						+ "Verify that the user is redirected to the landing page."
						+ "Verify that on Confirm that the changes made to the Agent Personality are lost."
						+ "Verify Preview button will get enabled when user adds info in all the mandatory fields."
						+ "Verify Preview Screen Functionality and Discard Confirmation"
						+ "Verify that the changes are saved successfully."
						+ "Verify on Confirm that the user is redirected back to the Agent Personality section with a success message."
						+ "Verify that a confirmation popup appears, asking if the user wants to discard the changes."
						+ "Verify that the user is redirected back to the Agent Personality section."
						+ "Verify upon the Confirm that the changes made are discarded."
						+ "Verify Back Icon Functionality in Agent Personality Section"
						+ "Verify All previously made changes is visible and intact in the edit fields."
						+ "Verify No Changes on Back Navigation" + "Verify When user click on Save Functionality"
						+ "Verify user clicks on the \"Skip\" button in the popup"
						+ "Verify user able to view the edit button whcih is changed from Back button"
						+ "To verify if user clicks on the \"Add Skill\" button in the Popup"
						+ "Verify Preview Screen Visibility for Returning User when User has previously saved changes to the Agent Personality."
						+ "Verify Edit Icon Functionality on Preview Screen",
				"TC_AI_Agent_01/TC_AI_Agent_02/TC_AI_Agent_07/TC_AI_Agent_08/TC_AI_Agent_09/TC_AI_Agent_10/TC_AI_Agent_11/TC_AI_Agent_12/TC_AI_Agent_13/TC_AI_Agent_14/TC_AI_Agent_15/TC_AI_Agent_16/TC_AI_Agent_17/TC_AI_Agent_18/TC_AI_Agent_19/TC_AI_Agent_20/TC_AI_Agent_21/TC_AI_Agent_22/TC_AI_Agent_23/TC_AI_Agent_24/TC_AI_Agent_25/TC_AI_Agent_26/TC_AI_Agent_27/TC_AI_Agent_28/TC_AI_Agent_29/TC_AI_Agent_30/TC_AI_Agent_31/TC_AI_Agent_34/TC_AI_Agent_35/TC_AI_Agent_36/TC_AI_Agent_37/TC_AI_Agent_38/TC_AI_Agent_39/TC_AI_Agent_40/TC_AI_Agent_41/TC_AI_Agent_42/TC_AI_Agent_43/TC_AI_Agent_46/TC_AI_Agent_47/TC_AI_Agent_48/TC_AI_Agent_49/TC_AI_Agent_50/TC_AI_Agent_51/TC_AI_Agent_52/TC_AI_Agent_53/TC_AI_Agent_54/TC_AI_Agent_55/TC_AI_Agent_56/TC_AI_Agent_57/TC_AI_Agent_58/TC_AI_Agent_59/TC_AI_Agent_60/TC_AI_Agent_61/TC_AI_Agent_62/TC_AI_Agent_63/TC_AI_Agent_64/TC_AI_Agent_65",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 2, description = "Verify user able to validate and creation of Skills")
	public void verifySkillsValidationAndCreationOfAgentInNewlyCreatedWorkspaces(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("Verify user able to validate and creation of Skills");
		verifyAssertion(aiagents.Verify_New_Tab_AI_Agent_Skills_in_Newly_Created_Workspaces(),
				"Verify Skill Name Minimum Character Limit" + "Verify Skill Name Maximum Character Limit"
						+ "Verify Skill Name Special Character Restrictions" + "Verify Skill Name Space Allowance"
						+ "Verify Skill Name Cannot Be Blank" + "Verify Skill Description Minimum Character Limit"
						+ "Verify Skill Description Maximum Character Limit"
						+ "Verify Skill Description Enhancer Functionality"
						+ "Verify Instructions Section Visibility After Generating Instructions"
						+ "To verify user able to view the note message as \"Note: The description should clearly outline the task or goal and detail the actions the agent is required to platform.\" below the description field"
						+ "Verify Base Template Selection Functionality"
						+ "Verify Instructions Generation Without Base Template"
						+ "Verify Base Template Dropdown Functionality"
						+ "Verify Instructions Generation with Different Base Templates"
						+ "Verify Base Template Impact on Instruction Consistency"
						+ "Verify Instructions Section Visibility After Click on  Generating Instructions button"
						+ "Verify user trying to click on  Instructions Generation button with Missing Skill Name"
						+ "Verify user trying to click on Instructions Generation button with Missing Skill Description OR Base Template"
						+ "Verify user trying to click on Instructions Generation button with Both Fields Empty"
						+ "Verify user trying to click on Instructions Generation button with Valid Inputs"
						+ "Verify Skill Objective Field Visibility" + "Verify Skill Objective Character Limit"
						+ "Verify Manual Entry of Skill Objective"
						+ "Verify Skill Objective Field Accepts Maximum Character Limit"
						+ "Verify Skill Objective Field is Optional"
						+ "Verify Skill Objective Field Accepts Special Characters"
						+ "Verify Skill Objective Generation with No Inputs"
						+ "Verify user able to veiw the \"Select Intent\" Dropdown"
						+ "Verify user able to select the intent only one intent in the dropdown"
						+ "Verify user able to view the intent as chip when its select in dropdown"
						+ "Verify user able to view the \"X\" button on the chip"
						+ "Verify on click on the \"X\" button on the chip will remove the selected Intent"
						+ "Verify Select Intent Field Visibility" + "Verify Linking One Skill to One Intent"
						+ "Verify Error When Linking Multiple Skills to the Same Intent"
						+ "Verify Linked Intent Field is Optional" + "Verify Linked Intent Dropdown Functionality"
						+ "Verify Linked Intent Persistence After Skill Edit"
						+ "Verify Intent is Disabled After Linking to a Skill"
						+ "Verify Disabled Intent Cannot Be Selected for Another Skill"
						+ "Verify Intent Re-enabling After Unlinking from a Skill"
						+ "Verify Saving Skill Without Linked Intent",
				"TC_AI_Agent_66/TC_AI_Agent_67/TC_AI_Agent_68/TC_AI_Agent_69/TC_AI_Agent_70/TC_AI_Agent_71/TC_AI_Agent_72/TC_AI_Agent_73/TC_AI_Agent_74/TC_AI_Agent_77/TC_AI_Agent_78/TC_AI_Agent_79/TC_AI_Agent_80/TC_AI_Agent_81/TC_AI_Agent_82/TC_AI_Agent_83/TC_AI_Agent_84/TC_AI_Agent_85/TC_AI_Agent_86/TC_AI_Agent_87/TC_AI_Agent_88/TC_AI_Agent_89/TC_AI_Agent_90/TC_AI_Agent_91/TC_AI_Agent_92/TC_AI_Agent_93/TC_AI_Agent_95/TC_AI_Agent_96/TC_AI_Agent_100/TC_AI_Agent_101/TC_AI_Agent_102/TC_AI_Agent_103/TC_AI_Agent_104/TC_AI_Agent_105/TC_AI_Agent_106/TC_AI_Agent_107/TC_AI_Agent_108/TC_AI_Agent_109/TC_AI_Agent_110/TC_AI_Agent_112/TC_AI_Agent_113/TC_AI_Agent_114/TC_AI_Agent_120/TC_AI_Agent_121/TC_AI_Agent_122/TC_AI_Agent_123",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 3, description = "Verify user able to validate skill without Intent")
	public void skillvalidatonWithoutIntent(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Verify user able to validate skill without Intent");
		verifyAssertion(aiagents.skillvalidatonWithoutIntent(),
				"Verify Navigation to Intent Section After Saving Skill" + "Verify Intent Creation After Saving Skill"
						+ "Verify Linking Newly Created Intent to Existing Skill"
						+ "Verify Visibility of \"X\" Icon When Intent is Selected"
						+ "Verify \"X\" Icon Functionality to Remove Selected Intent"
						+ "Verify \"X\" Icon is Not Visible When No Intent is Selected"
						+ "Verify \"X\" Icon Visibility After Intent Removal"
						+ "Verify \"X\" Icon Behavior When Changing Selected Intent",
				"TC_AI_Agent_125/TC_AI_Agent_126/TC_AI_Agent_127/TC_AI_Agent_128/TC_AI_Agent_129/TC_AI_Agent_130/TC_AI_Agent_131/TC_AI_Agent_132",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 4, description = "Verify user able to validate skill Enagement Rules and Guard rails")
	public void skillvalidatonWithEngagementRules(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Verify user able to validate skill Enagement Rules and Guard rails");
		verifyAssertion(aiagents.skillvalidatonWithEngagementRules(), "Verify Engagement Rules Field Visibility"
				+ "Verify Engagement Rules Character Limit" + "Verify Engagement Rules Minimum Character Limit"
				+ "Verify Engagement Rules are Mandatory to Save the Skill"
				+ "Verify Successful Saving of Skill with Valid Guidelines"
				+ "Verify Engagement Rules Field Accepts Special Characters" + "Verify Guard Rails Field Visibility"
				+ "Verify Guard Rails Character Limit" + "Verify Successful Saving of Skill with Valid Guard Rails"
				+ "Verify Guard Rails Field Accepts Special Characters" + "Verify Guard Rails Field is Optional"
				+ "Verify Notification for Missing Guard Rails When Required",
				"TC_AI_Agent_133/TC_AI_Agent_134/TC_AI_Agent_134/TC_AI_Agent_135/TC_AI_Agent_136/TC_AI_Agent_137/TC_AI_Agent_138/TC_AI_Agent_139/TC_AI_Agent_140/TC_AI_Agent_141/TC_AI_Agent_142/TC_AI_Agent_143/TC_AI_Agent_144",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 5, description = "Verify user able to validate skill Enagement Rules and Guard rails with maximum character limit")
	public void skillvalidatonWithEngagementRulesGuardRailsWithMaximumCharacterLimit(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest(
				"Verify user able to validate skill Enagement Rules and Guard rails with maximum character limit");
		verifyAssertion(aiagents.skillvalidatonWithEngagementRulesGuardRailsWithMaximumCharacterLimit(),
				"Verify Engagement Rules Field Visibility" + "Verify Engagement Rules Character Limit"
						+ "Verify Engagement Rules Minimum Character Limit"
						+ "Verify Engagement Rules are Mandatory to Save the Skill"
						+ "Verify Successful Saving of Skill with Valid Guidelines"
						+ "Verify Engagement Rules Field Accepts Special Characters"
						+ "Verify Guard Rails Field Visibility" + "Verify Guard Rails Character Limit"
						+ "Verify Successful Saving of Skill with Valid Guard Rails"
						+ "Verify Guard Rails Field Accepts Special Characters" + "Verify Guard Rails Field is Optional"
						+ "Verify Notification for Missing Guard Rails When Required",
				"TC_AI_Agent_133/TC_AI_Agent_134/TC_AI_Agent_134/TC_AI_Agent_135/TC_AI_Agent_136/TC_AI_Agent_137/TC_AI_Agent_138/TC_AI_Agent_139/TC_AI_Agent_140/TC_AI_Agent_141/TC_AI_Agent_142/TC_AI_Agent_143/TC_AI_Agent_144",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 5, description = "Verify user able to validate skill limit")
	public void Verify_Skill_Limits_Validations(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("Verify user able to validate skill limit");
		verifyAssertion(aiagents.Verify_Skill_Limits_Validations(), "Verify user able to validate skill limit", "",
				context, test, softAssert);
	}
}

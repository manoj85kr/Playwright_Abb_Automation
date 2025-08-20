package com.automation.tests;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.IOException;
import java.lang.reflect.Method;
import org.testng.asserts.SoftAssert;
import com.automation.pages.SkillSettingsPage;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.TestLogger;
import com.aventstack.extentreports.ExtentTest;

public class SkillsSettingsTests extends BaseTest {

	private SkillSettingsPage validateSkills;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		validateSkills = new SkillSettingsPage(driver);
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
			"Regression" }, priority = 1, description = "Verify user can view the Skills in the Skill Listing Page")
	public void To_verify_user_able_to_view_the_Skills_in_the_Skill_Listing_Page(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Listing Page Validation - Verify Skills Visibility");
		verifyAssertion(validateSkills.To_verify_user_able_to_view_the_Skills_in_the_Skill_Listing_Page(),
				"To verify user able to view the Skills in the Skill Listing Page", "TC_Skills_Settings_01", context,
				test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 2, description = "Verify user can view the Settings icon in the created skills in the Skill Listing Page")
	public void To_verify_user_able_to_view_the_Settings_icon_in_the_created_skills_in_the_Skill_Listing_Page(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Listing Page Validation - Verify Settings Icon Visibility");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_Settings_icon_in_the_created_skills_in_the_Skill_Listing_Page(),
				"To verify user able to view the Settings icon in the created skills in the Skill Listing Page",
				"TC_Skills_Settings_02", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 3, description = "Verify the Skills settings Icon matching with the Figma design")
	public void To_verify_user_able_to_validate_the_Skills_settings_Icon_matching_with_the_Figma(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Listing Page Validation - Verify Settings Icon Figma Match");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_validate_the_Skills_settings_Icon_matching_with_the_Figma(),
				"To verify user able to validate the Skills settings Icon matching with the Figma",
				"TC_Skills_Settings_03", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 4, description = "Verify user can click on the Settings icon in the Skills in listing page")
	public void To_verify_user_able_to_click_on_the_Settings_icon_in_the_Skills_in_listing_page(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Listing Page Validation - Verify Settings Icon Clickable");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_click_on_the_Settings_icon_in_the_Skills_in_listing_page(),
				"To verify user able to click on the Settings icon in the Skills in listing page",
				"TC_Skills_Settings_04", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 5, description = "Verify the Settings Side Hug appears upon clicking the Settings icon")
	public void To_verify_user_able_to_view_the_Settings_Side_Hug_is_appears_upon_clicking(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Visibility on Click");
		verifyAssertion(validateSkills.To_verify_user_able_to_view_the_Settings_Side_Hug_is_appears_upon_clicking(),
				"To verify user able to view the Settings Side Hug is appears upon clicking", "TC_Skills_Settings_05",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 6, description = "Verify user can close the appeared side hug on clicking on the 'Close' button")
	public void To_verify_user_able_to_close_the_appeared_side_hug_on_clicking_on_the_Close_button(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Close Button Functionality");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_close_the_appeared_side_hug_on_clicking_on_the_Close_button(),
				"To verify user able to close the appeared side hug on clicking on the 'Close' button",
				"TC_Skills_Settings_06", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 7, description = "Verify clicking on the Settings icon again opens the Side hug")
	public void To_verify_user_clicks_on_the_Settings_icon_in_the_skills_listing_page_opens_the_Side_hug_again(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Re-opening Functionality");
		verifyAssertion(validateSkills
				.To_verify_user_clicks_on_the_Settings_icon_in_the_skills_listing_page_opens_the_Side_hug_again(),
				"To verify user clicks on the Settings icon in the skills listing page opens the Side hug again",
				"TC_Skills_Settings_07", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 8, description = "Verify the 'Inherit Agent Settings' label and Toggle button are visible in the Side Hug")
	public void To_verify_user_able_to_view_the_Inherit_Agent_Settings_lable_and_Toggle_button_in_the_Side_Hug(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Inherit Agent Settings Visibility");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_Inherit_Agent_Settings_lable_and_Toggle_button_in_the_Side_Hug(),
				"To verify user able to view the 'Inherit Agent Settings' label and Toggle button in the Side Hug",
				"TC_Skills_Settings_08", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 9, description = "Verify each skill settings inherit agent level settings by Default")
	public void To_verify_user_able_to_view_the_each_skill_settings_inherit_agent_level_setitings_by_Default(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Default Inherit Agent Settings");
		verifyAssertion(
				validateSkills
						.To_verify_user_able_to_view_the_each_skill_settings_inherit_agent_level_setitings_by_Default(),
				"To verify user able to view the each skill settings inherit agent level settings by Default",
				"TC_Skills_Settings_09", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 10, description = "Verify the 'Inherit Agent Settings' Toggle button is enabled and ON by default")
	public void To_verify_user_able_to_view_the_Inherit_Agent_Settings_Toggle_button_is_in_enabled_and_Toggle_button_is_ON(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Default Toggle State");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_Inherit_Agent_Settings_Toggle_button_is_in_enabled_and_Toggle_button_is_ON(),
				"To verify user able to view the 'Inherit Agent Settings' Toggle button is in enabled and Toggle button is ON",
				"TC_Skills_Settings_10", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 11, description = "Verify the same settings in the AI agent are reflected when inheriting agent level settings")
	public void To_verify_user_able_to_view_the_same_settings_in_the_AI_agent_is_reflected_in_the_Inherit_the_agent_level_settings(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Inherited Settings");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_same_settings_in_the_AI_agent_is_reflected_in_the_Inherit_the_agent_level_settings(),
				"To verify user able to view the same settings in the AI agent is reflected in the Inherit the agent level settings",
				"TC_Skills_Settings_11", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 12, description = "Verify the sub-text 'To apply agent settings on your skill' is visible below the toggle")
	public void To_verify_user_able_to_view_the_Inherit_Agent_Setting_sub_text_below_as_To_apply_agent_settings_on_your_skill(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Sub-text Visibility");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_Inherit_Agent_Setting_sub_text_below_as_To_apply_agent_settings_on_your_skill(),
				"To verify user able to view the 'Inherit Agent Setting' sub text below as 'To apply agent settings on your skill'",
				"TC_Skills_Settings_12", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 13, description = "Verify user can turn off the toggle button")
	public void To_verify_user_able_to_turn_off_the_toggle_button_(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Toggle Off Functionality");
		verifyAssertion(validateSkills.To_verify_user_able_to_turn_off_the_toggle_button_(),
				"To verify user able to turn off the toggle button", "TC_Skills_Settings_13", context, test,
				softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 14, description = "Verify user can update the settings upon turning off the toggle button")
	public void To_verify_user_able_to_update_the_settings_upon_turn_off_the_toggle_button(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Settings Updatability after Toggle Off");
		verifyAssertion(validateSkills.To_verify_user_able_to_update_the_settings_upon_turn_off_the_toggle_button(),
				"To verify user able to update the settings upon turn off the toggle button", "TC_Skills_Settings_14",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 15, description = "Verify user can change the LLM Configuration by updating the Model dropdown")
	public void To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Model_dropdown(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Model Dropdown Update");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Model_dropdown(),
				"To verify user able to change the LLM Configuration in updating the Model dropdown",
				"TC_Skills_Settings_15", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 16, description = "Verify user can select the Model from dropdown values")
	public void To_verify_user_able_to_select_the_Model_from_dropdown_values(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Model Selection");
		verifyAssertion(validateSkills.To_verify_user_able_to_select_the_Model_from_dropdown_values(),
				"To verify user able to select the Model from dropdown values", "TC_Skills_Settings_16", context, test,
				softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 17, description = "Verify user can change the LLM Configuration by updating the Max token Slider")
	public void To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Max_token_Slider(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Max Token Slider Update");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Max_token_Slider(),
				"To verify user able to change the LLM Configuration in updating the Max token Slider",
				"TC_Skills_Settings_17", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 18, description = "Verify user can slide the Max token Slider from Zero to Max Values of 2048")
	public void To_verify_user_able_to_slide_the_Max_token_Slider_from_Zero_to_Max_Values_of_2048(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Max Token Slider Range");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_slide_the_Max_token_Slider_from_Zero_to_Max_Values_of_2048(),
				"To verify user able to slide the Max token Slider from Zero to Max Values of 2048",
				"TC_Skills_Settings_18", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 19, description = "Verify the slide value is identified Properly in the Values text box for Max Token")
	public void To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Max Token Value Display");
		verifyAssertion(
				validateSkills
						.To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box(),
				"To verify the slide value is identified Properly in the Values text box", "TC_Skills_Settings_19",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 20, description = "Verify the helper text 'Sets the maximum length of the response; higher values allow longer responses.' is visible for Max Token")
	public void To_verify_user_able_to_view_the_helper_text_as_Sets_the_maximum_length_of_the_response_higher_values_allow_longer_responses_(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Max Token Helper Text");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_helper_text_as_Sets_the_maximum_length_of_the_response_higher_values_allow_longer_responses_(),
				"To verify user able to view the helper text as 'Sets the maximum length of the response; higher values allow longer responses.'",
				"TC_Skills_Settings_20", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 21, description = "Verify user can change the LLM Configuration by updating the Temp Slider")
	public void To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Temp_Slider(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Temperature Slider Update");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Temp_Slider(),
				"To verify user able to change the LLM Configuration in updating the Temp Slider",
				"TC_Skills_Settings_21", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 22, description = "Verify user can slide the Temp Slider from Zero to Max Values of 1.0")
	public void To_verify_user_able_to_slide_the_Temp_Slider_from_Zero_to_Max_Values_of_10(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Temperature Slider Range");
		verifyAssertion(validateSkills.To_verify_user_able_to_slide_the_Temp_Slider_from_Zero_to_Max_Values_of_10(),
				"To verify user able to slide the Temp Slider from Zero to Max Values of 1.0", "TC_Skills_Settings_22",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 23, description = "Verify the slide value is identified Properly in the Values text box for Temperature")
	public void To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box0(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Temperature Value Display");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box_for_Temperature(),
				"To verify the slide value is identified Properly in the Values text box", "TC_Skills_Settings_23",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 24, description = "Verify the helper text 'Adjusts randomness in text generation. Higher values produce more creative outputs. It’s generally recommended to alter this or Top-p but not both.' is visible for Temperature")
	public void To_verify_user_able_to_view_the_helper_text_as_Adjusts_randomness_in_text_generation_Higher_values_produce_more_creative_outputs_It_s_generally_recommended_to_alter_this_or_Topp_but_not_both_(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Temperature Helper Text");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_helper_text_as_Adjusts_randomness_in_text_generation_Higher_values_produce_more_creative_outputs_Its_generally_recommended_to_alter_this_or_Topp_but_not_both_(),
				"To verify user able to view the helper text as 'Adjusts randomness in text generation. Higher values produce more creative outputs. It’s generally recommended to alter this or Top-p but not both.'",
				"TC_Skills_Settings_24", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 25, description = "Verify user can change the LLM Configuration by updating the Top P Slider")
	public void To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Top_P(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Top P Slider Update");
		verifyAssertion(validateSkills.To_verify_user_able_to_change_the_LLM_Configuration_in_updating_the_Top_P(),
				"To verify user able to change the LLM Configuration in updating the Top P", "TC_Skills_Settings_25",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 26, description = "Verify user can slide the Top P Slider from Zero to Max Values of 1.0")
	public void To_verify_user_able_to_slide_the_Top_P_Slider_from_Zero_to_Max_Values_of_10(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Top P Slider Range");
		verifyAssertion(validateSkills.To_verify_user_able_to_slide_the_Top_P_Slider_from_Zero_to_Max_Values_of_10(),
				"To verify user able to slide the Top P Slider from Zero to Max Values of 1.0", "TC_Skills_Settings_26",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 27, description = "Verify the slide value is identified Properly in the Values text box for Top P")
	public void To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box1(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Top P Value Display");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_slide_value_is_identified_Properly_in_the_Values_text_box_for_Top_P(),
				"To verify the slide value is identified Properly in the Values text box", "TC_Skills_Settings_27",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 28, description = "Verify the helper text 'Controls diversity in generation. Lower values make output more focused by limiting choices. It’s generally recommended to alter this or temperature but not both.' is visible for Top P")
	public void To_verify_user_able_to_view_the_helper_text_as_Controls_diversity_in_generation_Lower_values_make_output_more_focused_by_limiting_choices_It_s_generally_recommended_to_alter_this_or_temperature_but_not_both_is_visible_for_Top_P(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Top P Helper Text");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_helper_text_as_Controls_diversity_in_generation_Lower_values_make_output_more_focused_by_limiting_choices_It_s_generally_recommended_to_alter_this_or_temperature_but_not_both_is_visible_for_Top_P(),
				"Verify the helper text 'Controls diversity in generation. Lower values make output more focused by limiting choices. It’s generally recommended to alter this or temperature but not both.' is visible for Top P",
				"TC_Skills_Settings_28", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 29, description = "Verify user can update the Time out Response in the fields")
	public void To_verify_user_able_to_update_the_Time_out_Reponse_in_the_fields(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Timeout Response Update");
		verifyAssertion(validateSkills.To_verify_user_able_to_update_the_Time_out_Reponse_in_the_fields(),
				"To verify user able to update the Time out Response in the fields", "TC_Skills_Settings_29", context,
				test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 30, description = "Verify the save button is in enabled state when settings are modified")
	public void To_verify_user_able_to_view_save_button_is_in_enabled_state_when_settings_are_modified(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Save Button Enabled State");
		verifyAssertion(
				validateSkills.To_verify_user_able_to_view_save_button_is_in_enabled_state_when_settings_are_modified(),
				"Verify the save button is in enabled state when settings are modified", "TC_Skills_Settings_30",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 31, description = "Verify user can click on the Save button")
	public void To_verify_user_able_to_click_on_the_Save_button(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Save Button Clickable");
		verifyAssertion(validateSkills.To_verify_user_able_to_click_on_the_Save_button(),
				"To verify user able to click on the Save button", "TC_Skills_Settings_31", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 32, description = "Verify the success message appears on click on save button as 'Your skill “XXXXXXX” settings have been saved'")
	public void To_verify_user_able_to_view_the_success_message_on_click_on_save_button_as_Your_skill_XXXXXXX_settings_have_been_saved(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Save Success Message");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_success_message_on_click_on_save_button_as_Your_skill_XXXXXXX_settings_have_been_saved(),
				"To verify user able to view the success message on click on save button as 'Your skill “XXXXXXX” settings have been saved'",
				"TC_Skills_Settings_32", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 33, description = "Verify the customized settings are updated properly in the side hug")
	public void To_verify_user_able_to_view_the_customized_settings_is_updated_properly_in_the_side_hug(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Updated Custom Settings");
		verifyAssertion(
				validateSkills
						.To_verify_user_able_to_view_the_customized_settings_is_updated_properly_in_the_side_hug(),
				"To verify user able to view the customized settings is updated properly in the side hug",
				"TC_Skills_Settings_33", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 34, description = "Verify the customized settings are updated properly in the side hug when toggle is OFF")
	public void To_verify_user_able_to_view_the_customized_settings_is_updated_properly_in_the_side_hug_when_toggle_is_OFF(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Updated Custom Settings with Toggle OFF");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_customized_settings_is_updated_properly_in_the_side_hug_when_toggle_is_OFF(),
				"To verify user able to view the customized settings is updated properly in the side hug when toggle is OFF",
				"TC_Skills_Settings_34", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 35, description = "Verify the Agent settings are visible when the toggle Button is ON")
	public void To_verify_user_able_to_view_the_Agent_settings_when_the_toggle_Button_is_ON(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Agent Settings Visibility with Toggle ON");
		verifyAssertion(validateSkills.To_verify_user_able_to_view_the_Agent_settings_when_the_toggle_Button_is_ON(),
				"To verify user able to view the Agent settings when the toggle Button is ON", "TC_Skills_Settings_35",
				context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 36, description = "Verify if user clicks on the toggle button ON after updating the Custom settings, it will pick the Agent settings")
	public void To_Verify_if_user_clicks_on_the_toggle_button_ON_after_updating_the_Custom_settings_its_will_pick_the_Agent_settings(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Switch to Agent Settings");
		verifyAssertion(validateSkills
				.To_Verify_if_user_clicks_on_the_toggle_button_ON_after_updating_the_Custom_settings_its_will_pick_the_Agent_settings(),
				"To Verify if user clicks on the toggle button ON after updating the Custom settings. its will pick the Agent settings",
				"TC_Skills_Settings_36", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 37, description = "Verify if user clicks on the toggle button OFF, then it will pick the existing Custom settings")
	public void To_verify_if_user_clicks_on_the_toggle_button_OFF_then_it_will_pick_the_existing_Custom_settings(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Switch to Custom Settings");
		verifyAssertion(validateSkills
				.To_verify_if_user_clicks_on_the_toggle_button_OFF_then_it_will_pick_the_existing_Custom_settings(),
				"To verify if user clicks on the toggle button OFF, then it will pick the existing Custom settings",
				"TC_Skills_Settings_37", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 38, description = "Verify user unable to update the settings once the Toggle button is in ON and the fields in the side hug should be disabled")
	public void To_verify_user_unable_to_update_the_settings_once_the_Toggle_button_is_in_ON_and_the_fields_in_the_side_hug_should_be_disabled(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Disabled Fields with Toggle ON");
		verifyAssertion(validateSkills
				.To_verify_user_unable_to_update_the_settings_once_the_Toggle_button_is_in_ON_and_the_fields_in_the_side_hug_should_be_disabled(),
				"To verify user unable to update the settings once the Toggle button is in ON and the fields in the side hug should be disabled",
				"TC_Skills_Settings_38", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 39, description = "Verify updated Agent Settings will be applied to the Skills where Toggle is ON")
	public void To_Verify_updated_Agent_Settings_will_be_applied_to_the_Skills_where_Toggle_is_ON(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Validation - Verify Agent Settings Applied to Skills with Toggle ON");
		verifyAssertion(
				validateSkills.To_Verify_updated_Agent_Settings_will_be_applied_to_the_Skills_where_Toggle_is_ON(),
				"To Verify updated Agent Settings will be applied to the Skills where Toggle is ON",
				"TC_Skills_Settings_39", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 40, description = "Verify updated Agent Settings will not be applied to the Skills where Toggle is OFF")
	public void To_Verify_updated_Agent_Settings_will_not_be_applied_to_the_Skills_where_Toggle_is_OFF(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Validation - Verify Agent Settings Not Applied to Skills with Toggle OFF");
		verifyAssertion(
				validateSkills.To_Verify_updated_Agent_Settings_will_not_be_applied_to_the_Skills_where_Toggle_is_OFF(),
				"To Verify updated Agent Settings will not be applied to the Skills where Toggle is OFF",
				"TC_Skills_Settings_40", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 41, description = "Verify user able to view I button near the toggle button")
	public void To_verify_user_able_to_view_I_button_near_the_toggle_button(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Info Button Visibility");
		verifyAssertion(validateSkills.To_verify_user_able_to_view_I_button_near_the_toggle_button(),
				"To verify user able to view I button near the toggle button", "TC_Skills_Settings_41", context, test,
				softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 42, description = "Verify user able to mouse hover on the i button")
	public void To_verify_user_able_to_mouse_hover_on_the_i_button(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Info Button Hover");
		verifyAssertion(validateSkills.To_verify_user_able_to_mouse_hover_on_the_i_button(),
				"To verify user able to mouse hover on the i button", "TC_Skills_Settings_42", context, test,
				softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 43, description = "Verify it shows the Model, Temp, Top_P Max Token & Timeout Response values from default setting when toggle button is ON")
	public void To_verify_it_will_shows_the_Model_Temp_TopP_Max_Token_Timeout_Response_values_from_default_setting_when_toggle_button_is_ON(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Default Settings on Info Hover (Toggle ON)");
		verifyAssertion(validateSkills
				.To_verify_it_will_shows_the_Model_Temp_TopP_Max_Token_Timeout_Response_values_from_default_setting_when_toggle_button_is_ON(),
				"To verify it will shows the Model, Temp, Top_P Max Token & Timeout Response values from default setting when toggle button is ON",
				"TC_Skills_Settings_43", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 44, description = "Verify user mouse hover on i button after toggle button is OFF it should show the Model, Temp, Top_P Max Token & Timeout Response values from Custom setting")
	public void To_verify_user_mouse_hover_on_i_button_after_toggle_button_is_OFF_it_should_show_the_Model_Temp_Top_P_Max_Token_Timeout_Response_values_from_Custom_setting(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Custom Settings on Info Hover (Toggle OFF)");
		verifyAssertion(validateSkills
				.To_verify_user_mouse_hover_on_i_button_after_toggle_button_is_OFF_it_should_show_the_Model_Temp_Top_P_Max_Token_Timeout_Response_values_from_Custom_setting(),
				"To verify user mouse hover on i button after toggle button is OFF it should show the Model, Temp, Top_P Max Token & Timeout Response values from Custom setting",
				"TC_Skills_Settings_44", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 45, description = "Verify user able to view the Confirmation Model for Unsaved Changes when user click on the 'X' button")
	public void To_verify_user_able_to_view_the_Confirmation_Model_for_Unsaved_Changes_when_user_click_on_the_X_button(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Unsaved Changes Confirmation Modal");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_Confirmation_Model_for_Unsaved_Changes_when_user_click_on_the_X_button(),
				"To verify user able to view the Confirmation Model for Unsaved Changes when user click on the 'X' button",
				"TC_Skills_Settings_45", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 46, description = "Verify user able to view prompt as 'You have unsaved settings' and SubText as 'Any unsaved settings will be lost. Do you want to save before closing?'")
	public void To_verify_user_able_to_view_prompt_as_You_have_unsaved_settings_and_SubText_as_Any_unsaved_settings_will_be_lost_Do_you_want_to_save_before_closing(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent
				.createTest("Skill Settings Side Hug Validation - Verify Unsaved Changes Confirmation Text");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_prompt_as_You_have_unsaved_settings_and_SubText_as_Any_unsaved_settings_will_be_lost_Do_you_want_to_save_before_closing(),
				"To verify user able to view prompt as 'You have unsaved settings' and SubText as 'Any unsaved settings will be lost. Do you want to save before closing?'",
				"TC_Skills_Settings_46", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 47, description = "Verify user able to view the two buttons as 'Yes' and 'No' in the unsaved changes confirmation")
	public void To_verify_user_able_to_view_the_two_buttons_as_Yes_and_No_in_the_unsaved_changes_confirmation(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Confirmation Buttons");
		verifyAssertion(validateSkills
				.To_verify_user_able_to_view_the_two_buttons_as_Yes_and_No_in_the_unsaved_changes_confirmation(),
				"To verify user able to view the two buttons as 'Yes' and 'No'", "TC_Skills_Settings_47", context, test,
				softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 48, description = "Verify if user clicks on the 'No' Button, prompt will be closed and Side hug will be displayed with the existing changes as it is.")
	public void To_verify_if_user_clicks_on_the_No_Button_prompt_will_be_closed_and_Side_hug_will_be_displayed_with_the_existing_changes_as_it_is(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify No Button Functionality");
		verifyAssertion(validateSkills
				.To_verify_if_user_clicks_on_the_No_Button_prompt_will_be_closed_and_Side_hug_will_be_displayed_with_the_existing_changes_as_it_is(),
				"To verify if user clicks on the 'No' Button, prompt will be closed and Side hug will be displayed with the existing changes as it is.",
				"TC_Skills_Settings_48", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 49, description = "Verify if user clicks on the 'Yes' Button, prompt will be closed and Changes will be lost")
	public void To_verify_if_user_clicks_on_the_Yes_Button_prompt_will_be_closed_and_Changes_will_be_lost(
			ITestContext context) throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Yes Button Functionality");
		verifyAssertion(
				validateSkills
						.To_verify_if_user_clicks_on_the_Yes_Button_prompt_will_be_closed_and_Changes_will_be_lost(),
				"To verify if user clicks on the 'Yes' Button, prompt will be closed and Changes will be lost",
				"TC_Skills_Settings_49", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 50, description = "Verify user able override custom settings by toggling ON")
	public void To_verify_user_able_override_custom_settings_by_toggling_ON(ITestContext context)
			throws InterruptedException, IOException {
		ExtentTest test = extent.createTest("Skill Settings Side Hug Validation - Verify Override Custom Settings");
		verifyAssertion(validateSkills.To_verify_user_able_override_custom_settings_by_toggling_ON(),
				"To verify user able override custom settings by toggling ON", "TC_Skills_Settings_50", context, test,
				softAssert);
	}
}

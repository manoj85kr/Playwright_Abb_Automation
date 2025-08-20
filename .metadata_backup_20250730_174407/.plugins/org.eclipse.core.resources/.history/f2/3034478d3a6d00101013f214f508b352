package com.automation.tests;

import java.io.IOException;
import java.lang.reflect.Method;
import java.text.ParseException;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.automation.pages.ValidateWorkspacePage;
import com.automation.pages.WorkspaceAuditConsumptionAIExportPage;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.TestLogger;

public class WorkspaceAuditConsumptionAIExportPageTest extends BaseTest {

	WorkspaceAuditConsumptionAIExportPage workspaceAuditConsumpAIPage;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		workspaceAuditConsumpAIPage = new WorkspaceAuditConsumptionAIExportPage(driver);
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

//	@Test(groups = { "Sanity", "Regression" }, priority = 1, description = "Validate Workspace Health")
//	public void To_verify_user_able_to_track_the_training_history_per_workspace(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("Create Workspace Validation - Health Validation");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_track_the_training_history_per_workspace(),
//				"To verify user able to track the training history per workspace", "Workspace Training Audit_01",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 2, description = "To verify user able to view training audit would consists of_1_Workspace_Creation_Deletion_2_Intent_Entity_Creation_Deletion_3_Content_Update_Deletion_4_Settings_Update")
//	public void To_verify_user_able_to_view_training_audit_would_consists_of_1_Workspace_Creation_Deletion_2_Intent_Entity_Creation_Deletion_3_Content_Update_Deletion_4_Settings_Update(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify user able to view training audit would consists of_1_Workspace_Creation_Deletion_2_Intent_Entity_Creation_Deletion_3_Content_Update_Deletion_4_Settings_Update");
//		verifyAssertion(workspaceAuditConsumpAIPage
//				.To_verify_user_able_to_view_training_audit_would_consists_of_1_Workspace_Creation_Deletion_2_Intent_Entity_Creation_Deletion_3_Content_Update_Deletion_4_Settings_Update(),
//				"To verify user able to view training audit would consists of_1_Workspace_Creation_Deletion_2_Intent_Entity_Creation_Deletion_3_Content_Update_Deletion_4_Settings_Update",
//				"Workspace Training Audit_02", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 3, description = "To verify user able to view Monitoring section on Workspace listing page"
//					+ "To verify user able to view Workspace Audit")
//	public void To_verify_user_able_to_view_Monitoring_section_on_Workspace_listing_page(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view Monitoring section on Workspace listing page"
//				+ "To verify user able to view Workspace Audit");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Monitoring_section_on_Workspace_listing_page(),
//				"To verify user able to view Monitoring section on Workspace listing page"
//						+ "To verify user able to view Workspace Audit",
//				"Workspace Training Audit_03/Workspace Training Audit_04", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 4, description = "To verify user able to view filters options like Date_Workspace_Training Status")
//	public void To_verify_user_able_to_view_filters_options_like_Date_Workspace_Training_Status_(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view filters options like Date_Workspace_Training Status"
//				+ "To verify user able to view the date filter option with date picker");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_filters_options_like_Date_Workspace_Training_Status_(),
//				"To verify user able to view filters options like Date_Workspace_Training Status"
//						+ "To verify user able to view the date filter option with date picker",
//				"Workspace Training Audit_05/Workspace Training Audit_06", context, test, softAssert);
//
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 5, description = "To verify user able to view the workspace dropdown")
//	public void To_verify_user_able_to_view_the_workspace_dropdown_(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the workspace dropdown");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_workspace_dropdown_(),
//				"To verify user able to view the workspace dropdown", "Workspace Training Audit_07", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 6, description = "To verify user able to view Training status dropdown"
//					+ "To verify user able to view dropdown in Multi_Select with Select All Option"
//					+ "To verify user able to view dropdown with Independent Filters")
//	public void To_verify_user_able_to_view_Training_status_dropdown(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view Training status dropdown"
//				+ "To verify user able to view dropdown in Multi_Select with Select All Option"
//				+ "To verify user able to view dropdown with Independent Filters");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Training_status_dropdown(),
//				"To verify user able to view Training status dropdown"
//						+ "To verify user able to view dropdown in Multi_Select with Select All Option"
//						+ "To verify user able to view dropdown with Independent Filters",
//				"Workspace Training Audit_08/Workspace Training Audit_09/Workspace Training Audit_10", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 7, description = "To verify user able to view the Data present in the table will be exported in csv format")
//	public void To_verify_user_able_to_view_the_Data_present_in_the_table_will_be_exported_in_csv_format(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify user able to view the Data present in the table will be exported in csv format");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_the_Data_present_in_the_table_will_be_exported_in_csv_format(),
//				"To verify user able to view the Data present in the table will be exported in csv format"
//						+ "To verify user able to view the AI Admin Monitoring tab"
//						+ "To verify user able to view the Workspace Audit tab",
//				"Workspace Training Audit_14/Workspace Training Audit_15/Workspace Training Audit_16", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 8, description = "To verify user able to view the Summary Side Hug")
//	public void To_verify_user_able_to_view_the_Summary_Side_Hug(ITestContext context)
//			throws InterruptedException, IOException, ParseException {
//		test = extent.createTest("To verify user able to view the Summary Side Hug");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Summary_Side_Hug(),
//				"To verify user able to view the Summary Side Hug", "Workspace Training Audit_17", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 9, description = "To verify user able to view the Export functionality on Teach for utterances")
//	public void To_verify_user_able_to_view_the_Export_functionality_on_Teach_for_utterances(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the Export functionality on Teach for utterances");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_the_Export_functionality_on_Teach_for_utterances(),
//				"To verify user able to view the Export functionality on Teach for utterances",
//				"Workspace Training Audit_18", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 10, description = "To verify user able to view the Export functionality on Training Date Audit for utterances"
//					+ "To verify user able to view Apply_Export button" + "To verify user able to click on Apply button"
//					+ "To verify user able to click on Export button")
//	public void To_verify_user_able_to_view_the_Export_functionality_on_Training_Date_Audit_for_utterances(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify user able to view the Export functionality on Training Date Audit for utterances"
//						+ "To verify user able to view Apply_Export button"
//						+ "To verify user able to click on Export button");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_the_Export_functionality_on_Training_Date_Audit_for_utterances(),
//				"To verify user able to view the Export functionality on Training Date Audit for utterances"
//						+ "To verify user able to view Apply_Export button"
//						+ "To verify user able to click on Apply button"
//						+ "To verify user able to click on Export button",
//				"Workspace Training Audit_19/Workspace Training Audit_22/Workspace Training Audit_23/Workspace Training Audit_24",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity", "Regression" }, priority = 11, description = "To verify user able to view filters"
//			+ "To verify user able to view the Date_Workspace_Training Status filter options")
//	public void To_verify_user_able_to_view_filters(ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view filters"
//				+ "To verify user able to view the Date_Workspace_Training Status filter options");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_filters(),
//				"To verify user able to view filters"
//						+ "To verify user able to view the Date_Workspace_Training Status filter options",
//				"Workspace Training Audit_20/Workspace Training Audit_21", context, test, softAssert);
//	}

	@Test(groups = { "Sanity", "Regression" }, priority = 12, description = "To verify user able to view training logs")
	public void To_verify_user_able_to_view_training_logs(ITestContext context)
			throws InterruptedException, IOException, ParseException {
		test = extent.createTest("To verify user able to view training logs");
		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_training_logs(),
				"To verify user able to view training logs", "Workspace Training Audit_25", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 14, description = "To verify user able to view workspace Audit Logs Table"
					+ "To verify user able to view Workspace Audit Logs Table with following options_Sr_No_Workspace Name_Date_Time_Module_Training_Details_Training Status_Trained by_Workspace Status_Time Taken")
	public void To_verify_user_able_to_view_workspace_Audit_Logs_Table(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("To verify user able to view workspace Audit Logs Table"
				+ "To verify user able to view Workspace Audit Logs Table with following options_Sr_No_Workspace Name_Date_Time_Module_Training_Details_Training Status_Trained by_Workspace Status_Time Taken");
		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_workspace_Audit_Logs_Table(),
				"To verify user able to view workspace Audit Logs Table"
						+ "To verify user able to view Workspace Audit Logs Table with following options_Sr_No_Workspace Name_Date_Time_Module_Training_Details_Training Status_Trained by_Workspace Status_Time Taken",
				"Workspace Training Audit_26/Workspace Training Audit_27", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 15, description = "To verify if user updated the workspace name it will reflect on all past_New data")
	public void To_verify_if_user_updated_the_workspace_name_it_will_reflect_on_all_past_New_data(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("To verify if user updated the workspace name it will reflect on all past_New data");
		verifyAssertion(
				workspaceAuditConsumpAIPage
						.To_verify_if_user_updated_the_workspace_name_it_will_reflect_on_all_past_New_data(),
				"To verify if user updated the workspace name it will reflect on all past_New data",
				"Workspace Training Audit_28", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 16, description = "To verify user able to view the Date_Time will be as per as the project timezone")
	public void To_verify_user_able_to_view_the_Date_Time_will_be_as_per_as_the_project_timezone(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("To verify user able to view the Date_Time will be as per as the project timezone");
		verifyAssertion(
				workspaceAuditConsumpAIPage
						.To_verify_user_able_to_view_the_Date_Time_will_be_as_per_as_the_project_timezone(),
				"To verify user able to view the Date_Time will be as per as the project timezone",
				"Workspace Training Audit_29", context, test, softAssert);
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 17, description = "To verify it shows 50 data per page")
	public void To_verify_it_shows_50_data_per_page(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("To verify it shows 50 data per page");
		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_it_shows_50_data_per_page(),
				"To verify it shows 50 data per page", "Workspace Training Audit_35", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 18, description = "To verify it shows pagination once the data is more than 50 per page")
	public void To_verify_it_shows_pagination_once_the_data_is_more_than_50_per_page(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("To verify it shows pagination once the data is more than 50 per page");
		verifyAssertion(
				workspaceAuditConsumpAIPage.To_verify_it_shows_pagination_once_the_data_is_more_than_50_per_page(),
				"To verify it shows pagination once the data is more than 50 per page", "Workspace Training Audit_36",
				context, test, softAssert);
	}
	/*
	 * // Need to Update Script
	 * 
	 * @Test(groups = { "Sanity", "Regression" }, priority = 37, description =
	 * "To verify sidehug should be based on Scenario sheet refer the PRD") public
	 * void To_verify_sidehug_should_be_based_on_Scenario_sheet_refer_the_PRD()
	 * throws InterruptedException, IOException { boolean status = false; try {
	 * logger = report.startTest("Workspace Training Audit_37"); logger.
	 * setDescription("To verify sidehug should be based on Scenario sheet refer the PRD"
	 * ); status = workspaceAuditConsumpAIPage.
	 * To_verify_sidehug_should_be_based_on_Scenario_sheet_refer_the_PRD();
	 * Assert.assertEquals(status, true); logger.log(LogStatus.PASS,
	 * "To verify sidehug should be based on Scenario sheet refer the PRD"); } catch
	 * (AssertionError e) { logger.log(LogStatus.FAIL,
	 * "To verify sidehug should be based on Scenario sheet refer the PRD", e); } }
	 */

	@Test(groups = { "Sanity",
			"Regression" }, priority = 19, description = "To verify when a user selects any table row then a summary side hug will appear")
	public void To_verify_when_a_user_selects_any_table_row_then_a_summary_side_hug_will_appear(ITestContext context)
			throws InterruptedException, IOException {
		test = extent.createTest("To verify when a user selects any table row then a summary side hug will appear");
		verifyAssertion(
				workspaceAuditConsumpAIPage
						.To_verify_when_a_user_selects_any_table_row_then_a_summary_side_hug_will_appear(),
				"To verify when a user selects any table row then a summary side hug will appear",
				"Workspace Training Audit_38", context, test, softAssert);
	}

	@Test(groups = { "Sanity",
			"Regression" }, priority = 20, description = "To verify fields of summary side hug will vary as per available values in each module"
					+ "To verify user able to view the side hug tab"
					+ "To verify Remarks for display of different field values are added in the Side Sheet_refer to PRD")
	public void To_verify_fields_of_summary_side_hug_will_vary_as_per_available_values_in_each_module(
			ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("To verify fields of summary side hug will vary as per available values in each module"
				+ "To verify user able to view the side hug tab"
				+ "To verify Remarks for display of different field values are added in the Side Sheet_refer to PRD"
				+ "To verify user able to view the Audit is for Intent Added Edited_Entity Added Edited_Content Added Edited_Settings Created Edited");
		verifyAssertion(
				workspaceAuditConsumpAIPage
						.To_verify_when_a_user_selects_any_table_row_then_a_summary_side_hug_will_appear(),
				"To verify fields of summary side hug will vary as per available values in each module"
						+ "To verify user able to view the side hug tab"
						+ "To verify Remarks for display of different field values are added in the Side Sheet_refer to PRD"
						+ "To verify user able to view the Audit is for Intent Added Edited_Entity Added Edited_Content Added Edited_Settings Created Edited",
				"Workspace Training Audit_39/Workspace Training Audit_40/Workspace Training Audit_41/Workspace Training Audit_42",
				context, test, softAssert);
	}

//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 21, description = "To verify All columns and side hug displayed with all the respective columns including utterance added deleted sample values added and view website and files link")
//	public void To_verify_All_columns_and_side_hug_displayed_with_all_the_respective_columns_including_utterance_added_deleted_sample_values_added_and_view_website_and_files_link(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify All columns and side hug displayed with all the respective columns including utterance added deleted sample values added and view website and files link");
//		verifyAssertion(workspaceAuditConsumpAIPage
//				.To_verify_All_columns_and_side_hug_displayed_with_all_the_respective_columns_including_utterance_added_deleted_sample_values_added_and_view_website_and_files_link(),
//				"To verify All columns and side hug displayed with all the respective columns including utterance added deleted sample values added and view website and files link",
//				"Workspace Training Audit_43", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 22, description = "To verify Logs for every successful training to be captured in table post completion")
//	public void To_verify_Logs_for_every_successful_training_to_be_captured_in_table_post_completion(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify Logs for every successful training to be captured in table post completion");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_Logs_for_every_successful_training_to_be_captured_in_table_post_completion(),
//				"To verify Logs for every successful training to be captured in table post completion",
//				"Workspace Training Audit_44", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 23, description = "To verify Logs for every failed training to be captured in table post completion")
//	public void To_verify_Logs_for_every_failed_training_to_be_captured_in_table_post_completion(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify Logs for every failed training to be captured in table post completion");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_Logs_for_every_successful_training_to_be_captured_in_table_post_completion(),
//				"To verify Logs for every failed training to be captured in table post completion",
//				"Workspace Training Audit_45", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 24, description = "To verify Show Information in summary side hug for all applicable fields")
//	public void To_verify_Show_Information_in_summary_side_hug_for_all_applicable_fields(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify Show Information in summary side hug for all applicable fields");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage.To_verify_Show_Information_in_summary_side_hug_for_all_applicable_fields(),
//				"To verify Show Information in summary side hug for all applicable fields",
//				"Workspace Training Audit_46", context, test, softAssert);
//	}

//	public void To_verify_user_able_to_track_the_consumption_of_AI_LLM_calls_per_workspace()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_01");
//			logger.setDescription("To verify user able to track the consumption of AI LLM calls per workspace");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_track_the_consumption_of_AI_LLM_calls_per_workspace();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to track the consumption of AI LLM calls per workspace");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to track the consumption of AI LLM calls per workspace", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_setting_options_in_the_AI_Admin_listing_page()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_02");
//			logger.setDescription("To verify user able to view the setting options in the AI Admin listing page");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_setting_options_in_the_AI_Admin_listing_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the setting options in the AI Admin listing page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the setting options in the AI Admin listing page",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_click_on_the_settings_option_from_AI_Admin_listing_page()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_03");
//			logger.setDescription("To verify user able to click on the settings option from AI Admin listing page");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_click_on_the_settings_option_from_AI_Admin_listing_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to click on the settings option from AI Admin listing page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to click on the settings option from AI Admin listing page",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_navigate_to_the_Monitoring_page() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_04");
//			logger.setDescription("To verify user able to navigate to the Monitoring page");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_navigate_to_the_Monitoring_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to navigate to the Monitoring page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to navigate to the Monitoring page", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_LLM_Consumption_tab() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_05");
//			logger.setDescription("To verify user able to view the LLM Consumption tab");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_LLM_Consumption_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the LLM Consumption tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the LLM Consumption tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_old_data_of_365_days() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_06");
//			logger.setDescription("To verify user able to view the old data of 365 days");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_old_data_of_365_days();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the old data of 365 days");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the old data of 365 days", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_view_the_Refresh_rate_of_data_by_daily_once()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_07");
//			logger.setDescription("To verify user able to view view the Refresh rate of data by daily once");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_view_the_Refresh_rate_of_data_by_daily_once();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view view the Refresh rate of data by daily once");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view view the Refresh rate of data by daily once", e);
//		}
//	}
//
//	public void To_verify_consumption_data_shows_based_on_the_users_timezone()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_08");
//			logger.setDescription("To verify consumption data shows based on the users timezone");
//			status = workspaceAuditConsumpAIPage.To_verify_consumption_data_shows_based_on_the_users_timezone();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify consumption data shows based on the users timezone");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify consumption data shows based on the users timezone", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Export_the_Data() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_09");
//			logger.setDescription("To verify user able to view Export the Data");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Export_the_Data();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view Export the Data");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view Export the Data", e);
//		}
//	}
//
//	public void To_verify_Table_data_will_be_downloaded_in_CSV_format() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_10");
//			logger.setDescription("To verify Table data will be downloaded in CSV format");
//			status = workspaceAuditConsumpAIPage.To_verify_Table_data_will_be_downloaded_in_CSV_format();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify Table data will be downloaded in CSV format");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify Table data will be downloaded in CSV format", e);
//		}
//	}
//
//	public void To_verify_export_data_synced_with_the_table_data_in_the_UI() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_11");
//			logger.setDescription("To verify export data synced with the table data in the UI");
//			status = workspaceAuditConsumpAIPage.To_verify_export_data_synced_with_the_table_data_in_the_UI();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify export data synced with the table data in the UI");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify export data synced with the table data in the UI", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_data_Visualization() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_12");
//			logger.setDescription("To verify user able to view the data Visualization");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_data_Visualization();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the data Visualization");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the data Visualization", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Consumption_data_using_the_Widgets()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_13");
//			logger.setDescription("To verify user able to view the Consumption data using the Widgets");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Consumption_data_using_the_Widgets();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Consumption data using the Widgets");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Consumption data using the Widgets", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Consumption_data_using_the_line_charts()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_14");
//			logger.setDescription("To verify user able to view the Consumption data using the line charts");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Consumption_data_using_the_line_charts();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Consumption data using the line charts");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Consumption data using the line charts", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Consumption_data_using_the_table()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_15");
//			logger.setDescription("To verify user able to view the Consumption data using the table");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Consumption_data_using_the_table();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Consumption data using the table");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Consumption data using the table", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_filter_as_date_Workspace_and_LLM_at_the_page()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_16");
//			logger.setDescription("To verify user able to view the filter as date_Workspace_and_LLM_at the page");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_filter_as_date_Workspace_and_LLM_at_the_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the filter as date_Workspace_and_LLM_at the page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the filter as date_Workspace_and_LLM_at the page",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Select_date_label_date_picker()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_17");
//			logger.setDescription("To verify user able to view the Select date label date picker");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Select_date_label_date_picker();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Select date label date picker");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Select date label date picker", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Select_Workspace_labeled_dropdown()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_18");
//			logger.setDescription("To verify user able to view the Select Workspace labeled dropdown");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Select_Workspace_labeled_dropdown();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Select Workspace labeled dropdown");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Select Workspace labeled dropdown", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Select_LLM_labeled_dropdown() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_19");
//			logger.setDescription("To verify user able to view the Select LLM labeled dropdown");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Select_LLM_labeled_dropdown();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Select LLM labeled dropdown");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Select LLM labeled dropdown", e);
//		}
//	}
//
//	public void To_verify_user_able_to_choose_different_rate_range() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_20");
//			logger.setDescription("To verify user able to choose different rate range");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_choose_different_rate_range();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to choose different rate range");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to choose different rate range", e);
//		}
//	}
//
//	public void To_verify_user_able_to_select_the_Multiple_workspace_() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_21");
//			logger.setDescription("To verify user able to select the Multiple workspace");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_select_the_Multiple_workspace_();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to select the Multiple workspace");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to select the Multiple workspace", e);
//		}
//	}
//
//	public void To_verify_user_able_to_select_the_Multiple_LLM_models() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_22");
//			logger.setDescription("To verify user able to select the Multiple LLM models");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_select_the_Multiple_LLM_models();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to select the Multiple LLM models");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to select the Multiple LLM models", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_default_duration_of_date_selection_is_1_Week()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_23");
//			logger.setDescription("To verify user able to view the default duration of date selection is 1 Week");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_default_duration_of_date_selection_is_1_Week();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the default duration of date selection is 1 Week");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the default duration of date selection is 1 Week",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_workspace_is_selected_with_All_Values_selected_in_Workspace_drodown()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_24");
//			logger.setDescription(
//					"To verify user able to view workspace is selected with All Values selected in Workspace drodown");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_workspace_is_selected_with_All_Values_selected_in_Workspace_drodown();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view workspace is selected with All Values selected in Workspace drodown");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view workspace is selected with All Values selected in Workspace drodown",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_LLM_is_selected_with_All_Values_selected_in_LLM_Dropdown()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_25");
//			logger.setDescription(
//					"To verify user able to view the LLM is selected with All Values selected in LLM Dropdown");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_LLM_is_selected_with_All_Values_selected_in_LLM_Dropdown();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the LLM is selected with All Values selected in LLM Dropdown");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the LLM is selected with All Values selected in LLM Dropdown", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Data_Parameter_dropdown() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_26");
//			logger.setDescription("To verify user able to view the Data Parameter dropdown");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Data_Parameter_dropdown();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Data Parameter dropdown");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Data Parameter dropdown", e);
//		}
//	}
//
//	public void To_verify_user_able_to_click_on_the_Data_Parameter_dropdown() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_27");
//			logger.setDescription("To verify user able to click on the Data Parameter dropdown");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_click_on_the_Data_Parameter_dropdown();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to click on the Data Parameter dropdown");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to click on the Data Parameter dropdown", e);
//		}
//	}
//
//	public void To_verify_user_able_to_choose_the_Data_Parameter_from_the_dropdown_with_1_API_call_2_Token_Usage()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_28");
//			logger.setDescription(
//					"To verify user able to choose the Data Parameter from the dropdown with 1_API call 2_Token Usage");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_choose_the_Data_Parameter_from_the_dropdown_with_1_API_call_2_Token_Usage();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to choose the Data Parameter from the dropdown with 1_API call 2_Token Usage");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to choose the Data Parameter from the dropdown with 1_API call 2_Token Usage",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_choose_the_value_from_dropdown_single_select()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_29");
//			logger.setDescription("To verify user able to choose the value from dropdown single select");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_choose_the_value_from_dropdown_single_select();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to choose the value from dropdown single select");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to choose the value from dropdown single select", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Apply_Button() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_30");
//			logger.setDescription("To verify user able to view the Apply Button");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Apply_Button();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Apply Button");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Apply Button", e);
//		}
//	}
//
//	public void To_verify_user_able_to_click_on_the_Apply_Button() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_31");
//			logger.setDescription("To verify user able to click on the Apply Button");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_click_on_the_Apply_Button();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to click on the Apply Button");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to click on the Apply Button", e);
//		}
//	}
//
//	public void To_verify_user_chart_and_parameter_is_shown_based_on_the_Applied_parameter_values()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_32");
//			logger.setDescription("To verify user chart and parameter is shown based on the Applied parameter values");
//			status = workspaceAuditConsumpAIPage.To_verify_user_chart_and_parameter_is_shown_based_on_the_Applied_parameter_values();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user chart and parameter is shown based on the Applied parameter values");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user chart and parameter is shown based on the Applied parameter values", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Export_button() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_33");
//			logger.setDescription("To verify user able to view the Export button");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Export_button();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Export button");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Export button", e);
//		}
//	}
//
//	public void To_verify_user_able_to_click_on_the_Export_button() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_34");
//			logger.setDescription("To verify user able to click on the Export button");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_click_on_the_Export_button();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to click on the Export button");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to click on the Export button", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_exported_file_() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_35");
//			logger.setDescription("To verify user able to view the exported file");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_exported_file_();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the exported file");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the exported file", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_exported_file_in_CSV_format() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_36");
//			logger.setDescription("To verify user able to view the exported file in CSV format");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_exported_file_in_CSV_format();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the exported file in CSV format");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the exported file in CSV format", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_two_widgets_as_Total_LLM_API_Calls_and_Total_LLM_Tokens_Consumed()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_37");
//			logger.setDescription(
//					"To verify user able to view two widgets as Total LLM API Calls and Total LLM Tokens Consumed");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_two_widgets_as_Total_LLM_API_Calls_and_Total_LLM_Tokens_Consumed();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view two widgets as Total LLM API Calls and Total LLM Tokens Consumed");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view two widgets as Total LLM API Calls and Total LLM Tokens Consumed", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_two_widgets_as_Total_LLM_API_Calls_and_Total_LLM_Tokens_Consumed_with_counts()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_38");
//			logger.setDescription(
//					"To verify user able to view two widgets as Total LLM API Calls and Total LLM Tokens Consumed with counts");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_two_widgets_as_Total_LLM_API_Calls_and_Total_LLM_Tokens_Consumed_with_counts();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view two widgets as Total LLM API Calls and Total LLM Tokens Consumed with counts");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify u	ser able to view two widgets as Total LLM API Calls and Total LLM Tokens Consumed with counts",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Chart_in_the_Consumption_Trend()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_39");
//			logger.setDescription("To verify user able to view the Chart in the Consumption Trend");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Chart_in_the_Consumption_Trend();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Chart in the Consumption Trend");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Chart in the Consumption Trend", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Y_Axis_in_the_No_of_API_Calls()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_40");
//			logger.setDescription("To verify user able to view the Y_Axis in the No of API Calls");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Y_Axis_in_the_No_of_API_Calls();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Y_Axis in the No of API Calls");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Y_Axis in the No of API Calls", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_X_Axis_in_the_Date_range_selected()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_41");
//			logger.setDescription("To verify user able to view the X_Axis in the Date range selected");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_X_Axis_in_the_Date_range_selected();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the X_Axis in the Date range selected");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the X_Axis in the Date range selected", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_trend_for_API_Call_Token_Usage_for_a_selected_timeline()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_42");
//			logger.setDescription(
//					"To verify user able to view the trend for API Call_Token Usage for a selected timeline");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_trend_for_API_Call_Token_Usage_for_a_selected_timeline();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the trend for API Call_Token Usage for a selected timeline");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the trend for API Call_Token Usage for a selected timeline", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Data_Parameter_filter_is_applicable_for_this_line_chart()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_43");
//			logger.setDescription(
//					"To verify user able to view Data Parameter filter is applicable for this line chart");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Data_Parameter_filter_is_applicable_for_this_line_chart();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Data Parameter filter is applicable for this line chart");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Data Parameter filter is applicable for this line chart", e);
//		}
//	}
//
//	public void To_verify_Y_axis_will_change_based_on_the_selected_filter_Filter_single_select_option_1_API_call_2_Token_Usage()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_44");
//			logger.setDescription(
//					"To verify Y axis will change based on the selected filter_Filter single select option 1_API call 2_Token Usage.");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_Y_axis_will_change_based_on_the_selected_filter_Filter_single_select_option_1_API_call_2_Token_Usage();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify Y axis will change based on the selected filter_Filter single select option 1_API call 2_Token Usage.");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify Y axis will change based on the selected filter_Filter single select option 1_API call 2_Token Usage.",
//					e);
//		}
//	}
//
//	public void To_verify_Data_in_line_charts_will_also_be_populated_based_on_selected_values_in_Date_Workspace_LLM_filter()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_45");
//			logger.setDescription(
//					"To verify Data in line charts will also be populated based on selected values in Date_Workspace_LLM filter");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_Data_in_line_charts_will_also_be_populated_based_on_selected_values_in_Date_Workspace_LLM_filter();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify Data in line charts will also be populated based on selected values in Date_Workspace_LLM filter");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify Data in line charts will also be populated based on selected values in Date_Workspace_LLM filter",
//					e);
//		}
//	}
//
//	public void To_verify_that_the_Line_Chart_correctly_shows_the_trend_for_API_Calls_based_on_the_selected_filters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_46");
//			logger.setDescription(
//					"To verify that the Line Chart correctly shows the trend for API Calls based on the selected filters");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_the_Line_Chart_correctly_shows_the_trend_for_API_Calls_based_on_the_selected_filters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that the Line Chart correctly shows the trend for API Calls based on the selected filters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that the Line Chart correctly shows the trend for API Calls based on the selected filters",
//					e);
//		}
//	}
//
//	public void To_verify_that_the_Line_Chart_correctly_shows_the_trend_for_Token_Usage_based_on_the_selected_filters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_47");
//			logger.setDescription(
//					"To verify that the Line Chart correctly shows the trend for Token Usage based on the selected filters");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_the_Line_Chart_correctly_shows_the_trend_for_Token_Usage_based_on_the_selected_filters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that the Line Chart correctly shows the trend for Token Usage based on the selected filters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that the Line Chart correctly shows the trend for Token Usage based on the selected filters",
//					e);
//		}
//	}
//
//	public void To_ensure_that_the_Line_Chart_updates_correctly_when_filters_are_changed()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_48");
//			logger.setDescription("To ensure that the Line Chart updates correctly when filters are changed");
//			status = workspaceAuditConsumpAIPage.To_ensure_that_the_Line_Chart_updates_correctly_when_filters_are_changed();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To ensure that the Line Chart updates correctly when filters are changed");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To ensure that the Line Chart updates correctly when filters are changed", e);
//		}
//	}
//
//	public void To_ensure_that_the_Line_Chart_displays_accurate_data_points_based_on_the_selected_filters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_49");
//			logger.setDescription(
//					"To ensure that the Line Chart displays accurate data points based on the selected filters");
//			status = workspaceAuditConsumpAIPage
//					.To_ensure_that_the_Line_Chart_displays_accurate_data_points_based_on_the_selected_filters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To ensure that the Line Chart displays accurate data points based on the selected filters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To ensure that the Line Chart displays accurate data points based on the selected filters", e);
//		}
//	}
//
//	public void To_ensure_that_the_Line_Chart_displays_accurate_trends_across_different_timeframes()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_50");
//			logger.setDescription("To ensure that the Line Chart displays accurate trends across different timeframes");
//			status = workspaceAuditConsumpAIPage.To_ensure_that_the_Line_Chart_displays_accurate_trends_across_different_timeframes();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To ensure that the Line Chart displays accurate trends across different timeframes");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To ensure that the Line Chart displays accurate trends across different timeframes", e);
//		}
//	}
//
//	public void To_ensure_that_the_Line_Chart_displays_an_appropriate_message_when_no_data_is_available_for_the_selected_filters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_51");
//			logger.setDescription(
//					"To ensure that the Line Chart displays an appropriate message when no data is available for the selected filters");
//			status = workspaceAuditConsumpAIPage
//					.To_ensure_that_the_Line_Chart_displays_an_appropriate_message_when_no_data_is_available_for_the_selected_filters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To ensure that the Line Chart displays an appropriate message when no data is available for the selected filters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To ensure that the Line Chart displays an appropriate message when no data is available for the selected filters",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Consumption_table() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_52");
//			logger.setDescription("To verify user able to view the Consumption table");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Consumption_table();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Consumption table");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Consumption table", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_consumption_table_with_Sr_No_Workspace_Name_LLM_Type_API_Call_Token_Date()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_53");
//			logger.setDescription(
//					"To verify user able to view the consumption table with Sr No_Workspace Name_LLM Type_API Call_Token_Date");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_consumption_table_with_Sr_No_Workspace_Name_LLM_Type_API_Call_Token_Date();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the consumption table with Sr No_Workspace Name_LLM Type_API Call_Token_Date");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the consumption table with Sr No_Workspace Name_LLM Type_API Call_Token_Date",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_50_data_per_page() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_54");
//			logger.setDescription("To verify user able to view the 50 data per page");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_50_data_per_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the 50 data per page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the 50 data per page", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_pagination_if_exceeds_more_than_50_data_per_page()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_55");
//			logger.setDescription("To verify user able to view the pagination if exceeds more than 50 data per page");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_pagination_if_exceeds_more_than_50_data_per_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the pagination if exceeds more than 50 data per page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the pagination if exceeds more than 50 data per page", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_data_is_changed_based_on_the_filter_values()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_56");
//			logger.setDescription("To verify user able to view the data is changed based on the filter values");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_data_is_changed_based_on_the_filter_values();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the data is changed based on the filter values");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the data is changed based on the filter values", e);
//		}
//	}
//
//	public void To_verify_exported_Table_columns_in_csv_format_should_be_synced_with_the_UI()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_57");
//			logger.setDescription("To verify exported Table columns in csv format should be synced with the UI");
//			status = workspaceAuditConsumpAIPage.To_verify_exported_Table_columns_in_csv_format_should_be_synced_with_the_UI();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify exported Table columns in csv format should be synced with the UI");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify exported Table columns in csv format should be synced with the UI",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Widget_for_API_Call__Token_Consumed()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_58");
//			logger.setDescription("To verify user able to view Widget for API Call__Token Consumed");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Widget_for_API_Call__Token_Consumed();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view Widget for API Call__Token Consumed");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view Widget for API Call__Token Consumed", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_aggregate_count_of_usage_based_on_selected_filters_present_at_page_level_in_the_Widget()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_59");
//			logger.setDescription(
//					"To verify user able to view aggregate count of usage based on selected filters present at page level in the Widget");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_aggregate_count_of_usage_based_on_selected_filters_present_at_page_level_in_the_Widget();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view aggregate count of usage based on selected filters present at page level in the Widget");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view aggregate count of usage based on selected filters present at page level in the Widget",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_widget_for_API_Call_Token_Consumed_based_on_the_filtered_data_range()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_60");
//			logger.setDescription(
//					"To verify user able to view widget for API Call_Token Consumed based on the filtered data range");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_widget_for_API_Call_Token_Consumed_based_on_the_filtered_data_range();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view widget for API Call_Token Consumed based on the filtered data range");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view widget for API Call_Token Consumed based on the filtered data range",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Consumption_Trend_Line_Chart()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_61");
//			logger.setDescription("To verify user able to view the Consumption Trend Line Chart");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Consumption_Trend_Line_Chart();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Consumption Trend Line Chart");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Consumption Trend Line Chart", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Y_axis_name_value_will_populate_based_on_selected_value_in_data_parameter_Ex_for_Token_Usage_Data_parameter_Y_axis_name_will_be_No_of_Token_Used()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_62");
//			logger.setDescription(
//					"To verify user able to view Y axis name_value will populate based on selected value in data parameter_Ex_for_Token Usage_Data parameter Y axis name will be No of Token Used");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Y_axis_name_value_will_populate_based_on_selected_value_in_data_parameter_Ex_for_Token_Usage_Data_parameter_Y_axis_name_will_be_No_of_Token_Used();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Y axis name_value will populate based on selected value in data parameter_Ex_for_Token Usage_Data parameter Y axis name will be No of Token Used");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Y axis name_value will populate based on selected value in data parameter_Ex_for_Token Usage_Data parameter Y axis name will be No of Token Used",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_values_shown_on_line_chart_will_be_the_aggregated_value_for_all_the_selected_filters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_63");
//			logger.setDescription(
//					"To verify user able to view values shown on line chart will be the aggregated value for all the selected filters");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_values_shown_on_line_chart_will_be_the_aggregated_value_for_all_the_selected_filters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view values shown on line chart will be the aggregated value for all the selected filters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view values shown on line chart will be the aggregated value for all the selected filters",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Consumption_Data_Table() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_64");
//			logger.setDescription("To verify user able to view Consumption Data Table");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Consumption_Data_Table();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view Consumption Data Table");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view Consumption Data Table", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Consumption_Data_Table_for_each_training_we_will_record_following_fields_in_the_table()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_65");
//			logger.setDescription(
//					"To verify user able to view Consumption Data Table for each training we will record following fields in the table");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Consumption_Data_Table_for_each_training_we_will_record_following_fields_in_the_table();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Consumption Data Table for each training we will record following fields in the table");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Consumption Data Table for each training we will record following fields in the table",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Table_headers_as_Sr_No_Workspace_LLM_Type_API_Call_Token_Date()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_66");
//			logger.setDescription(
//					"To verify user able to view Table headers as Sr No_Workspace_LLM Type_API Call_Token_Date");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Table_headers_as_Sr_No_Workspace_LLM_Type_API_Call_Token_Date();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Table headers as Sr No_Workspace_LLM Type_API Call_Token_Date");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Table headers as Sr No_Workspace_LLM Type_API Call_Token_Date", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_pagination_for_table_data_if_it_exceeds_Maximum_of_50_entry_on_single_page()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_67");
//			logger.setDescription(
//					"To verify user able to view pagination for table data if it exceeds Maximum of 50 entry on single page");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_pagination_for_table_data_if_it_exceeds_Maximum_of_50_entry_on_single_page();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view pagination for table data if it exceeds Maximum of 50 entry on single page");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view pagination for table data if it exceeds Maximum of 50 entry on single page",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_navigate_to_in_a_condition_Where_no_workspace_AI_journey_is_created()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_68");
//			logger.setDescription(
//					"To verify user able to navigate to in a condition Where no workspace_AI journey is created");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_navigate_to_in_a_condition_Where_no_workspace_AI_journey_is_created();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to navigate to in a condition Where no workspace_AI journey is created");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to navigate to in a condition Where no workspace_AI journey is created", e);
//		}
//	}
//
//	public void To_verify_Widget_will_show___in_both_widget() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_69");
//			logger.setDescription("To verify Widget will show _ in both widget");
//			status = workspaceAuditConsumpAIPage.To_verify_Widget_will_show___in_both_widget();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify Widget will show _ in both widget");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify Widget will show _ in both widget", e);
//		}
//	}
//
//	public void To_verify_Line_chart_shows_message_like_No_Data_Available_Please_create_Workspace_and_AI_journey_for_your_bot()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_70");
//			logger.setDescription(
//					"To verify Line chart shows message like No Data Available Please create Workspace and AI journey for your bot");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_Line_chart_shows_message_like_No_Data_Available_Please_create_Workspace_and_AI_journey_for_your_bot();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify Line chart shows message like No Data Available Please create Workspace and AI journey for your bot");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify Line chart shows message like No Data Available Please create Workspace and AI journey for your bot",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_table_with_message_as_No_Data_Available()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_71");
//			logger.setDescription("To verify user able to view the table: with message as No Data Available");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_table_with_message_as_No_Data_Available();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the table: with message as No Data Available");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the table: with message as No Data Available", e);
//		}
//	}
//
//	public void To_verify_user_able_to_navigate_to_in_a_condition_Where_workspace_AI_journey_is_created_but_no_consumption_available_for_selected_date_range()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_72");
//			logger.setDescription(
//					"To verify user able to navigate to in a condition Where workspace_AI journey is created but no consumption available for selected date range");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_navigate_to_in_a_condition_Where_workspace_AI_journey_is_created_but_no_consumption_available_for_selected_date_range();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to navigate to in a condition Where workspace_AI journey is created but no consumption available for selected date range");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to navigate to in a condition Where workspace_AI journey is created but no consumption available for selected date range",
//					e);
//		}
//	}
//
//	public void To_verify_Widget_will_Show_0_in_both_widget() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_73");
//			logger.setDescription("To verify Widget will Show 0 in both widget");
//			status = workspaceAuditConsumpAIPage.To_verify_Widget_will_Show_0_in_both_widget();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify Widget will Show 0 in both widget");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify Widget will Show 0 in both widget", e);
//		}
//	}
//
//	public void To_verify_Line_chart_shows_message_like_No_data_present_for_selected_date_range()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_74");
//			logger.setDescription("To verify Line chart shows message like No data present for selected date range");
//			status = workspaceAuditConsumpAIPage.To_verify_Line_chart_shows_message_like_No_data_present_for_selected_date_range();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify Line chart shows message like No data present for selected date range");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify Line chart shows message like No data present for selected date range", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_table_with_message_as_No_Data_Available_2()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_75");
//			logger.setDescription("To verify user able to view the table: with message as No Data Available");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_table_with_message_as_No_Data_Available();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the table: with message as No Data Available");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the table: with message as No Data Available", e);
//		}
//	}
//
//	public void To_verify_user_able_to_check_populate_correct_available_data_in_widget_line_chart_table_for_selected_filters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_76");
//			logger.setDescription(
//					"To verify user able to check populate correct available data in widget line chart_table for selected filters");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_check_populate_correct_available_data_in_widget_line_chart_table_for_selected_filters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to check populate correct available data in widget line chart_table for selected filters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to check populate correct available data in widget line chart_table for selected filters",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Export_table_data_in_csv_format()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_77");
//			logger.setDescription("To verify user able to view the Export table data in csv format");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Export_table_data_in_csv_format();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Export table data in csv format");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Export table data in csv format", e);
//		}
//	}
//
//	public void To_verify_user_able_to_Notify_user_when_no_data_is_available_for_selected_date_range()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_78");
//			logger.setDescription(
//					"To verify user able to Notify user when no data is available for selected date range");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_Notify_user_when_no_data_is_available_for_selected_date_range();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to Notify user when no data is available for selected date range");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to Notify user when no data is available for selected date range", e);
//		}
//	}
//
//	public void To_verify_user_able_to_Notify_user_when_no_workspace_AI_journey_is_created()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Consumption_79");
//			logger.setDescription("To verify user able to Notify user when no workspace_AI journey is created");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_Notify_user_when_no_workspace_AI_journey_is_created();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to Notify user when no workspace_AI journey is created");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to Notify user when no workspace_AI journey is created", e);
//		}
//	}

//	public void To_verify_user_able_to_view_the_Consumption_data() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_01");
//			logger.setDescription("To verify user able to view the Consumption data");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Consumption_data();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Consumption data");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Consumption data", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_parameters_as_1_project_id_2_org_id_3_date_IST_4_workspace_id_5_API_calls_6_tokens_7_type_of_llm()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_02");
//			logger.setDescription(
//					"To verify user able to view the parameters as_1_project id_2_org id_3_date_IST_4_workspace_id_5_API calls_6_tokens_7_type_of_llm");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_parameters_as_1_project_id_2_org_id_3_date_IST_4_workspace_id_5_API_calls_6_tokens_7_type_of_llm();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the parameters as_1_project id_2_org id_3_date_IST_4_workspace_id_5_API calls_6_tokens_7_type_of_llm");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the parameters as_1_project id_2_org id_3_date_IST_4_workspace_id_5_API calls_6_tokens_7_type_of_llm",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_captured_data_1_project_id_2_org_id_3_date_IST_4_workspace_id_5_API_calls_6_tokens_7_type_of_llm()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_03");
//			logger.setDescription(
//					"To verify user able to view the captured data_1_project id_2_org id_3_date_IST_4_workspace_id_5_API calls_6_tokens_7_type_of_llm");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_captured_data_1_project_id_2_org_id_3_date_IST_4_workspace_id_5_API_calls_6_tokens_7_type_of_llm();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the captured data_1_project id_2_org id_3_date_IST_4_workspace_id_5_API calls_6_tokens_7_type_of_llm");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the captured data_1_project id_2_org id_3_date_IST_4_workspace_id_5_API calls_6_tokens_7_type_of_llm",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_data_should_flow_to_Oracle_location_shared_below_on_a_daily_frequency()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_04");
//			logger.setDescription(
//					"To verify user able to view data should flow to Oracle location(shared below) on a daily frequency .");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_data_should_flow_to_Oracle_location_shared_below_on_a_daily_frequency();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view data should flow to Oracle location(shared below) on a daily frequency .");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view data should flow to Oracle location(shared below) on a daily frequency .",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_file_format_in_CSV() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_05");
//			logger.setDescription("To verify user able to view the file format in CSV");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_file_format_in_CSV();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the file format in CSV");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the file format in CSV", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_downloaded_files_populated_parameters()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_06");
//			logger.setDescription("To verify user able to view the downloaded files populated parameters");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_downloaded_files_populated_parameters();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the downloaded files populated parameters");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the downloaded files populated parameters", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_downloaded_files_populated_parameters_1_project_id_2_workspace_id_3_service_id_date_level_which_can_be_aggregated_by_Oracle_Team()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_07");
//			logger.setDescription(
//					"To verify user able to view the downloaded files populated parameters_1_project id_2_workspace id_3_service_id_date level_which can be aggregated by Oracle Team");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_downloaded_files_populated_parameters_1_project_id_2_workspace_id_3_service_id_date_level_which_can_be_aggregated_by_Oracle_Team();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the downloaded files populated parameters_1_project id_2_workspace id_3_service_id_date level_which can be aggregated by Oracle Team");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the downloaded files populated parameters_1_project id_2_workspace id_3_service_id_date level_which can be aggregated by Oracle Team",
//					e);
//		}
//	}
//
//	public void To_verify_some_fields_to_be_populated_from_AI() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_08");
//			logger.setDescription("To verify some fields to be populated from AI");
//			status = workspaceAuditConsumpAIPage.To_verify_some_fields_to_be_populated_from_AI();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify some fields to be populated from AI");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify some fields to be populated from AI", e);
//		}
//	}
//
//	public void To_verify_oracle_data_is_correct() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_09");
//			logger.setDescription("To verify oracle data is correct");
//			status = workspaceAuditConsumpAIPage.To_verify_oracle_data_is_correct();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify oracle data is correct");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify oracle data is correct", e);
//		}
//	}
//
//	public void To_verify_folder_structure_is_proper_as_per_PRD() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_10");
//			logger.setDescription("To verify folder structure is proper as per PRD");
//			status = workspaceAuditConsumpAIPage.To_verify_folder_structure_is_proper_as_per_PRD();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify folder structure is proper as per PRD");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify folder structure is proper as per PRD", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_billing_data_to_be_in_csv_format()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_11");
//			logger.setDescription("To verify user able to view the billing data to be in csv format");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_billing_data_to_be_in_csv_format();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the billing data to be in csv format");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the billing data to be in csv format", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_folder_is_added_under_new_date() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_12");
//			logger.setDescription("To verify user able to view folder is added under new date");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_folder_is_added_under_new_date();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view folder is added under new date");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view folder is added under new date", e);
//		}
//	}
//
//	public void To_verify_If_folder_structure_doesnt_exist_new_folder_will_be_created()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_13");
//			logger.setDescription("To verify If folder structure doesn’t exist new folder will be created");
//			status = workspaceAuditConsumpAIPage.To_verify_If_folder_structure_doesnt_exist_new_folder_will_be_created();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify If folder structure doesn’t exist new folder will be created");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify If folder structure doesn’t exist new folder will be created", e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_sent_for_AI_API_calls_made_during_design_time_training_the_content_for_a_specific_workspace_ID_and_project_ID()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_14");
//			logger.setDescription(
//					"To verify that consumption details are sent for AI API calls made during design_time (training the content) for a specific workspace ID and project ID");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_sent_for_AI_API_calls_made_during_design_time_training_the_content_for_a_specific_workspace_ID_and_project_ID();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are sent for AI API calls made during design_time (training the content) for a specific workspace ID and project ID");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are sent for AI API calls made during design_time (training the content) for a specific workspace ID and project ID",
//					e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_sent_for_AI_API_calls_made_during_run_time_for_a_specific_workspace_ID_and_project_ID()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_15");
//			logger.setDescription(
//					"To verify that consumption details are sent for AI API calls made during run_time for a specific workspace ID and project ID");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_sent_for_AI_API_calls_made_during_run_time_for_a_specific_workspace_ID_and_project_ID();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are sent for AI API calls made during run_time for a specific workspace ID and project ID");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are sent for AI API calls made during run_time for a specific workspace ID and project ID",
//					e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_not_sent_for_Multi_Lingual_API_translation_calls()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_16");
//			logger.setDescription(
//					"To verify that consumption details are not sent for Multi_Lingual API translation calls");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_not_sent_for_Multi_Lingual_API_translation_calls();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are not sent for Multi_Lingual API translation calls");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are not sent for Multi_Lingual API translation calls", e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_accurately_associated_with_the_correct_workspace_ID_and_project_ID()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_17");
//			logger.setDescription(
//					"To verify that consumption details are accurately associated with the correct workspace ID and project ID.");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_accurately_associated_with_the_correct_workspace_ID_and_project_ID();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are accurately associated with the correct workspace ID and project ID.");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are accurately associated with the correct workspace ID and project ID.",
//					e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_sent_for_multiple_AI_API_calls_made_in_both_design_time_and_run_time_within_the_same_workspace_and_project()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_18");
//			logger.setDescription(
//					"To verify that consumption details are sent for multiple AI API calls made in both design_time and run_time within the same workspace and project");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_sent_for_multiple_AI_API_calls_made_in_both_design_time_and_run_time_within_the_same_workspace_and_project();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are sent for multiple AI API calls made in both design_time and run_time within the same workspace and project");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are sent for multiple AI API calls made in both design_time and run_time within the same workspace and project",
//					e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_sent_correctly_when_switching_between_different_workspaces_within_the_same_project()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_19");
//			logger.setDescription(
//					"To verify that consumption details are sent correctly when switching between different workspaces within the same project");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_sent_correctly_when_switching_between_different_workspaces_within_the_same_project();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are sent correctly when switching between different workspaces within the same project");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are sent correctly when switching between different workspaces within the same project",
//					e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_sent_correctly_when_working_across_multiple_projects()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_20");
//			logger.setDescription(
//					"To verify that consumption details are sent correctly when working across multiple projects");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_sent_correctly_when_working_across_multiple_projects();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are sent correctly when working across multiple projects");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are sent correctly when working across multiple projects", e);
//		}
//	}
//
//	public void To_verify_the_format_and_content_of_the_consumption_details_sent_for_AI_API_calls()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_21");
//			logger.setDescription("To verify the format and content of the consumption details sent for AI API calls");
//			status = workspaceAuditConsumpAIPage.To_verify_the_format_and_content_of_the_consumption_details_sent_for_AI_API_calls();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify the format and content of the consumption details sent for AI API calls");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify the format and content of the consumption details sent for AI API calls", e);
//		}
//	}
//
//	public void To_verify_that_consumption_details_are_sent_in_real_time_or_within_an_acceptable_delay_after_the_AI_API_calls_are_made()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_22");
//			logger.setDescription(
//					"To verify that consumption details are sent in real_time or within an acceptable delay after the AI API calls are made");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_consumption_details_are_sent_in_real_time_or_within_an_acceptable_delay_after_the_AI_API_calls_are_made();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that consumption details are sent in real_time or within an acceptable delay after the AI API calls are made");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that consumption details are sent in real_time or within an acceptable delay after the AI API calls are made",
//					e);
//		}
//	}
//
//	public void To_verify_the_systems_behavior_when_an_AI_API_call_fails_during_design_time_or_run_time()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_23");
//			logger.setDescription(
//					"To verify the systems behavior when an AI API call fails during design_time or run_time");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_the_systems_behavior_when_an_AI_API_call_fails_during_design_time_or_run_time();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify the systems behavior when an AI API call fails during design_time or run_time");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify the systems behavior when an AI API call fails during design_time or run_time", e);
//		}
//	}
//
//	public void To_verify_that_historical_consumption_details_for_past_AI_API_calls_in_both_design_time_and_run_time_are_accessible_and_accurate()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_24");
//			logger.setDescription(
//					"To verify that historical consumption details for past AI API calls in both design_time and run_time are accessible and accurate");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_that_historical_consumption_details_for_past_AI_API_calls_in_both_design_time_and_run_time_are_accessible_and_accurate();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify that historical consumption details for past AI API calls in both design_time and run_time are accessible and accurate");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify that historical consumption details for past AI API calls in both design_time and run_time are accessible and accurate",
//					e);
//		}
//	}
//
//	public void To_verify_the_systems_performance_when_a_large_number_of_AI_API_calls_are_made_simultaneously_in_both_design_time_and_run_time()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_25");
//			logger.setDescription(
//					"To verify the systems performance when a large number of AI API calls are made simultaneously in both design_time and run_time");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_the_systems_performance_when_a_large_number_of_AI_API_calls_are_made_simultaneously_in_both_design_time_and_run_time();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify the systems performance when a large number of AI API calls are made simultaneously in both design_time and run_time");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify the systems performance when a large number of AI API calls are made simultaneously in both design_time and run_time",
//					e);
//		}
//	}
//
//	public void To_Verify_single_CSV_file_will_be_generated_with_IST_time() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_26");
//			logger.setDescription("To Verify single CSV file will be generated with IST time");
//			status = workspaceAuditConsumpAIPage.To_Verify_single_CSV_file_will_be_generated_with_IST_time();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To Verify single CSV file will be generated with IST time");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To Verify single CSV file will be generated with IST time", e);
//		}
//	}
//
//	public void To_Verify_Beta_Environment_will_also_be_associated_with_the_Project_ID()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_27");
//			logger.setDescription("To Verify Beta Environment will also be associated with the Project ID");
//			status = workspaceAuditConsumpAIPage.To_Verify_Beta_Environment_will_also_be_associated_with_the_Project_ID();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To Verify Beta Environment will also be associated with the Project ID");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To Verify Beta Environment will also be associated with the Project ID", e);
//		}
//	}
//
//	public void To_verify_consumption_populated_in_the_respective_consumption_ids()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_28");
//			logger.setDescription("To verify consumption populated in the respective consumption ids");
//			status = workspaceAuditConsumpAIPage.To_verify_consumption_populated_in_the_respective_consumption_ids();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify consumption populated in the respective consumption ids");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify consumption populated in the respective consumption ids", e);
//		}
//	}
//
//	public void To_verify_Inference_request_time_would_be_considered_for_populating_the_Consumption_API()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("Billing_29");
//			logger.setDescription(
//					"To verify Inference request time would be considered for populating the Consumption API");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_Inference_request_time_would_be_considered_for_populating_the_Consumption_API();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify Inference request time would be considered for populating the Consumption API");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify Inference request time would be considered for populating the Consumption API", e);
//		}
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 40, description = "To verify user able to view the AI Tab in Analytics")
//	public void To_verify_user_able_to_view_the_AI_Tab_in_Analytics(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the AI Tab in Analytics");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_AI_Tab_in_Analytics(),
//				"To verify user able to view the AI Tab in Analytics", "AI_Analytics_Export_01", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 41, description = "To verify user able to view the Export button")
//	public void To_verify_user_able_to_view_the_Export_button_2(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the Export button");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Export_button(),
//				"To verify user able to view the AI Tab in Analytics", "AI_Analytics_Export_02", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 42, description = "To verify user able to click on the Export button")
//	public void To_verify_user_able_to_click_on_the_Export_button_2(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to click on the Export button");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_click_on_the_Export_button(),
//				"To verify user able to click on the Export button", "AI_Analytics_Export_03", context, test,
//				softAssert);
//	}

//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 43, description = "To verify user able to view the downloaded file")
//	public void To_verify_user_able_to_view_the_downloaded_file(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the downloaded file");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_downloaded_file(),
//				"To verify user able to view the downloaded file", "AI_Analytics_Export_04", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 44, description = "To verify user able to view downloaded file in excel")
//	public void To_verify_user_able_to_view_downloaded_file_in_excel(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view downloaded file in excel");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_downloaded_file_in_excel(),
//				"To verify user able to view downloaded file in excel", "AI_Analytics_Export_05", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 46, description = "To verify user able to download the analytics file")
//	public void To_verify_user_able_to_download_the_analytics_file(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to download the analytics file");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_download_the_analytics_file(),
//				"To verify user able to download the analytics file", "AI_Analytics_Export_06", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 47, description = "To verify user able to download the analytics file multiple times")
//	public void To_verify_user_able_to_download_the_analytics_file_multiple_times(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to download the analytics file multiple times");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_download_the_analytics_file_multiple_times(),
//				"To verify user able to download the analytics file multiple times", "AI_Analytics_Export_07", context,
//				test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 48, description = "To verify user able to view the Export Data popup")
//	public void To_verify_user_able_to_view_the_Export_Data_popup(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the Export Data popup");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Export_Data_popup(),
//				"To verify user able to view the Export Data popup", "AI_Analytics_Export_08", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 49, description = "To verify user able to view Export data for the range field in the popup")
//	public void To_verify_user_able_to_view_Export_data_for_the_range_field_in_the_popup(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view Export data for the range field in the popup");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Export_data_for_the_range_field_in_the_popup(),
//				"To verify user able to view Export data for the range field in the popup", "AI_Analytics_Export_09",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 50, description = "To verify user able to view the selected date range which is selected in the Date picker while export")
//	public void To_verify_user_able_to_view_the_selected_date_range_which_is_selected_in_the_Date_picker_while_export(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify user able to view the selected date range which is selected in the Date picker while export");
//		verifyAssertion(workspaceAuditConsumpAIPage
//				.To_verify_user_able_to_view_the_selected_date_range_which_is_selected_in_the_Date_picker_while_export(),
//				"To verify user able to view the selected date range which is selected in the Date picker while export",
//				"AI_Analytics_Export_10", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 51, description = "To verify user able to view the File name field")
//	public void To_verify_user_able_to_view_the_File_name_field(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the File name field");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_File_name_field(),
//				"To verify user able to view the File name field", "AI_Analytics_Export_11", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 52, description = "To verify user able to enter the File Name field")
//	public void To_verify_user_able_to_enter_the_File_Name_field(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to enter the File Name field");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_enter_the_File_Name_field(),
//				"To verify user able to enter the File Name field", "AI_Analytics_Export_12", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 53, description = "To verify user able to enter the minimum character field")
//	public void To_verify_user_able_to_enter_the_minimum_character_field(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to enter the minimum character field");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_enter_the_minimum_character_field(),
//				"To verify user able to enter the minimum character field", "AI_Analytics_Export_13", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 54, description = "To verify user able to enter the maximum character field")
//	public void To_verify_user_able_to_enter_the_maximum_character_field(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to enter the maximum character field");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_enter_the_maximum_character_field(),
//				"To verify user able to enter the maximum character field", "AI_Analytics_Export_14", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 55, description = "To verify user able to view error message when enters above the minimum character field")
//	public void To_verify_user_able_to_view_error_message_when_enters_above_the_minimum_character_field(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify user able to view error message when enters above the minimum character field");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_error_message_when_enters_above_the_minimum_character_field(),
//				"To verify user able to view error message when enters above the minimum character field",
//				"AI_Analytics_Export_15", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 56, description = "To verify user able to view error message when enters above the maximum character field")
//	public void To_verify_user_able_to_view_error_message_when_enters_above_the_maximum_character_field(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify user able to view error message when enters above the maximum character field");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_error_message_when_enters_above_the_maximum_character_field(),
//				"To verify user able to view error message when enters above the maximum character field",
//				"AI_Analytics_Export_16", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 57, description = "To verify user able to view error message if user enters empty character in the File Name field")
//	public void To_verify_user_able_to_view_error_message_if_user_enters_empty_character_in_the_File_Name_field(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify user able to view error message if user enters empty character in the File Name field");
//		verifyAssertion(workspaceAuditConsumpAIPage
//				.To_verify_user_able_to_view_error_message_if_user_enters_empty_character_in_the_File_Name_field(),
//				"To verify user able to view error message if user enters empty character in the File Name field",
//				"AI_Analytics_Export_17", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 58, description = "To verify user able to view View Export Summary links in the Export popup")
//	public void To_verify_user_able_to_view_View_Export_Summary_links_in_the_Export_popup(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view View Export Summary links in the Export popup");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage.To_verify_user_able_to_view_View_Export_Summary_links_in_the_Export_popup(),
//				"To verify user able to view View Export Summary links in the Export popup", "AI_Analytics_Export_18",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 59, description = "To verify user able to click View Export Summary links in the Export popup")
//	public void To_verify_user_able_to_click_View_Export_Summary_links_in_the_Export_popup(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to click View Export Summary links in the Export popup");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_click_View_Export_Summary_links_in_the_Export_popup(),
//				"To verify user able to click View Export Summary links in the Export popup", "AI_Analytics_Export_19",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 60, description = "To verify user able to view the Export Summary Page")
//	public void To_verify_user_able_to_view_the_Export_Summary_Page(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the Export Summary Page");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Export_Summary_Page(),
//				"To verify user able to view the Export Summary Page", "AI_Analytics_Export_20", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 61, description = "To verify user able to view AI summary details in the Export  Summary  Page")
//	public void To_verify_user_able_to_view_AI_summary_details_in_the_Export__Summary__Page(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view AI summary details in the Export  Summary  Page");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_AI_summary_details_in_the_Export__Summary__Page(),
//				"To verify user able to view AI summary details in the Export  Summary  Page", "AI_Analytics_Export_21",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 62, description = "To verify user able to view the Summary headers as_1_SNo_2_File Name_3_Date Range_4_Previous Data_5_Created On_6_Expiry Date")
//	public void To_verify_user_able_to_view_the_Summary_headers_as_1_SNo_2_File_Name_3_Date_Range_4_Previous_Data_5_Created_On_6_Expiry_Date(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify user able to view the Summary headers as_1_SNo_2_File Name_3_Date Range_4_Previous Data_5_Created On_6_Expiry Date");
//		verifyAssertion(workspaceAuditConsumpAIPage
//				.To_verify_user_able_to_view_the_Summary_headers_as_1_SNo_2_File_Name_3_Date_Range_4_Previous_Data_5_Created_On_6_Expiry_Date(),
//				"To verify user able to view the Summary headers as_1_SNo_2_File Name_3_Date Range_4_Previous Data_5_Created On_6_Expiry Date",
//				"AI_Analytics_Export_22", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 63, description = "To verify user able to view the download option")
//	public void To_verify_user_able_to_view_the_download_option(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify user able to view the download option");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_download_option(),
//				"To verify user able to view the download option", "AI_Analytics_Export_23", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 64, description = "To verify user able to view the exported file consist of different tabs for each section")
//	public void To_verify_user_able_to_view_the_exported_file_consist_of_different_tabs_for_each_section(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify user able to view the exported file consist of different tabs for each section");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_the_exported_file_consist_of_different_tabs_for_each_section(),
//				"To verify user able to view the exported file consist of different tabs for each section",
//				"AI_Analytics_Export_24", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 65, description = "To verify Total Utterances is displayed in separate tabs")
//	public void To_verify_Total_Utterances_is_displayed_in_separate_tabs(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify Total Utterances is displayed in separate tabs");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_Total_Utterances_is_displayed_in_separate_tabs(),
//				"To verify Total Utterances is displayed in separate tabs", "AI_Analytics_Export_25", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 66, description = "To verify FAQ Utterances is displayed in the separate tabs")
//	public void To_verify_FAQ_Utterances_is_displayed_in_the_separate_tabs(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify FAQ Utterances is displayed in the separate tabs");
//		verifyAssertion(workspaceAuditConsumpAIPage.To_verify_FAQ_Utterances_is_displayed_in_the_separate_tabs(),
//				"To verify FAQ Utterances is displayed in the separate tabs", "AI_Analytics_Export_26", context, test,
//				softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 67, description = "To verify Product Search Q&A Utterances is displayed in the separate tabs")
//	public void To_verify_Product_Search_Q_A_Utterances_is_displayed_in_the_separate_tabs(ITestContext context)
//			throws InterruptedException, IOException {
//		test = extent.createTest("To verify Product Search Q&A Utterances is displayed in the separate tabs");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage.To_verify_Product_Search_Q_A_Utterances_is_displayed_in_the_separate_tabs(),
//				"To verify Product Search Q&A Utterances is displayed in the separate tabs", "AI_Analytics_Export_27",
//				context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 68, description = "To verify user able to view Date Range_2024_06_13_2024_06_20 in the Total utterances tab")
//	public void To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_Total_utterances_tab(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent
//				.createTest("To verify user able to view Date Range_2024_06_13_2024_06_20 in the Total utterances tab");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_Total_utterances_tab(),
//				"To verify user able to view Date Range_2024_06_13_2024_06_20 in the Total utterances tab",
//				"AI_Analytics_Export_28", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 69, description = "To verify user able to view Total Utterances data count table in the Total utterances tab")
//	public void To_verify_user_able_to_view_Total_Utterances_data_count_table_in_the_Total_utterances_tab(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify user able to view Total Utterances data count table in the Total utterances tab");
//		verifyAssertion(
//				workspaceAuditConsumpAIPage
//						.To_verify_user_able_to_view_Total_Utterances_data_count_table_in_the_Total_utterances_tab(),
//				"To verify user able to view Total Utterances data count table in the Total utterances tab",
//				"AI_Analytics_Export_29", context, test, softAssert);
//	}
//
//	@Test(groups = { "Sanity",
//			"Regression" }, priority = 70, description = "To verify user able to view Channel List,Journey List,Workspace List in the Total utterances tab")
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_Total_utterances_tab(
//			ITestContext context) throws InterruptedException, IOException {
//		test = extent.createTest(
//				"To verify user able to view Channel List,Journey List,Workspace List in the Total utterances tab");
//		verifyAssertion(workspaceAuditConsumpAIPage
//				.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_Total_utterances_tab(),
//				"To verify user able to view Channel List,Journey List,Workspace List in the Total utterances tab",
//				"AI_Analytics_Export_30", context, test, softAssert);
//	}

//	public void To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_TOTAL_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_31");
//			logger.setDescription(
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the TOTAL UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_TOTAL_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the TOTAL UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the TOTAL UTTERANCES TABLE tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Total_Utterances_table_in_the_TOTAL_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_32");
//			logger.setDescription(
//					"To verify user able to view Total Utterances table in the TOTAL UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Total_Utterances_table_in_the_TOTAL_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Total Utterances table in the TOTAL UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Total Utterances table in the TOTAL UTTERANCES TABLE tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_TOTAL_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_33");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List in the TOTAL UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_TOTAL_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List in the TOTAL UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List in the TOTAL UTTERANCES TABLE tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_FAQ_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_34");
//			logger.setDescription(
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the FAQ UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_FAQ_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the FAQ UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the FAQ UTTERANCES tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_FAQ_UTTERANCES_data_count_table_in_the_FAQ_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_35");
//			logger.setDescription(
//					"To verify user able to view FAQ UTTERANCES data count table in the FAQ UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_FAQ_UTTERANCES_data_count_table_in_the_FAQ_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view FAQ UTTERANCES data count table in the FAQ UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view FAQ UTTERANCES data count table in the FAQ UTTERANCES tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_FAQ_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_36");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List in the FAQ UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_FAQ_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List in the FAQ UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List in the FAQ UTTERANCES tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_FAQ_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_37");
//			logger.setDescription(
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the FAQ UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_FAQ_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the FAQ UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the FAQ UTTERANCES TABLE tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Total_Utterances_table_in_the_FAQ_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_38");
//			logger.setDescription("To verify user able to view Total Utterances table in the FAQ UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Total_Utterances_table_in_the_FAQ_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Total Utterances table in the FAQ UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Total Utterances table in the FAQ UTTERANCES TABLE tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_FAQ_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_39");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List in the FAQ UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_FAQ_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List in the FAQ UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List in the FAQ UTTERANCES TABLE tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_PS_Q_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_40");
//			logger.setDescription(
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the PS_Q UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_PS_Q_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the PS_Q UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the PS_Q UTTERANCES tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_PS_Q_UTTERANCES_data_count_table_in_the_PS_Q_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_41");
//			logger.setDescription(
//					"To verify user able to view PS_Q UTTERANCES data count table in the PS_Q UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_PS_Q_UTTERANCES_data_count_table_in_the_PS_Q_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view PS_Q UTTERANCES data count table in the PS_Q UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view PS_Q UTTERANCES data count table in the PS_Q UTTERANCES tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_PS_Q_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_42");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List in the PS_Q UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_PS_Q_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List in the PS_Q UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List in the PS_Q UTTERANCES tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_PS_Q_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_43");
//			logger.setDescription(
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the PS_Q UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_PS_Q_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the PS_Q UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Date Range_2024_06_13_2024_06_20 in the PS_Q UTTERANCES TABLE tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Total_Utterances_table_in_the_PS_Q_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_44");
//			logger.setDescription(
//					"To verify user able to view Total Utterances table in the PS_Q UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_Total_Utterances_table_in_the_PS_Q_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Total Utterances table in the PS_Q UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Total Utterances table in the PS_Q UTTERANCES TABLE tab", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_PS_Q_UTTERANCES_TABLE_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_45");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List in the PS_Q UTTERANCES TABLE tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_PS_Q_UTTERANCES_TABLE_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List in the PS_Q UTTERANCES TABLE tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List in the PS_Q UTTERANCES TABLE tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Metrics() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_46");
//			logger.setDescription("To verify user able to view the Metrics");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Metrics();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Metrics");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Metrics", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Total_Utterances_Identified_Intents_Unidentified_Intents_as_columns_in_the_TOTAL_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_47");
//			logger.setDescription(
//					"To verify user able to view the Total Utterances_Identified Intents_Unidentified Intents as columns in the TOTAL UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_Total_Utterances_Identified_Intents_Unidentified_Intents_as_columns_in_the_TOTAL_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the Total Utterances_Identified Intents_Unidentified Intents as columns in the TOTAL UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the Total Utterances_Identified Intents_Unidentified Intents as columns in the TOTAL UTTERANCES tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Intent_Triggered_Number_of_Times_Triggered_columns_in_the_TOTAL_UTTERANCES_TABLE()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_48");
//			logger.setDescription(
//					"To verify user able to view the Workspace Name_Journey Name_Intent Triggered_Number of Times Triggered columns in the TOTAL UTTERANCES TABLE");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Intent_Triggered_Number_of_Times_Triggered_columns_in_the_TOTAL_UTTERANCES_TABLE();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the Workspace Name_Journey Name_Intent Triggered_Number of Times Triggered columns in the TOTAL UTTERANCES TABLE");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the Workspace Name_Journey Name_Intent Triggered_Number of Times Triggered columns in the TOTAL UTTERANCES TABLE",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_TOTAL_UTTERANCES_TABLE()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_49");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the TOTAL UTTERANCES TABLE");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_TOTAL_UTTERANCES_TABLE();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the TOTAL UTTERANCES TABLE");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the TOTAL UTTERANCES TABLE",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Total_FAQ_Utterances_Answered_FAQ_Unanswered_FAQ_as_columns_in_the_FAQ_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_50");
//			logger.setDescription(
//					"To verify user able to view the Total FAQ Utterances_Answered FAQ_Unanswered FAQ as columns in the FAQ UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_Total_FAQ_Utterances_Answered_FAQ_Unanswered_FAQ_as_columns_in_the_FAQ_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the Total FAQ Utterances_Answered FAQ_Unanswered FAQ as columns in the FAQ UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the Total FAQ Utterances_Answered FAQ_Unanswered FAQ as columns in the FAQ UTTERANCES tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Content_Tag_Triggered_Number_of_Times_Triggered_columns_in_the_FAQ_UTTERANCES_TABLE()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_51");
//			logger.setDescription(
//					"To verify user able to view the Workspace Name_Journey Name_Content Tag Triggered_Number of Times Triggered columns in the FAQ UTTERANCES TABLE");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Content_Tag_Triggered_Number_of_Times_Triggered_columns_in_the_FAQ_UTTERANCES_TABLE();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the Workspace Name_Journey Name_Content Tag Triggered_Number of Times Triggered columns in the FAQ UTTERANCES TABLE");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the Workspace Name_Journey Name_Content Tag Triggered_Number of Times Triggered columns in the FAQ UTTERANCES TABLE",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_FAQ_UTTERANCES_TABLE()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_52");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the FAQ UTTERANCES TABLE");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_FAQ_UTTERANCES_TABLE();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the FAQ UTTERANCES TABLE");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the FAQ UTTERANCES TABLE",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Total_Product_Search_Query_Utterances_Answered_Unanswered_as_columns_in_the_PS_Q_UTTERANCES_tab()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_53");
//			logger.setDescription(
//					"To verify user able to view the Total Product Search_Query Utterances_Answered_Unanswered as columns in the PS_Q UTTERANCES tab");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_Total_Product_Search_Query_Utterances_Answered_Unanswered_as_columns_in_the_PS_Q_UTTERANCES_tab();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the Total Product Search_Query Utterances_Answered_Unanswered as columns in the PS_Q UTTERANCES tab");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the Total Product Search_Query Utterances_Answered_Unanswered as columns in the PS_Q UTTERANCES tab",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Content_Tag_Triggered_Number_of_Times_Triggered_columns_in_the_PS_Q_UTTERANCES_TABLE()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_54");
//			logger.setDescription(
//					"To verify user able to view the Workspace Name_Journey Name_Content Tag Triggered_Number of Times Triggered columns in the PS_Q UTTERANCES TABLE");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Content_Tag_Triggered_Number_of_Times_Triggered_columns_in_the_PS_Q_UTTERANCES_TABLE();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view the Workspace Name_Journey Name_Content Tag Triggered_Number of Times Triggered columns in the PS_Q UTTERANCES TABLE");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view the Workspace Name_Journey Name_Content Tag Triggered_Number of Times Triggered columns in the PS_Q UTTERANCES TABLE",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_PS_Q_UTTERANCES_TABLE()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_55");
//			logger.setDescription(
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the PS_Q UTTERANCES TABLE");
//			status = workspaceAuditConsumpAIPage
//					.To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_PS_Q_UTTERANCES_TABLE();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS,
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the PS_Q UTTERANCES TABLE");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL,
//					"To verify user able to view Channel List_Journey List_Workspace List columns in the PS_Q UTTERANCES TABLE",
//					e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_all_the_data_in_the_table_in_the_date_wise()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_56");
//			logger.setDescription("To verify user able to view all the data in the table in the date wise");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_all_the_data_in_the_table_in_the_date_wise();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view all the data in the table in the date wise");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view all the data in the table in the date wise", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_table_data_in_the_ascending_order()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_57");
//			logger.setDescription("To verify user able to view the table data in the ascending order");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_table_data_in_the_ascending_order();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the table data in the ascending order");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the table data in the ascending order", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_last_7_days_data_in_the_table() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_58");
//			logger.setDescription("To verify user able to view last 7 days data in the table");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_last_7_days_data_in_the_table();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view last 7 days data in the table");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view last 7 days data in the table", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_previous_data_is_not_inphase()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_59");
//			logger.setDescription("To verify user able to view the previous data is not inphase");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_previous_data_is_not_inphase();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the previous data is not inphase");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the previous data is not inphase", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Exported_Summary() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_60");
//			logger.setDescription("To verify user able to view the Exported Summary");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Exported_Summary();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Exported Summary");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Exported Summary", e);
//		}
//	}
//
//	public void To_verify_user_able_to_view_the_Exported_Summary_data() throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			logger = report.startTest("AI_Analytics_Export_61");
//			logger.setDescription("To verify user able to view the Exported Summary data");
//			status = workspaceAuditConsumpAIPage.To_verify_user_able_to_view_the_Exported_Summary_data();
//			Assert.assertEquals(status, true);
//			logger.log(LogStatus.PASS, "To verify user able to view the Exported Summary data");
//		} catch (AssertionError e) {
//			logger.log(LogStatus.FAIL, "To verify user able to view the Exported Summary data", e);
//		}
//	}

}

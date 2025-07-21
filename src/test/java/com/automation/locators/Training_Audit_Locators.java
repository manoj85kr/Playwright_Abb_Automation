package com.automation.locators;

import java.util.List;

public class Training_Audit_Locators {

	public static final String training_Audit_Icon = "//img[@src='https://gs-upload.gupshup.io/ai_autobot/monitoring/monitoring_btn.svg']";

	public static final String workspace_Audit_Tab = "//*[contains(text(),'Workspace Audit')]";

	public static final String llm_Consumptiont_Tab = "//*[contains(text(),'LLM Consumption')]";

	public static final String training_Audit_Side_Hug_Summary = "//h2[contains(text(),'Summary')]";

	public static final String validationCrossButton = "//*[@name='cross']";

	public static final String trainingAuditWorkspace = "//td/span[contains(text(),'%s')]";

	public static final String trainingAuditWorkspaceModule = "//tr/td[contains(text(),'Module')]/parent::tr/td[2]";

	public static final String trainingAuditWorkspaceTrainingDetails = "//tr/td[contains(text(),'Training Details')]/parent::tr/td[2]";

	public static final String trainingAuditWorkspaceTrainingStatus = "//tr/td[contains(text(),'Training Status')]/parent::tr/td[2]";

	public static final String listElementTrainingAuditWorkspaceFilesDeleteIcon = "//*[starts-with(@data-testid, 'autobot-file-chip')]";

	public static final String contentTabEditContent = "//*[contains(text(),'Edit Content')]";

	public static final String saveTrainDeletionConfirmationPopup = "//*[contains(text(),'Deletion of utterances can impact the intent identification.')]";

	public static final String saveTrainContentDeletionConfirmationPopup = "//*[contains(text(),'Deletion of Content and Website Links can impact the Bot response in AI Node.')]";

	public static final String saveTrainDeletionConfirmationPopupCancelButton = "//*[contains(text(),'Cancel')]";

	public static final String saveTrainDeletionConfirmationPopupConfirmButton = "//span[contains(text(),'Confirm')]";

	public static final String trainingAuditSideHugSummaryAuditInfo = "//*[contains(text(),'Audit Info')]";

	public static final String training_Audit_Side_Hug_Summary_Date = "//tr/td[contains(text(),'Date & Time')]/parent::tr/td[2]";

	public static final String training_Audit_Side_Hug_Summary_Audit_Info_Download_Icon = "//*[@name='download']";

	public static final String listElementTrainingHeaderName = "//thead/tr/th/span";

	public static final String trainingAuditTeachDataWorkspace = "//td[normalize-space(.)='Workspace:']/following-sibling::td[normalize-space(.)='%s']/ancestor::tr/following-sibling::tr//td[normalize-space(.)='Training Details:']/following-sibling::td[1]";

	public static final String training_Audit_Side_Hug_Summary_Audit_Info = "//*[contains(text(),'Audit Info')]";

	public static final String training_Audit_Side_Hug_Summary_Training_Status = "//tr/td[contains(text(),'Training Status')]/parent::tr/td[2]";

	public static final String viewTrainedLinksSearchBar = "//input[@name='searchValue']";

	public static final String training_Audit_Side_Hug_Summary_WorkspaceName = "//tr/td[contains(text(),'Workspace')]/parent::tr/td[2]";

	public static final String training_Audit_Side_Hug_Summary_Training_Details = "//tr/td[contains(text(),'Training Details')]/parent::tr/td[2]";

	public static final String training_Audit_Side_Hug_Summary_Utterance_Added = "//tr/td[contains(text(),'Utterance Added')]/parent::tr/td[2]";

	public static final String training_Audit_Side_Hug_Summary_Utterance_Edited_Deleted = "//tr/td[contains(text(),'Utterance Edited/Deleted')]/parent::tr/td[2]";

	// Teach xpaths

	public static final String teach_Screen_Tab = "//*[contains(text(),'Teach')]";

	public static final String teach_Add_Utterances_Field = "//input[@name='utteranceValue']";

	public static final String teach_Add_Utterances_Button = "//*[@data-testid='add_utterance_btn']";

	public static final String teach_Utterance_Added_SuccessFully_Message = "//*[contains(text(),'Utterance has been added successfully')]";

	public static final String teach_Trained_Utterances = "//*[contains(text(),'%s')]/parent::p/following-sibling::span";

	public static final String teach_Answer_Text_Field = "//label[contains(text(),'Answer')]/parent::div/div/input";

	public static final String teach_Generate_AI_Button = "//button[@data-testid='faq-generate-ai-button-testid']/span[contains(text(),'Generate AI Answer')]";

	// End of teach xpaths

	// Xpaths Workspace Auidt tab

	public static final String workspace_Audit_Date_Picker = "//input[@placeholder='MMM DD - MMM DD']";

	public static final String workspace_Audit_Select_Workspace = "//label[contains(text(), 'Select Workspace')]/parent::div/div/div";

	public static final String workspace_Audit_Training_Status = "//label[contains(text(),'Training Status')]/parent::div";

	public static final String workspace_Audit_Apply_Button = "//button/span[contains(text(),'Apply')]";

	public static final String workspace_Audit_Export_Button = "//button/span[contains(text(),'Export')]";

	public static final String workspace_Audit_Select_Workspace_Select_All_Option = "//*[contains(text(),'Select All')]";

	public static final String workspace_Audit_Table = "//table/thead";

	public static final String list_Element_Workspace_Audit_Table_Header = "//table/thead/tr/th";

	public static final String manage_Project = "//*[contains(text(),'Manage Project')]";

	public static final String manage_Project_General_tab = "//li[contains(text(),'General')]";

	public static final String manage_Project_General_Location_Edit_Icon = "//*[contains(text(),'Location:')]/parent::div/div[2]/span[2]";

	public static final String manage_Project_General_Time_Zone_Popup = "//h2[contains(text(),'Timezone Setting')]";

	public static final String manage_Project_General_Time_Zone_Dropdown = "//*[@id='general_timezones']";

	public static final String manage_Project_General_Time_Zone_Popup_Search_Field = "//*[@data-testid='manageproject-general-update-timezone-modal-searchbox']";

	public static final String manage_Time_Zone_values = "//li[contains(text(),'%s')]";

	public static final String manage_Project_Update_Time_Zone_Button = "//button/span[contains(text(),'Update Timezone')]";

	public static final String manage_Project_General_Time_Zone_Updated_Success_Message = "//*[contains(text(),'Timezone Updated Successfully')]";

	public static final String workspace_Audit_Calendar_Open = "//*[@name='calendar']";

	public static final String workspace_Audit_Calendar_Last_Month = "//*[contains(text(),'Last Month')]";

	public static final String workspace_Audit_Calendar_Apply_Button = "(//button/span[contains(text(),'Apply')])[1]";

	public static final String list_Element_Training_Audit_Record_Size = "//tbody/tr";

	public static final String list_Element_Training_Audit_Pagination = "//li/button";

	// End of Xpaths Workspace Auidt tab

	public static final String Export_Summary_Results_Counts = "//p[contains(text(),'Results')]";

	public static final String training_Audit_Export_Button = "//button/span[contains(text(),'Export')]";

	public static final String Export_Summary_Export_Button = "//button/span[contains(text(),'View Export Summary')]/parent::button/following-sibling::button/span[contains(text(),'Export')]";

	public static final String Export_Summary_Header_Title = "//p[contains(text(),'Export Summary')]";

	public static final String No_Export_Summary_Available = "//*[contains(text(),'No Export Summary Available')]";

	public static final String No_Export_Summary_Available_Sub_Text = "//*[contains(text(),'You have not exported any files or your previous exports have expired')]";

	public static final String training_Audit_Export_Popup_Header = "//h2[contains(text(),'Export Data')]";

	public static final String training_Audit_Export_File_Name = "//input[@name='fileName']";

	public static final String Export_Summary = "//button/span[contains(text(),'View Export Summary')]";

	public static final String export_Summary_CheckBox = "//input[@type='checkbox' and @value='%s']";

	public static final String exportSummaryDownloadIcon = "//*[contains(text(),'%s')]/parent::td/parent::tr/td[6]";

	public static final String training_Audit_Export_Export_Summary_LLM_Consumption_Table = "//*[@data-testid='export-summary-table-data-testid']/ancestor::div/span[contains(text(),'LLM Consumption')]";

	public static final String training_Audit_Export_Export_Summary_LLM_Workspace_Audit = "//*[@data-testid='export-summary-table-data-testid']/ancestor::div/span[contains(text(),'Workspace Audit')]";

	public static final String list_Element_Table_Order = "//*[@data-testid='export-summary-table-data-testid']/parent::div/parent::div/parent::div/span";

	public static final String list_Element_Table_header_In_Export_Summary = "(//thead/tr)[1]/th";

	public static final String Export_Summary_Page_Back_Button_Icon = "//*[@data-testid='autobot-icontitle-back-icon-testId']";

	public static final String Export_Summary_Table_View = "(//*[@data-testid='export-summary-table-data-testid']/table)[1]";

	public static final String Export_Summary_Table_View_Scrolling = "//*[@data-testid='export-summary-table-data-testid']";

	public static final String Export_Summary_Notification_Message = "//*[contains(text(),'Export file downloaded successfully.')]";

	public static final String entities_Edit_Icon = "//*[@data-testid='autobot-entity-edit-pencil-icon']";

}

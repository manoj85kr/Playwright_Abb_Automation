package com.automation.locators;

import java.util.List;

public class Generic_Workspace_Locators {

	// Content Tag Xpaths

	public static final String unified_Project_Drop_Down = "//*[@data-testid='sidebar-org-project-dropdown']";

	public static final String unified_Project_Bot_Studio = "//*[@data-testid='sidebar-menu-item-BOTS']";

	public static final String unified_Project_AI_Admin = "//*[@data-testid='sidebar-menu-item-BOTS_AI_ADMIN']";

	public static final String unified_Project_Create_New_WorkSpace_Home_Page = "//h2[normalize-space(text())='Workspace']";

	public static final String unified_Project_Create_Own_Message = "//p[contains(text(),'Create your own')]";

	public static final String createWorkspaceButton = "//button[@data-testid='autobot-create-cta-button']";

	public static final String modal_Title = "//*[@id='modal-title']";

	public static final String genericTemplate = "//*[@data-testid='create-new-workspace-btn']";

	public static final String commerceTemplate = "//*[contains(text(),'Use Template')]";

	public static final String createWorkspaceSuccessMessage = "//*[contains(@data-testid, 'success') or contains(@aria-label, 'success')]";

	public static final String createWorkspaceSuccessMessageToastCloseIcon = "//button[@aria-label='Close' and @title='Close']";

	public static final String workspaceEditIcon = "//*[@name='edit']";

	public static final String workspaceEditIconCheckIcon = "//*[@data-testid='autobot-workspace-name-edit-check-icon']";

	public static final String workspaceEditIconCloseIcon = "//*[@data-testid='autobot-workspace-name-edit-cross-icon']";

	public static final String workspaceEditField = "//*[@data-testid='autobot-workspace-name-edit-input']";

	public static final String workspaceNameChangeSuccessMessage = "//*[contains(text(),'Workspace name changed')]";

	public static final String workspaceNameChangeSuccessMessageToastClose = "//*[@data-testid='CloseIcon']";

	public static final String successMessageToastCloseButton = "//button[contains(@class, 'MuiIconButton-root') and @aria-label='Close']";

	public static final String moreThan30CharacterErrorMessage = "//*[contains(text(),'Please ensure the Name is within 30 characters')]";

	public static final String specialCharacterErrorMessage = "//*[contains(text(),'Please enter valid characters. Only alphanumeric, underscore, hyphen and brackets are allowed.')]";

	public static final String templateCloseButton = "//*[@data-testid='closeIcon-testid']";

	public static final String importExportFileUpload = "//input[@type='file'][contains(@accept,'.zip')]";

	public static final String create_New_WorkSpace_Save_Train = "//button/span[contains(text(),'Save & Train')]";

	public static final String importExportFileUploadSuccessModal = "//*[contains(text(),'Please click on')]";

	public static final String importExportFileUploadSuccessModalContinueButton = "//span[contains(text(),'Continue')]";

	public static final String workspace_Status = "//*[contains(text(),'Status')]/following-sibling::span";

	public static final String importExportFileMoreThan20LimitExceeded = "//*[contains(text(),'Maximum limit for Intent/Entity upload is exceeded.')]";

	public static final String workspaceCreationSucessMessage = "//*[contains(text(),'All changes are saved and trained successfully.')]";

	public static final String createDuplicateWorkspaceSuccessMessage = "//*[contains(text(),'Duplicate Workspace name, please add another name')]";

	public static final String workspaceNameBeforeEdit = "(//*[@data-testid='autobot-icontitle-back-icon-testId'])/following::p[1]";

	public static final String contentPage = "//*[contains(text(),'Content Folder')]";

	public static final String contentibutton = "(//span[contains(text(),'Content Tag')])/parent::div/span[2]";

	public static final String workspaceSelectContentTag = "//label[contains(text(),'Select Tag')]/following-sibling::div/div";

	public static final String listElementContentTag = "//*[@data-testid='undefined']";

	public static final String workspaceNameDropDownValues = "//*[@data-testid='undefined']";

	public static final String workspaceCreateNewContentTag = "//*[@data-testid='autobot-create-content-tag-button']";

	public static final String workspaceContentTagPrompt = "//*[@data-testid='Create-category-modal-title']";

	public static final String workspaceCreateNewContentTagPrompt_Cancel_Btn = "//*[@data-testid='ai_autobot_cancel_btn']";

	public static final String create_New_WorkSpace_Links = "//input[@name='links']";

	public static final String create_New_WorkSpace_Save_Train_Content_tag_Error_Message = "//p[contains(text(),'Please create a content tag')]";

	public static final String workspaceCreateNewContentTagPrompt_Create_Btn = "//*[@data-testid='create_category_modal_btn']";

	public static final String workspaceNewContentTagField = "//input[@name='categoryName']";

	public static final String contentTagEmptyValidationMessage = "//*[contains(text(),'Please ensure the content tag name has a minimum of 5 characters.')]";

	public static final String contentTag50CharacterValidationMessage = "//*[contains(text(),'Please ensure the content tag name has a maximum of 50 characters.')]";

	public static final String contentTagSpecialCharacterValidationMessage = "//*[contains(text(),'Invalid category name, only alphanumeric and -_. allowed')]";

	public static final String contentTagSuccessValidationMessage = "//*[contains(text(),'Content tag created successfully')]";

	public static final String contentTagMaximum20ValidationMessage = "//*[contains(text(),'Maximum limit exceeded for the resource. Please contact administrator.')]";

	public static final String contentTagDuplicateMessage = "//*[contains(text(),'ContentTag21 already exists.')]";

	public static final String ListElementdefaultWorkspaceContentTag = "//*[@data-testid='autobot-categories-create-btn']/parent::ul/li";

	// Files accordion locators
	public static final String fileuploadAccordionText = "(//div[contains(@class, 'MuiAccordionSummary-root')]//span[contains(@class, 'styles_title__lj9SX')])[2]";// "//*[contains(text(),'Files')]";

	// Files accordion container with aria-expanded attribute
	public static final String fileuploadAccordionContainer = "//div[contains(@class, 'MuiAccordionSummary-root') and .//span[contains(@class, 'styles_title__lj9SX') and contains(text(), 'Files')]]";

	// Files accordion expand/collapse button
	public static final String fileuploadAccordionButton = "//div[contains(@class, 'MuiAccordionSummary-root') and .//span[contains(@class, 'styles_title__lj9SX') and contains(text(), 'Files')]]";

	public static final String fileupload = "//input[@type='file'][contains(@accept,'application/pdf,text/csv,text/plain')]";

	public static final String fileuploadedfailedMessagePopUp = "//*[@data-testid='autobot-fileupload-fail-tooltip']";

	public static final String fileuploadedcountMessagePopUpClose = "//*[@data-testid='autobot-fileupload-close']";

	public static final String inputTextAccordionClick = "//span[contains(text(),'Text Input')]";

	public static final String inputTextfield = "//textarea[@data-testid='autobot-training-text-input']";

	public static final String inputTextReadOnlyAfterSave = "//*[@data-testid='autobot-training-text-read-value']";

	public static final String inputTextErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the text is within 15000 characters')]";

	public static final String btn_Edit_Content = "//button/span[contains(text(),'Edit Content')]";

	public static final String ListElementcontentTagListElement = "//*[@data-testid='undefined']";

	public static final String fileuploadAccordion = "//span[contains(text(),'Files')]/ancestor::div[@aria-expanded]";

	public static final String fileuploadedWaterMarkTextMessage = "//*[contains(text(),'Add multiple files - .pdf, .txt, .csv files,  up to 20 MB')]";

	public static final String fileuploadedMaximumFileUploadErrorMessage = "//*[contains(text(),'Maximum file upload limit of 20 is exceeded.')]";

	public static final String ListElementaddedFilesListCrossButton = "//*[@name='cross']";

	public static final String ListElementaddedFilesList = "//*[starts-with(@class, 'styles_chipItem')]";

	public static final String ListElementaddedFilesLists = "//*[@data-testid='autobot-file-chip-0']/parent::div/div";

	public static final String add_Files_Show_More_Less = "//*[@data-testid='autobot-chips-show-more-toggle-button']";

	public static final String fileuploadibutton = "(//*[@data-testid='autobot-icontitleInfo-tooltip-testid'])[6]";

	public static final String textInputAccordion = "//*[@data-testid='ai-autobot-text-accordion']";

	public static final String inputTextReadOnly = "//*[@data-testid='autobot-training-text-read-value']/parent::div/parent::div";

	public static final String workspaceSearch = "//input[@name='searchValue']";

	public static final String searchedWorkspace = "//div[@data-testid='autobot-custom-card']";

	public static final String savedURLlink = "//*[@data-testid='autobot-link-chip-0-text']";

	public static final String ListElementsavedFile = "//div[contains(@class, 'styles_footer_content_chips__F2foe')]/div";

	public static final String btn_Edit_Content_Attribute = "//*[@data-testid='save-&-train-content-btn']";

	public static final String edit_Save_Train = "//button/span[contains(text(),'Save & Train')]";

	public static final String CancelButton = "//button/span[contains(text(),'Cancel')]";

	public static final String saved_change_Message = "//*[contains(text(),'The changes made will not be saved')]";

	public static final String saved_change_Message_Yes_Button = "//*[contains(text(),'Yes')]";

	public static final String ListElementLinks_Add = "//*[@data-testid='autobot-link-chip-0-text']/parent::div/parent::div";

	public static final String ListElementAdded_Links_Count = "//*[@data-testid='autobot-link-chip-0-text']/parent::div/parent::div/div";

	public static final String ListElementadded_Links_List = "//*[@data-testid='autobot-link-chip-0-text']/parent::div/parent::div/div";

	public static final String special_Character_Instead_Of_SemiColon = "//*[contains(text(),'Invalid content exists in the request. Validate the added content before training.')]";

	public static final String linksExceeds20Urls = "//*[contains(text(),'Exceeded maximum URLs allowed. Please ensure upto 20 URLs are provided')]";

	public static final String create_New_WorkSpace_Links_Add = "//*[@data-testid='autobot-link-chip-0-text']";

	public static final String downloadLinksSuccessMessage = "//*[contains(text(),'file has been downloaded successfully')]";

	public static final String incorrect_URL_Error_Message = "//*[contains(text(),'Invalid website link, please ensure the URL is correct and has content in English.')]";

	public static final String downloadCSVSample = "//*[contains(text(),'Download CSV Sample')]";

	public static final String downloadCSVSampleSuccessMessage = "//*[contains(text(),'Sample CSV downloaded')]";

	// End of Content Tag Xpaths

	// Web Page Accordion

	public static final String maxDepthScrappingLabel_Dropdown = "//*[@data-testid='max-depth-scrapping-select-testid']";

	public static final String maxDepthScrappingLabel_i_button = "(//*[@data-testid='autobot-icontitleInfo-tooltip-testid'])[6]";

	public static final String ListElementmaxDepthScrappingLabel_Dropdown_Values = "//*[@data-testid='item-1-testid']/parent::ul/li";

	public static final String maxDepthScrappingLabel = "(//*[contains(text(),'Depth of Scraping')])[1]";

	public static final String donwloadUrlsLink = "//button/span[contains(text(),'Download URLs')]";

	public static final String failedScrappedDownloadLink = "//*[@data-testid='autobot-notification-toast-error']";

	public static final String failedErrorPromptCloseButton = "//*[@data-testid='closeIcon-testid']";

	public static final String downloadUrlNotification = "//*[@data-testid='autobot-notification-toast-success']";

	public static final String add_Links_Show_More_Less = "//button[@data-testid='autobot-links-show-more-toggle-button']";

	public static final String add_Links_Show_More_Less_Text = "(//button[@data-testid='autobot-links-show-more-toggle-button']/span)[1]";

	public static final String workspace_Status_Last_Training_Failed = "//*[contains(text(),'Last training failed')]";

	public static final String invalid_Links_Error_Message = "//*[contains(text(),'The entered URL is invalid. Please enter a valid URL.')]";

	public static final String Links_Remove_Icon = "//*[@data-testid='autobot-link-chip-0-delete-icon']";

	public static final String create_New_WorkSpace_Links_Add_Btn = "//button[@data-testid='autobot-link-add-button']";

	public static final String status_Inprogress_Toast_Message = "//*[contains(text(),'Your model training is ongoing')]";

	public static final String status_Inprogress_Toast_Message_Close_Icon = "//*[@data-testid='CloseIcon']";

	public static final String workspace_Training_Status_Success_Message = "//*[@data-testid='autobot-notification-toast-success-title']";

	public static final String maxDepthPageIncludeLabel = "//*[@data-testid='chip-text-field']/div/label[contains(text(),'Include')]";

	public static final String maxDepthPageExcludeLabel = "//*[@data-testid='chip-text-field']/div/label[contains(text(),'Exclude')]";

	public static final String maxDepthPageIncludeInput = "//*[@data-testid='chip-text-field']/div/label[contains(text(),'Include')]/parent::div/div/input";

	public static final String ListElementmaxDepthPageIncludeInputCount = "(//*[@data-testid='chip-text-field'])[1]/div/div/div/div";

	public static final String maxDepthPageExcludeInput = "//*[@data-testid='chip-text-field']/div/label[contains(text(),'Exclude')]/parent::div/div/input";

	public static final String urlDetectedErrorMessage = "//*[contains(text(),'Same URL detected in Include/Exclude/Website Links')]";

	public static final String Links50ExceedsErrorMessage = "//*[contains(text(),'The maximum limit of pages for Include/Exclude section is 10. Please review the section.')]";

	public static final String ListElementmaxDepthPageExcludeInputCount = "(//*[@data-testid='chip-text-field'])[2]/div/div/div/div";

	public static final String failedWorkspaceErrorMessage = "//*[contains(text(),'Unable to train %s workspace. Please check the errors')]";

	public static final String workspace_Failed_Warning_Icon = "//*[@name='warning']";

	public static final String list_Element_Workspace_Failed_Popup_Header_Text = "//th/span";

	public static final String workspace_Failed_Message_Popup_Okay_button = "//button/span[contains(text(),'Okay')]";

	public static final String list_Element_workspace_Failed_Message = "//tbody/tr";

	// End of WebPage Accordion

	// Teach Tab
	public static final String unified_Project_Teach_Tab = "//ul/div/li[contains(text(),'Teach')]";

	// End of Teach Tab

	// Intent Tab
	public static final String intentGenerateUtteranceButton = "//*[contains(text(),'Generate Utterances')]";

	public static final String intentGeneratedUtteranceText = "//*[@data-testid='ai_autobot_utterance_helper_text']";

	public static final String intentGeneratedUtterance = "//*[@data-testid='ai_autobot_utterance_chips_wrapper']/div";

	public static final String intentRegeneratedUtteranceButton = "//button/span[contains(text(),'Regenerate')]";

	public static final String intentSuccessMessagePromptText = "//p[text()='Intent created successfully']";

	public static final String intentUpdatedSuccessMessagePromptText = "//p[text()='Intent updated successfully']";

	public static final String intentSuccessSubTextMessagePromptText = "//*[@data-testid='Modal-success-modal-content']";

	public static final String intentSuccessMessagePromptTextSkipButton = "//*[@data-testid='ai_autobot_skip_btn']";

	public static final String intentSuccessMessageToastCloseButton = "//*[@data-testid='CloseIcon']";

	public static final String intentSuccessMessagePromptTextCreateEntityButton = "//*[@data-testid='ai_autobot_create_entity_btn']";

	public static final String EntityPageTitle = "//p[text()='Create Entity']";

	// End of Intent Tab

	// Journey Builder

	public static final String journeyBuilder_Menu = "//*[@data-testid='sidebar-menu-item-BOTS_JOURNEY']";

	public static final String journeyBuilder_Import_Button = "//*[@data-testid='import-multi-journey-button']";

	public static final String journeyBuilder_Import_Button_Popup_Message = "//*[@data-testid='import-journey-modal-header']";

	public static final String journeyBuilder_File_Import_Field = "//input[@type='file'][contains(@accept,'application/json')]";

	public static final String journeyBuilder_File_Import_Button = "//button[@data-testid='import-modal-button']";

	public static final String journeyBuilder_File_Import_Success_Message = "//*[@data-testid='import-journey-success-icon-Automation_Generic_Journey']";

	public static final String journeyBuilder_File_Import_Success_Message_Commerce = "//*[@data-testid='import-journey-success-icon-Automation_Commerce_Journeys']";

	public static final String journeyBuilder_File_Import_Success_Message_Close_Button = "//button[@data-testid='cross-icon']";

	public static final String journeyBuilder_Search_Field = "//input[@data-testid='search-journey']";

	public static final String journeyBuilder_Zoom_Out = "//button[@title='zoom out']";

	public static final String journeyBuilder_Journey = "//*[@data-testid='journey-card-container-automation_generic_journey']";

	public static final String journeyBuilder_Journey_Commerce = "//*[@data-testid='journey-card-title-automation_commerce_journeys']";

	public static final String journeyBuilder_Journey_AI_Node = "//*[@data-testid='node-header-title-ai-node-title']";

	public static final String journeyBuilder_Journey_AI_Node_Workspace_Select = "//*[@data-testid='select-workspace-dropdown']";

	public static final String journeyBuilder_Journey_AI_Node_Popup_Close = "//button[@data-testid='close-right-sidebar-icon']";

	public static final String journeyBuilder_Journey_Deleted = "//*[@data-testid='popup-delete-automation_generic_journey']";

	public static final String journeyBuilder_Journey_Deleted_Commerce = "//*[@data-testid='popup-delete-automation_commerce_journeys']";

	public static final String journeyBuilder_Journey_Deleted_Button = "//*[@data-testid='delete-journey']";

	public static final String journeyBuilder_Journey_Deleted_Message_Success = "//*[contains(text(),'Journey deleted successfully')]";

	public static final String journeyBuilder_Commerce_File_Import_Success_Message = "//*[@data-testid='import-journey-success-icon-Automation_Commerce_Journeys']";

	public static final String journeyBuilder_Commerce_Journey = "//*[@data-testid='journey-card-container-automation_commerce_journeys']";

	public static final String journeyBuilder_Journey_Starting_Node = "//*[@data-testid='node-header-title-starting-node']";

	public static final String journeyBuilder_Journey_Starting_Node_Select = "//*[@data-testid='start-node-preview-content']";

	public static final String journeyBuilder_Journey_Starting_Node_Select_In_Preview = "//*[@data-testid='select-start-node-event-wrapper']/div";

	public static final String journeyBuilder_Journey_Starting_Node_Select_User_Input = "//*[@data-testid='user_input']";

	public static final String journeyBuilder_Journey_Starting_Node_Select_User_Input_Enter_Value_Field = "//input[@placeholder='Select value']";

	public static final String journeyBuilder_Journey_Starting_Node_Close_Icon = "//*[@data-testid='close-right-sidebar-icon']";

	public static final String journeyBuilder_Journey_Welcome_Text_Node = "(//*[@data-testid='text-node-canvas-content'])[3]";

	public static final String journeyBuilder_Journey_Welcome_Text_Node_Field = "//*[@data-testid='text-node-input']";

	public static final String journeyBuilder_Journey_Welcome_Text_Node_Close_Button = "//*[@data-testid='close-right-sidebar-icon']";

	public static final String journeyBuilder_Journey_AI_Node_Content_Tag_Selection = "//*[@data-testid='select-category-dropdown']";

	public static final String journeyBuilder_Journey_Commerce_Deleted = "//*[@data-testid='popup-delete-automation_commerce_journeys']";

	public static final String journeyBuilder_Journey_Save_Deploy_Button = "//*[@data-testid='save-and-deploy']";

	public static final String journeyBuilder_Journey_Popup_Close_Button = "//*[@name='cross']";

	//// End of Journey builder

	public static final String unsavedChanges = "//*[contains(text(),'You have unsaved changes')]";

	public static final String unsavedChangesNoButton = "//button/span[contains(text(),'No')]";

	public static final String unsavedChangesYesButton = "//button/span[contains(text(),'Yes')]";

	public static final String settings_Button = "//*[@name='settings']";

	// Intent Tab Locators
	public static final String intentTab = "//nav/div/div/div[contains(text(),'Intent')]";
	public static final String createIntentButton = "//button[contains(text(),'Create Intent')]";
	public static final String intentNameField = "//input[@name='intentName']";
	public static final String saveIntentButton = "//button[contains(text(),'Save Intent')]";

	// Entities Tab Locators
	public static final String entitiesTab = "//nav/div/div/div[contains(text(),'Entities')]";
	public static final String workspaceEntitiesTab = "//div[contains(@class, 'ContainedTabs_module_nav_links_902c9eb9')]//div[text()='Entities']";
	public static final String createEntityButton = "//button[contains(text(),'Create Entity')]";
	public static final String entityNameField = "//input[@name='entityName']";
	public static final String saveEntityButton = "//button[contains(text(),'Save Entity')]";

	// Teach Tab Locators
	public static final String teachTab = "//nav/div/div/div[contains(text(),'Teach')]";
	public static final String uploadTeachDataButton = "//button[contains(text(),'Upload Teach Data')]";
	public static final String teachDataFileInput = "//input[@type='file'][contains(@accept,'.csv')]";
	public static final String saveTeachDataButton = "//button[contains(text(),'Save Teach Data')]";
	public static final String addManualUtterancesButton = "//*[@data-testid='add_utterance_btn']";
	public static final String utteranceTextField = "//input[@name='utteranceValue' and @data-testid='add_utterance_input']";
	public static final String saveUtteranceButton = "//button[contains(text(),'Save Utterance')]";
	public static final String teachProgressMessage = "//*[contains(text(),'Your files is being securely uploaded')]";

	// Save & Train Locators
	public static final String saveTrainButton = "//button/span[contains(text(),'Save & Train')]";
	public static final String saveTrainSuccessMessage = "//*[contains(text(),'All changes are saved and trained successfully')]";

}

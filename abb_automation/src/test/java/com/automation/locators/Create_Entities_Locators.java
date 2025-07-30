package com.automation.locators;

public class Create_Entities_Locators {

	public static final String list_Of_Entities = "//p[text()='List of Entity']";

	public static final String entities_Tab_Intent_Related_Entities = "(//*[@data-testid='entity-intent-related-entities-testid']/div)[1]";

	public static final String intent_Expand_in_Intent_Related_Entities = "//*[@data-testid='intent-related-entity-testid']/div[1]";

	public static final String entities_Intent_Related_Entities = "//*[@data-testid='autobot-entity-edit-pencil-icon']";

	public static final String entityWelcomeScreenMessage = "//*[contains(text(),'Create Entity')]";

	public static final String workspaceEntitiesButton = "//*[contains(text(),'Create Entity')]";

	public static final String workspaceEntitiesName = "//input[@name='entityName']";

	public static final String workspaceEntitiesDescription = "//textarea[@name='entityDescription']";

	public static final String workspaceEntitiesTypeDropDown = "//*[@data-testid='select-intent']";

	public static final String workspaceEntitiesTypeDropDownIntentRelated = "//*[@data-testid='entity_type_local_testid']";

	public static final String workspaceEntitiesTypeDropDownGlobal = "//*[@data-testid='entity_type_global_testid']";

	public static final String workspaceEntitiesMappedIntentRelated = "//*[@data-testid='select-mapped-intent']";

	public static final String listElementWorkspaceEntitiesMappedIntentRelated = "//div[contains(@class, 'MuiMenu-paper')]//ul[contains(@class, 'MuiMenu-list')]//li";

	public static final String workspaceEntitiesAssociatedIntents = "//div[@role='combobox' and contains(@class, 'MuiSelect-multiple')]";

	public static final String workspaceEntitiesAssociatedIntentsDropDownValues = "//li[.//span[text()='%s']]//span[contains(@class,'MuiCheckbox-root')]"; // "//li[@role='option']//span[contains(text(),'%s')]";

	public static final String workspaceEntitieAdditionalParametersDropdown = "//p[contains(text(),'Additional parameters')]/parent::div/parent::div/parent::div";

	public static final String workspaceEntitieAdditionalParametersSampleValues = "//label[contains(text(),'Sample Values')]/parent::div/div/input";

	public static final String listElementWorkspaceEntitieAdditionalParametersSampleValuesSize = "//div[contains(@class, 'MuiChip-root')]//button[contains(@class, 'MuiChip-deleteIcon')]";

	public static final String listElementWorkspaceEntitieAdditionalParametersSampleValuesSizeInReadOnlyMode = "//div[@data-testid='ai_autobot_sample_values']//div[contains(@class, 'MuiChip-root')]";

	public static final String listElementWorkspaceEntitieAdditionalParametersSampleValuesCloseIcon = "//button[contains(@class, 'MuiChip-deleteIcon')]";

	public static final String workspaceEntitieAdditionalParametersRootValue = "//label[contains(text(),'Root Value')]/parent::div/div/input";

	public static final String workspaceEntitieAdditionalParametersAcceptedValues = "//label[contains(text(),'Accepted Values')]/parent::div/div/input";

	public static final String workspaceEntitieAdditionalParametersRegex = "//label[contains(text(),'Regex')]/parent::div/div/input";

	public static final String entityValidationLabel = "//*[contains(text(),'Validations')]";

	public static final String entityValidationIButton = "//span[contains(@aria-label, 'Provide validations for the Entity')]";

	public static final String entityExtendedLabel = "//*[contains(text(),'Extended values')]";

	public static final String entityExtendedLabelIButton = "//span[contains(@aria-label, 'Provide extended values for some specific words')]";

	public static final String entityRootValueLabel = "//label[contains(text(),'Root Value')]";

	public static final String entityRootValueInput = "//label[contains(text(),'Root Value')]/parent::div/div/input";

	public static final String entityRootValueInputMaximumCharacterErrorMessage = "//p[contains(text(), 'Maximum characters exceeded')]";

	public static final String entityRootValueInputEmptyErrorMessage = "//p[text()='Required']";

	public static final String entityRootValueInputEdit = "//input[@name='entityExtendedValues.0.name']";

	public static final String entityRootValueInputEdits = "//input[@name='entityExtendedValues.1.name']";

	public static final String entityAcceptedValueLabel = "//label[contains(text(),'Accepted Value')]";

	public static final String entityAcceptedValueInput = "//label[contains(text(),'Accepted Value')]/parent::div/div/input";

	public static final String listElementEntityAcceptedValuesSize = "//div[contains(@class, 'MuiChip-root') and contains(@class, 'MuiChip-deletable')]";

	public static final String entityAcceptedValueInputEdit = "//label[contains(text(),'Accepted Value')]/parent::div/div/input";

	// "//input[@placeholder='Max 30 characters allowed' and @role='combobox']";

	public static final String entityAddValues = "//span[text()='Add values']";

	public static final String entityAddValuesSize = "//label[text()='Root Value']/following-sibling::div//input";

	public static final String entityAddValuesDeleteButton = "//*[@data-testid='icon-testId']";

	public static final String entityRegexLabelInput = "//label[contains(text(),'Regex')]/parent::div/div/input";

	public static final String entityRegexLabel = "//label[contains(text(),'Regex')]";

	public static final String entity3characterErrorMessage = "//*[contains(text(),'Please ensure the Entity name has a minimum of 3 characters.')]";

	public static final String entityEmptyErrorMessage = "//*[contains(text(),'To proceed ahead, please enter the Entity name.')]";

	public static final String entityExceed50CharacterErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the Entity name is within 50 characters.')]";

	public static final String entitySpecialCharacterErrorMessage = "//*[contains(text(),'Please enter valid characters. Only alphanumeric, underscore and hyphen are allowed.')]";

	public static final String entityDescription15characterErrorMessage = "//*[contains(text(),'Please ensure the Entity description has a minimum of 15 characters.')]";

	public static final String entityDescriptionEmptyErrorMessage = "//*[contains(text(),'To proceed ahead, please enter the Entity description.')]";

	public static final String entityExceed500CharacterErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the Entity description is within 500 characters.')]";

	public static final String entityRoot30CharacterErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the root value is within 30 characters.')]";

	public static final String backButtonIcon = "//*[@data-testid='autobot-icontitle-back-icon-testId']";

	public static final String unsavedChanges = "//*[contains(text(),'You have unsaved changes')]";

	public static final String unsavedChangesNoButton = "//button/span[contains(text(),'No')]";

	public static final String unsavedChangesYesButton = "//button/span[contains(text(),'Yes')]";

	public static final String intentRelatedEntities = "//span[text()='Intent Related Entities']/following::span[contains(text(),'%s')]";

	public static final String globalEntities = "//span[text()='Global Entities']/following::span[contains(text(),'%s')]";

	public static final String editEntitiesIsInDisabledStatus = "//input[@name='entityName' and @disabled]";

	public static final String editEntitiesIntentTypeGlobalDisabledStatus = "//div[@data-testid='select-intent']//div[@role='combobox' and @aria-disabled='true']";

	public static final String editEntitiesIntentTypeGlobalSelectFirstIntents = "(//li[contains(@class, 'MuiMenuItem-root')])[1]";

	public static final String editEntitiesIntentTypeGlobalSelectAllIntents = "//li[contains(@class, 'MuiMenuItem-root')]";// "//ul[contains(@class,
																															// 'MuiList-root')]//li/span/input";

	public static final String entityExistErrorToastMessage = "//p[contains(text(), 'Entity exists with name')]";

	public static final String entityCreateIntentFirst = "//p[contains(text(), 'Please create the Intent first')]";

	public static final String entityCreateIntentFirstPromptWithCancelButton = "//button[span[contains(text(), 'Cancel')]]";

	public static final String entityCreateIntentFirstPromptWithCreateIntentButton = "//button[span[contains(text(), 'Create Intent')]]";

	// Additional locators for Playwright implementation
	public static final String createEntityButton = "//*[contains(text(),'Create Entity')]";
	public static final String saveEntityButton = "//button[contains(text(),'Save') or contains(text(),'Create')]";
	public static final String entitySuccessMessage = "//div[contains(@class,'success') or contains(@class,'Success')]";
	public static final String entitySearchInput = "//input[@placeholder*='Search' or @placeholder*='search']";
	public static final String confirmDeleteButton = "//button[contains(text(),'Delete') or contains(text(),'Confirm')]";

}

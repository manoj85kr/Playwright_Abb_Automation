package com.automation.locators;

public class Create_Intent_Locators {

	public static final String noIntentCreatedMessage = "//*[contains(text(),'You have not created any Intents')]";

	public static final String noIntentCreatedSubLineMessage = "//*[contains(text(),'Describe the goal you have when typing in a query or comment.')]";

	public static final String intentHomeMessage = "//*[contains(text(),'List of Intents')]";

	public static final String intentFaqTitle = "//*[@data-testid='ai-autobot-cardtitle']";

	public static final String intentNameTitleInListPage = "//*[@data-testid='ai-autobot-cardtitle']/span[contains(text(),'%s')]";

	public static final String intentDescriptionSubTitle = "//div[@data-testid='ai-autobot-carddescription']/p";

	public static final String intentCreateButton = "//span[contains(text(),'Create Intent')]/ancestor::button";

	public static final String IntentHomePageWelcomeMessage = "//*[contains(text(),'Enter the details and generate AI-powered utterances instantly')]";

	public static final String IntentName = "//div[@data-testid='ai-autobot-cardtitle']/span[contains(text(),'%s')]";

	public static final String intentLabelName = "//label[contains(text(),'Name')]";

	public static final String intentEmptyErrorMessage = "//*[contains(text(),'Please ensure the Intent name has a minimum of 5 characters.')]";

	public static final String intent50CharacterErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the Intent name is within 50 characters.')]";

	public static final String intentSpecialCharacterErrorMessage = "//*[contains(text(),'Please enter valid characters. Only alphanumeric, underscore and hyphen are allowed.')]";

	public static final String intentMandatoryErrorMessage = "//*[contains(text(),'To proceed ahead, please enter the Intent name.')]";

	public static final String duplicateIntentErrorMessage = "//*[@data-testid='autobot-notification-toast-error']";

	public static final String intentLabelDescription = "//textarea[@name='intentDescription']";

	public static final String intentAIDescriptionButton = "//div[p[text()='Enhance with AI']]";

	public static final String intentAIDescriptionInsert = "//button[span[text()='Insert']]";

	public static final String descriptionMandatoryErrorMessage = "//*[contains(text(),'To proceed ahead, please enter the Intent description.')]";

	public static final String description500CharacterErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the Intent description is within 500 characters.')]";

	public static final String IntentDescriptionMinimumErrorMessage = "//*[contains(text(),'Please ensure the Intent description has a minimum of 15 characters.')]";

	public static final String intent_I_Label = "//*[@data-testid='autobot-icontitleInfo-tooltip-testid']";

	public static final String edit_Intent_I_Label = "//*[@data-testid='autobot-icontitleInfo-tooltip-testid']";

	public static final String intentSeeSampleLink = "//span[contains(text(),'See Sample')]";

	public static final String sampleTitle = "//*[@data-testid='ai_autobot_sample_subtitle']";

	public static final String searchUtterancesCrossButton = "//*[name()='svg' and @name='cross']";

	public static final String DYNAMIC_XPATH = "//*[contains(text(),'%s')]";

	public static final String entitiesEditIcon = "//*[contains(text(),'%s')]/*"; // "//*[@name='edit' and
																					// @data-testid='autobot-entity-edit-pencil-icon']";
																					// //

	public static final String intentNameField = "//input[@name='intentName']";

	public static final String intentDescriptionField = "//textarea[@name='intentDescription']";

	public static final String ListElementintentGeneratedUtterance = "//div[@data-testid='ai_autobot_utterance_chip']";// "//*[@data-testid='ai_autobot_utterance_helper_text']";

	public static final String intentAddUtterance = "//*[@data-testid='searchbox-testid']/div/input";

	public static final String intentAddButton = "//*[@data-testid='enter-utterance-testId']";

	public static final String utterancesCommonButton = "//button[contains(@class, 'MuiButton-outlinedPrimary') and contains(@class, 'MuiButton-sizeMedium')]";

	public static final String intentGenerateUtteranceButton = "//*[contains(text(),'Generate Utterances')]";

	public static final String intentRegeneratedUtteranceButton = "//button/span[contains(text(),'Regenerate')]";

	public static final String intentRegeneratedUtteranceRemoveButton = "//button[span[contains(text(), 'Remove')]]";

	public static final String intentRegeneratedUtteranceRetainButton = "//button[span[text()='Retain']]";

	public static final String intentRegeneratedPopup = "//*[contains(text(),'Should manually added utterance be removed for the updated Intent description?')]";

	public static final String intentGeneratingUtteranceProgressMessage = "//*[contains(text(),'Generating utterances powered by AI.')]";

	public static final String intentGeneratedUtteranceText = "//*[@data-testid='ai_autobot_utterance_helper_text']";

	public static final String intentAddUtterances120CharacterErrorMessage = "//*[contains(text(),'Maximum characters exceeded. Please ensure the utterance is within 120 characters.')]";

	public static final String intentAddUtterancesMoreThan20UtterancesErrorMessage = "//*[contains(text(),'Please note the maximum limit of utterances creation has been reached.')]";

	public static final String backButtonIcon = "//*[@data-testid='autobot-icontitle-back-icon-testId']";

	public static final String unsavedChanges = "//*[contains(text(),'You have unsaved changes')]";

	public static final String unsavedChangesNoButton = "//button/span[contains(text(),'No')]";

	public static final String unsavedChangesYesButton = "//button/span[contains(text(),'Yes')]";

	public static final String ListElementIntentsList = "//*[@data-testid='ai-autobot-cardtitle']";

}

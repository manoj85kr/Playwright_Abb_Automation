package com.automation.locators;

import java.util.List;

public class UnTrain_Teach_Locators {

	/* Teach Screen 2.0 */
	public static final String teachFileUploadOption = "//*[contains(text(),'Upload CSV file (either upto 1 MB or maximum 200 utterances)')]";

	public static final String teachFileUploadFile = "//input[@type='file' and @accept='.csv']";

	public static final String teachFileAddUtterancesInputField = "//input[@data-testid='add_utterance_input']";

	public static final String teachFileAddUtterancesAddButton = "//*[@data-testid='add_utterance_btn']";

	public static final String fileUploadSucessMessage = "//*[contains(text(),'utterances uploaded successfully')]";

	public static final String fileUploadSucessPromptContinueButton = "//*[contains(text(),'Continue')]";

	public static final String fileUploadProgressMessage = "//*[contains(text(), 'Your files is being securely uploaded')]";

	public static final String uploadMoreButton = "//button/span[contains(text(),'Upload More')]";

	public static final String teachFileUploadMore = "//input[@type='file'][contains(@accept,'csv')]";

	public static final String addYourOwnUtterances = "//input[@name='utteranceValue']";

	public static final String addYourOwnUtterancesAddBtn = "//*[@name='plus']";

	public static final String successMessageOnAddYourOwnUtterances = "//*[contains(text(),'Utterance has been added successfully')]";
	
	public static final String teachUtteranceDeleteSuccessMessage = "//*[contains(text(),'Utterances have been trained successfully')]";

	public static final String listElementIntentUtterancesUndoIconList = "//*[@name='arrowUUpLeft']";

	public static final String saveTrainDeletionConfirmationPopup = "//*[contains(text(),'Deletion of utterances can impact the intent identification.')]";

	public static final String saveTrainDeletionConfirmationPopupCancelButton = "//*[contains(text(),'Cancel')]";

	public static final String saveTrainDeletionConfirmationPopupConfirmButton = "//span[contains(text(),'Confirm')]";

	public static final String listElementUtteranceTeachDeleteIcon = "//*[@data-testid='utterance-delete']";

	public static final String listElementUtteranceTeachDeleteUtterancesOpacity = "//div[contains(@class, 'styles_accordion__section__WzLdh') and contains(@style, 'opacity: 0.4')]";

	public static final String listElementUtteranceTeachUndoIcon = "//*[@data-testid='utterance-undo']";

	public static final String teachDataExportIcon = "//*[@data-testid='icon-testId']";

	public static final String teachDataExportSuccessMessage = "//*[text()='File exported successfully']";

	public static final String teachUntrainingSaveTrain = "//button[span[text()='Save & Train']]";

}

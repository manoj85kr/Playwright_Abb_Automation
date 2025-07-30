package com.automation.locators;

public class Teach_Screen_Locators {

	public static final String teachFileUploadFile = "//*[@type='file']";

	public static final String teachFileUploadMore = "//input[@type='file' and contains(@accept, '.csv')]";

	public static final String fileUploadSucessMessage = "//*[contains(text(),'utterances uploaded successfully')]";

	public static final String fileUploadSucessPromptContinueButton = "//*[contains(text(),'Continue')]";

	public static final String addYourOwnUtterances = "//input[@name='utteranceValue' and @data-testid='add_utterance_input']";

	public static final String addYourOwnUtterancesAddBtn = "//*[@name='plus']";
	
	public static final String addYourOwnUtterancesloader = "//*[contains(@class, 'MuiCircularProgress-svg')]";

	public static final String successMessageOnAddYourOwnUtterances = "//*[contains(text(),'Utterance has been added successfully')]";

	public static final String searchFieldTextField = "//input[@name='searchValue']";

	public static final String ListElementSearchUtterances = "//*[starts-with(@class, 'styles_accordion_title')]";

	public static final String searchUtterancesCrossButton = "//*[@name='x']";

	public static final String editSettings = "//button[@type='button' and span[contains(text(), 'Edit Settings')]]";
	
	public static final String teachDataUploadProgressMessage = "//*[contains(text(),'Your files is being securely uploaded')]";

	public static String getUploadedSuccessXpath(String count) {
		return "//*[contains(text(), '" + count + " utterances uploaded successfully')]";
	}

	public static String getIdentifiedIntentsXpath(String count) {
		return "//*[contains(text(), 'Utterances with Identified Intents: " + count + "')]";
	}

	public static String getUnidentifiedIntentsXpath(String count) {
		return "//*[contains(text(), 'Utterances with Unidentified Intents: " + count + "')]";
	}

	public static String getContinueButtonXpath() {
		return "//button[normalize-space()='Continue' or .='Continue']";
	}

}

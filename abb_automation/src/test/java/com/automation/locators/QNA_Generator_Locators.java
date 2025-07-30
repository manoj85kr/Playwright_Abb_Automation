package com.automation.locators;

/**
 * Locators for AI Enhancement functionality
 */
public class QNA_Generator_Locators {

	public static final String uploadQuestionsButton = "//button[.//span[text()='Upload Questions']]";

	public static final String addPromptButton = "//button[.//span[text()='Add Prompt']]";

	public static final String selectContentTag = "//div[@id='mui-component-select-tag']";
	
	public static final String uploadQuestionField = "//label[@role='button']//input[@type='file']";
	
	public static final String successMessageAfterFileUpload = "//span[text()='Your file has been uploaded successfully']";
	
	public static final String generateButton = "//button[.//span[text()='Generate']]";
	
	public static final String QNAGenerateProgressLoader = "//span[@data-testid='circular-progress-testid']";

}
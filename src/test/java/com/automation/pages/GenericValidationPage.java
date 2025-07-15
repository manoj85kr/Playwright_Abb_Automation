package com.automation.pages;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.config.Configuration;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Teach_Screen_Locators;
import com.automation.locators.Validate_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.opencsv.exceptions.CsvException;

public class GenericValidationPage extends BasePage {
	private static final Logger logger = LogManager.getLogger(GenericValidationPage.class);

	public GenericValidationPage(Page page) {
		super(page);
		logger.info("LoginPage initialized with Page instance");
	}

	public boolean validationIconIsClicked() {
		try {
			if (!isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean validationPopupCloseIconIsClicked() {
		try {
			if (!isDisplayed(Validate_Workspace_Locators.validationCrossButton)
					|| !clickIfVisible(Validate_Workspace_Locators.validationCrossButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean validationTabsIsClicked(String Tab) {
		try {
			if (!isDisplayed("//*[contains(text(),'" + Tab + "')]")
					|| !clickIfVisible("//*[contains(text(),'" + Tab + "')]")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean validationOfWarningRecommendationTab() {
		try {
			if (!isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean validateMissingValidationIntheTabs(String MissingInst, String Tab) {
		try {
			if (!isDisplayed("//*[contains(text(),'" + Tab + "')]")
					|| !clickIfVisible("//*[contains(text(),'" + Tab + "')]")
					|| !isDisplayed("//*[contains(text(),'" + MissingInst + "')]")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean validationOfWorkspaceHealth() {
		try {
			if (!isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
							"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_Missing,
							"FAQ"))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_Missing,
							"FAQ"))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.IntentManualFAQUpdatedUtterances)
					|| !utterancesGenerationMethod()
					|| !workspaceStatusMethodWithSkipButton(page).contentEquals("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"FAQ"))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"FAQ"))
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances, "Tell me on FAQ's")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton(page).contentEquals("Ready")
					|| !waitForElementInvisible(Validate_Workspace_Locators.validation_Message_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

}

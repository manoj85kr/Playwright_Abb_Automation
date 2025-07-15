package com.automation.locators;

public class Validate_Workspace_Locators {

	public static final String validation_Message_Icon = "//*[@data-testid='workspace-header']/div/img";

	public static final String validation_Message_Icon_Warnings_Tab = "//*[contains(text(),'Warnings')]";

	public static final String validation_Message_Icon_Recommendation_Tab = "//*[contains(text(),'Recommendation')]";

	public static final String validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section = "//*[contains(text(),'Instructions for answers  missing in Settings section')]";

	public static final String validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section_Sub_Text = "//*[contains(text(),'Workspace instructions provides more context to the bot on its role and improves overall behavior')]";

	public static final String edit_Settings_Button = "//*[contains(text(),'Edit Settings')]";

	public static final String edit_Settings_Input_Description = "//*[@data-testid='autobot-description-input']";

	public static final String edit_Settings_Input_Precision_Threshold = "//input[@name='precisionThreshold']";

	public static final String validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing = "//*[contains(text(),'Intent-Entity Mapping Missing')]";

	public static final String validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing_Sub_Text = "//*[contains(text(),'Entity detection will be skipped for intent related utterances')]";

	public static final String validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section = "//*[contains(text(),'Content Missing in Content section')]";

	public static final String validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section_Sub_Text = "//*[contains(text(),'Add training data in workspace for answering questions')]";

	public static final String validation_Message_Icon_Warnings_Tab_Precision_Threshold_less_than_30_Percentage = "//*[contains(text(),'Precision Threshold less than 30%')]";

	public static final String validation_Message_Icon_Warnings_Tab_Precision_Threshold_less_than_30_Percentage_Sub_text = "//*[contains(text(),'Low threshold may lead to inaccurate answers from bot')]";

	public static final String validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent = "//*[contains(text(),'Manual Utterance not added for intent')]";

	public static final String validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent = "//*[contains(text(),'Less than 10 utterances mapped to intent')]";

	public static final String validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing = "(//*[contains(text(),'%s')])[1]";

	public static final String validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_Missing = "(//*[contains(text(),'%s')])[2]";

	public static final String validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description = "//*[@data-testid='intent-description-input']";

	public static final String intent_Add_Own_Utterances = "//input[@data-testid='add_own_utterances']";

	public static final String intent_Add_Own_Utterances_Plus_Button = "//*[@data-testid='enter-utterance-btn']";

	public static final String actionRequiredIcon = "//*[contains(text(),'%s')]/ancestor::div[@data-testid='autobot-custom-card']/div/span[@aria-label='Action Required: Check Workspace Validation']";

	public static final String validationCrossButton = "//*[@name='cross']";

	public static final String validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity = "//*[contains(text(),'Sample values missing for Entity')]";

	public static final String validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text = "//*[contains(text(),'Improves consistency for certain entity values')]";

	public static final String validation_Message_Icon_Recommendation_Tab_Add_extended_values_for_Entity = "//*[contains(text(),'Add extended values for Entity')]";

	public static final String validation_Message_Icon_Recommendation_Tab_Add_extended_values_for_Entity_Sub_text = "//*[contains(text(),'Improves handling of input variability and better generalization in recognizing entity')]";

	public static final String validation_Message_Icon_Color = "//img[contains(@src, 'calendar_checkmark.svg')]";

}

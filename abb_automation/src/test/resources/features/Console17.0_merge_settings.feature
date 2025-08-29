@ai_admin @automated @merge_settings
Feature: Merge Settings Management
  Feature for managing Merge Settings functionality in AI Admin Console
  
  Background:
  	Given the user is logged into the application
  	When the user clicks on the create workspace button
    And the user creates a generic workspace name as "AI_Agentic"
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
    Then the workspace status should be "Ready"
    And the user navigates to the Settings tab
  	And the user uploads a valid intent and entities file "Loaded_Intent_Entities.zip"
  	And the user clicks on the Continue button and its in "Ready" status
    And I am on the "AI Agent" tab
    And I click on the "Get Started" button
    Given I am on the "Agent Personality" sub tab
    When I enter "Clara" in the "Agent Name" Field
    When I locate the "Behavior" options
    Then dropdown should display "behaviour" as "Respectful and Persuasive"
		Then dropdown should display "behaviour" as "Ideal for Sales use case" subtext
		When I locate the "Language Style" options
		Then dropdown should display "languageStyle" as "Straightforward"
		Then dropdown should display "languageStyle" as "Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point." subtext
		When I locate the "Use Emoticons" options
		Then dropdown should display as "Frequently"
		When I locate the "Additional Remark" options
		When I enter "Hello, this is a test. こんにちは" in the "Additional Remark" Field
		When I enter "🤖 Welcome Message for a Bot 👋 Hello! I’m your virtual assistant, here to help you 24/7. Whether you need information, support, or just someone to chat with, I’m just a message away.How can I assist you today?" in the "Greeting Message" Field
    Then it should accept the character with Greeting Message Field
		When I observe the "Preview" button
		And I click on the "Preview" button
		And verify user view the "Clara" as text in the Personality page
		And verify user view the "Respectful and Persuasive" as text in the Personality page
		And verify user view the "Straightforward" as text in the Personality page
		And verify user view the "Emoticon: Frequently" as text in the Personality page
		And verify user view the "Hello, this is a test. こんにちは" as text in the Personality page
		And verify user view the "🤖 Welcome Message for a Bot 👋 Hello! I’m your virtual assistant, here to help you 24/7. Whether you need information, support, or just someone to chat with, I’m just a message away.How can I assist you today?" as text in the Personality page
		When I observe the "Save" button
		And I click on the "Save" button
		And success prompt should display with the agent name "Clara"
		When I observe the "Skip" button
		And I click on the "Skip" button
		And verify user view the "Overview" as text in the Personality page
    And I am on the "Skills" sub tab
    And I click on the "Add Skill" button 
    When I enter "Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
    And I click on the "Travel Assistant Agent" text
    And I click on the "Select Intent" dropdown
    And I click on the "Flight_Booking" text	
		And I click on the "Clear" button
		And I click on the "Select Intent" dropdown
    And I click on the "mobile_recharge" text    
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
    And I am on the "Settings" tab

  @tc_Merge_Settings_01 @tc_Merge_Settings_02 @tc_Merge_Settings_04 @tc_Merge_Settings_05 @tc_Merge_Settings_06 @tc_Merge_Settings_07 @tc_Merge_Settings_08 @tc_Merge_Settings_09 @tc_Merge_Settings_10 @tc_Merge_Settings_11 @tc_Merge_Settings_12 @tc_Merge_Settings_13 @tc_Merge_Settings_14 @tc_Merge_Settings_32 @tc_Merge_Settings_34 @tc_Merge_Settings_35 @tc_Merge_Settings_36 @tc_Merge_Settings_37 @tc_Merge_Settings_40 @tc_Merge_Settings_41 @regression @functional
  Scenario: To verify user able to view the Agent settings inside Workspace Settings tab @tc_Merge_Settings_01 @tc_Merge_Settings_02 @tc_Merge_Settings_04 @tc_Merge_Settings_05 @tc_Merge_Settings_06 @tc_Merge_Settings_07 @tc_Merge_Settings_08 @tc_Merge_Settings_09 @tc_Merge_Settings_10 @tc_Merge_Settings_11 @tc_Merge_Settings_12 @tc_Merge_Settings_13 @tc_Merge_Settings_14 @tc_Merge_Settings_32 @tc_Merge_Settings_34 @tc_Merge_Settings_35 @tc_Merge_Settings_36 @tc_Merge_Settings_37 @tc_Merge_Settings_40 @tc_Merge_Settings_41 @regression @functional
    Given I am on the "Workspace" sub tab
    And I am on the "Agent" sub tab
    And I am on the "Workspace" sub tab
    And user to enter the settings description as "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.."
    When I observe the "Cancel" button
    When I observe the "Save & Train" button
    And I click on the "Cancel" button 
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Cancel" button
    When I observe the "Confirm" button
    And I click on the "Confirm" button
    And I am on the "Agent" sub tab
    And user to enter the agent settings LLM dropdown as "ACE Flash Agent Pro (gemini-2.0-flash-lite)"
    When I observe the "Cancel" button
    When I observe the "Save" button
    And I click on the "Cancel" button
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Cancel" button
    When I observe the "Confirm" button
    And I click on the "Confirm" button
    And I am on the "Workspace" sub tab
    And user to enter the settings description as "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.."
    And user to enter the workspace settings LLM dropdown as "ACE Lite (Qwen-3-4B)"
    When I observe the "Cancel" button
    When I observe the "Save & Train" button
    And I click on the "Save & Train" button
    And I observe the "Workspace settings successfully updated." text is displayed
    And I am on the "Agent" sub tab
    And Updating Settings In The Settings Page With LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
		When I observe the "Cancel" button
    When I observe the "Save" button
    And I click on the "Save" button
    And I observe the "Agent settings successfully updated." text is displayed
    Then the user should be able to logout the application
    
  @tc_Merge_Settings_15 @tc_Merge_Settings_16 @tc_Merge_Settings_17 @tc_Merge_Settings_18 @tc_Merge_Settings_19 @tc_Merge_Settings_44 @regression @functional
  Scenario: @tc_Merge_Settings_15 @tc_Merge_Settings_16 @tc_Merge_Settings_17 @tc_Merge_Settings_18 @tc_Merge_Settings_19 @tc_Merge_Settings_44 To verify user clicks on the Yes buton, it will reset the configuration changes to the original state @tc_Merge_Settings_15 @regression @functional
    Given I am on the "Workspace" sub tab
    And I am on the "Agent" sub tab
    And I am on the "Workspace" sub tab
    And user to enter the settings description as "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.."    
    When I observe the "Cancel" button
    When I observe the "Save & Train" button
    And I click on the "Cancel" button 
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Cancel" button
    When I observe the "Confirm" button
    And I click on the "Confirm" button
    And I am on the "Workspace" sub tab
    And text "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.." is not visible
    And user to enter the settings description as "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.."
		When I observe the "Cancel" button
    When I observe the "Save & Train" button
    And I click on the "Cancel" button 
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Cancel" button
    When I observe the "Confirm" button
    And I click on the "Cancel" button   
		When I observe the "Save & Train" button
		And I click on the "Save & Train" button
		And I observe the "Workspace settings successfully updated." text is displayed
		Then the user should be able to logout the application
		
	@tc_Merge_Settings_19 @tc_Merge_Settings_20 @tc_Merge_Settings_33 @regression @functional
  Scenario: To verify user clicks on the Yes buton, it will reset the configuration changes to the original state @tc_Merge_Settings_19 @tc_Merge_Settings_20 @tc_Merge_Settings_33 @regression @functional
    Given I am on the "Workspace" sub tab
    And I am on the "Agent" sub tab
    And I am on the "Workspace" sub tab
    And user to enter the settings description as "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.."
    And I am on the "Agent" sub tab    
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Yes" button
    When I observe the "No" button
    And I click on the "Yes" button
    And I am on the "Workspace" sub tab
    And text "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.." is not visible
    And user to enter the settings description as "This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately.."
    And I am on the "Agent" sub tab
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Yes" button
    When I observe the "No" button
    And I click on the "No" button
    When I observe the "Cancel" button   
		When I observe the "Save & Train" button
		And I click on the "Save & Train" button
		And I observe the "Workspace settings successfully updated." text is displayed
		Then verify "Save & Train" button is disabled
  	Then verify "Cancel" button is disabled
		Then the user should be able to logout the application
		
	@tc_Merge_Settings_21 @tc_Merge_Settings_23 @tc_Merge_Settings_24 @tc_Merge_Settings_33 @tc_Merge_Settings_38 @tc_Merge_Settings_39 @regression @functional
  Scenario: To verify user clicks on the Yes buton, it will reset the configuration changes to the original state @tc_Merge_Settings_21 @tc_Merge_Settings_22 @tc_Merge_Settings_33 @tc_Merge_Settings_38 @tc_Merge_Settings_39  @regression @functional
		And I am on the "Agent" sub tab
    And Updating Settings In The Settings Page With LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
		And I am on the "Workspace" sub tab
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Yes" button
    When I observe the "No" button
    And I click on the "Yes" button
    And I am on the "Agent" sub tab
    And Updating Settings In The Settings Page With LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1200" and Temp as "0.5" and TopP as "0.5" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
    And I am on the "Workspace" sub tab
    And I observe the "You have unsaved changes" text is displayed
    And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
    When I observe the "Yes" button
    When I observe the "No" button
    And I click on the "No" button
    When I observe the "Cancel" button   
		When I observe the "Save" button
		Then verify "Save" button is enabled
    Then verify "Cancel" button is enabled
		And I click on the "Save" button
		And I observe the "Agent settings successfully updated." text is displayed
		Then verify "Save" button is disabled
  	Then verify "Cancel" button is disabled
		Then the user should be able to logout the application
		
	@tc_Merge_Settings_22 @tc_Merge_Settings_25 @tc_Merge_Settings_26 @tc_Merge_Settings_27 @tc_Merge_Settings_28 @tc_Merge_Settings_29 @tc_Merge_Settings_30 @tc_Merge_Settings_31 @tc_Merge_Settings_45 @regression @functional
  Scenario: To verify user able to view the Save & Train button is enabled when updating the settings in workspace settings @tc_Merge_Settings_22 @tc_Merge_Settings_25 @tc_Merge_Settings_26 @tc_Merge_Settings_27 @tc_Merge_Settings_28 @tc_Merge_Settings_29 @tc_Merge_Settings_30 @tc_Merge_Settings_31 @tc_Merge_Settings_45 @regression @functional
    For Workspace Settings: a)  Save & Train to get enabled when user updates the settings or import intent/entity file. b) Edit functionality is not required as by default user will be able to change the settings
    Given Navigate to AI Admin Screen
  	When the user clicks on the create workspace button
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
   	Then the workspace status should be "Ready"
    And the user navigates to content tab and creates category "Files" by clicking on edit content button
    And the user adds a Files to the workspace
    Then the workspace status should be "Ready"
    And the user navigates to content tab and creates category "TextInput" by clicking on edit content button
    And the user adds a TextInput to the workspace
    Then the workspace status should be "Ready"
  	And the user navigates to the Settings tab
  	Then verify "Save & Train" button is disabled
  	Then verify "Cancel" button is disabled
  	And the user uploads a valid intent and entities file "Loaded_Intent_Entities.zip"
  	Then verify "Save & Train" button is enabled
    Then verify "Cancel" button is enabled
  	And I click on the "Save" button
  	And I observe the "Workspace settings successfully updated." text is displayed
  	And the user clicks on the Continue button and its in "Ready" status
  	And verify "Edit Settings" button is not visible
  	When verify "Agent" tab is disabled
  	And on Hovering the "Agent"
  	And I observe the "Please configure the AI agent" text is displayed
  	And I am on the "AI Agent" tab
    And I click on the "Get Started" button
    Given I am on the "Agent Personality" sub tab
    When I enter "Clara" in the "Agent Name" Field
    When I locate the "Behavior" options
    Then dropdown should display "behaviour" as "Respectful and Persuasive"
		Then dropdown should display "behaviour" as "Ideal for Sales use case" subtext
		When I locate the "Language Style" options
		Then dropdown should display "languageStyle" as "Straightforward"
		Then dropdown should display "languageStyle" as "Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point." subtext
		When I locate the "Use Emoticons" options
		Then dropdown should display as "Frequently"
		When I locate the "Additional Remark" options
		When I enter "Hello, this is a test. こんにちは" in the "Additional Remark" Field
		When I enter "🤖 Welcome Message for a Bot 👋 Hello! I’m your virtual assistant, here to help you 24/7. Whether you need information, support, or just someone to chat with, I’m just a message away.How can I assist you today?" in the "Greeting Message" Field
    Then it should accept the character with Greeting Message Field
		When I observe the "Preview" button
		And I click on the "Preview" button
		And verify user view the "Clara" as text in the Personality page
		And verify user view the "Respectful and Persuasive" as text in the Personality page
		And verify user view the "Straightforward" as text in the Personality page
		And verify user view the "Emoticon: Frequently" as text in the Personality page
		And verify user view the "Hello, this is a test. こんにちは" as text in the Personality page
		And verify user view the "🤖 Welcome Message for a Bot 👋 Hello! I’m your virtual assistant, here to help you 24/7. Whether you need information, support, or just someone to chat with, I’m just a message away.How can I assist you today?" as text in the Personality page
		When I observe the "Save" button
		And I click on the "Save" button
		And success prompt should display with the agent name "Clara"
		When I observe the "Skip" button
		And I click on the "Skip" button
		And verify user view the "Overview" as text in the Personality page
    And I am on the "Skills" sub tab
    And I click on the "Add Skill" button 
    When I enter "Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
    And I click on the "Travel Assistant Agent" text
    And I click on the "Select Intent" dropdown
    And I click on the "Flight_Booking" text	
		And I click on the "Clear" button
		And I click on the "Select Intent" dropdown
    And I click on the "mobile_recharge" text    
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
    And I am on the "Settings" tab
    And I am on the "Agent" sub tab
  	Then the user should be able to logout the application
  	
 @tc_Merge_Settings_03 @tc_Merge_Settings_45 @regression @functional
  Scenario: To verify user unable to view the agent settings in the Non dev mode
  Given the user should be able to logout the application
  	And the user is logged into the application and project as "QA_Proj"
  	When the user clicks on the create workspace button
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
   	Then the workspace status should be "Ready"
    And the user navigates to content tab and creates category "Files" by clicking on edit content button
    And the user adds a Files to the workspace
    Then the workspace status should be "Ready"
    And the user navigates to content tab and creates category "TextInput" by clicking on edit content button
    And the user adds a TextInput to the workspace
    Then the workspace status should be "Ready"
  	And the user navigates to the Settings tab
  	And I click on the "Edit Settings" button
  	And the user uploads a valid intent and entities file "Loaded_Intent_Entities.zip"
  	Then verify "Save & Train" button is enabled
    Then verify "Cancel" button is enabled
  	And I click on the "Save & Train" button
  	And I observe the "Workspace settings successfully updated." text is displayed
  	And I click on the "Continue" button
  	And verify "Agent" button is not visible
  	Then the user should be able to logout the application
    
#@tc_Merge_Settings_42 @regression @functional
  #Scenario: To verify Toast message on failure of settings updation
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then Toast message on failure of settings updation as XXXXXXXX
#
  #@tc_Merge_Settings_43 @regression @functional
  #Scenario: To verify Toast message on failure of settings training
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then Toast message on failure of settings training as XXXXXXXX
#

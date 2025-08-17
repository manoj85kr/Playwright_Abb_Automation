@Skills_Settings @regression
Feature: Skills Settings Management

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

	@TC_Skills_Settings_01 @TC_Skills_Settings_02 @TC_Skills_Settings_03 @TC_Skills_Settings_04 @TC_Skills_Settings_05 @TC_Skills_Settings_06 @TC_Skills_Settings_07 @TC_Skills_Settings_08 @TC_Skills_Settings_09 @TC_Skills_Settings_10 @TC_Skills_Settings_11 @TC_Skills_Settings_12 @TC_Skills_Settings_13 @TC_Skills_Settings_14 @TC_Skills_Settings_15
	@TC_Skills_Settings_16 @TC_Skills_Settings_17 @TC_Skills_Settings_18 @TC_Skills_Settings_19 @TC_Skills_Settings_20
	@TC_Skills_Settings_21 @TC_Skills_Settings_22 @TC_Skills_Settings_23 @TC_Skills_Settings_24 @TC_Skills_Settings_25 
	@TC_Skills_Settings_26 @TC_Skills_Settings_27 @TC_Skills_Settings_28 @TC_Skills_Settings_29 @TC_Skills_Settings_30
	@TC_Skills_Settings_31 @TC_Skills_Settings_32 
  Scenario: Skill Settings from #TC_Skills_Settings_01 to TC_Skills_Settings_32
    Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    Then I observe the "Skill Settings" text is displayed
    And I observe the "Inherit Agent Setting" text is displayed
    And I observe the "To apply agent settings on your skill" text is displayed
    Then user should see Inherit Agent Settings toggle button
    And closing the side hug
    And when the user clicks the settings icon again, the side panel should reopen
    And the "Inherit Agent Settings" label and toggle should be visible in the side panel
    And the skill should inherit agent-level settings by default
    And the "Inherit Agent Settings" toggle should be enabled and turned ON
    And the agent-level settings should be reflected in the skill settings
    And the subtext below "Inherit Agent Settings" should be displayed as "To apply agent settings on your skill"
    And the user turns OFF the "Inherit Agent Settings" toggle
    And the toggle should now be turned OFF
    And the settings should be editable and updated successfully
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list
    And the selected model should be displayed in the dropdown
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 2048
    And the value should be updated in the Max Tokens textbox as 2048
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.9
    And the value should be updated in the temperature textbox as 0.9
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.9
    And the value should be updated in the TopP textbox as 0.9
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
    Then the user should be able to logout the application
    
  @TC_Skills_Settings_33 @TC_Skills_Settings_34 @TC_Skills_Settings_35 @TC_Skills_Settings_36 @TC_Skills_Settings_37 @TC_Skills_Settings_51
	Scenario: To verify user able to view the customized settings is updated properly in the side hug >> @TC_Skills_Settings_33 @TC_Skills_Settings_34 @TC_Skills_Settings_35 @TC_Skills_Settings_36 @TC_Skills_Settings_51
	Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And the toggle should now be turned OFF
    And the settings should be editable and updated successfully
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 2048 to 2000
    And the value should be updated in the Max Tokens textbox as 2000
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.9 to 0.5
    And the value should be updated in the temperature textbox as 0.5
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.9 to 0.5
    And the value should be updated in the TopP textbox as 0.5
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message
    And the message should be saved successfully
    And the Save button should be enabled
    And the user clicks the "Save" button    
    Then the success message 'settings have been saved' should be displayed
    And Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the value should be updated in the Max Tokens textbox as 2000
    And the value should be updated in the temperature textbox as 0.5
    And the value should be updated in the TopP textbox as 0.5
    And closing the side hug
    When the user turns ON the Inherit Agent Settings toggle button only
  	And the user able to view the prompt message as Custom Settings are already live
  	And the user able to click on "Yes" button on the prompt message
  	Then the success message 'settings have been saved' should be displayed
  	And the agent-level settings should be reflected in the skill settings page
  	And closing the side hug
  	Then the user should be able to logout the application
 
  @TC_Skills_Settings_38 @TC_Skills_Settings_39 @TC_Skills_Settings_41 @TC_Skills_Settings_42 @TC_Skills_Settings_43 @TC_Skills_Settings_44 @TC_Skills_Settings_58 @TC_Skills_Settings_59 @TC_Skills_Settings_60 @TC_Skills_Settings_61
  Scenario: @TC_Skills_Settings_38 @TC_Skills_Settings_39 @TC_Skills_Settings_41 @TC_Skills_Settings_42 @TC_Skills_Settings_43 @TC_Skills_Settings_44 @TC_Skills_Settings_58 @TC_Skills_Settings_59 @TC_Skills_Settings_60 @TC_Skills_Settings_61 - To verify user unable to update the settings once the Toggle button is in ON and the fields in the side hug should be disabled
    Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
    And check if LLM dropdown is disabled
    And To disable the toggle button in the inherit agent settings
    And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment updated."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
    And the agent-level settings should be reflected in the skill settings with LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1200" and Temp as "0.2" and TopP as "0.9" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
    When the user turns ON the Inherit Agent Settings toggle button only
  	And the user able to view the prompt message as Custom Settings are already live
  	And the user able to click on "Yes" button on the prompt message
  	Then the success message 'settings have been saved' should be displayed
  	And Click on the settings icon on the skill tile
    Then user should see Settings Side Hug appears
  	And updated agent-level settings as LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1200" and Temp as "0.2" and TopP as "0.9" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message should be reflected in the skill settings page
  	And closing the side hug
    Then the user should be able to logout the application
   
  @TC_Skills_Settings_40
  Scenario: TC_Skills_Settings_40 - To Verify updated Agent Settings will not be applied to the Skills where Toggle is OFF
  Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
  	And To disable the toggle button in the inherit agent settings
    And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
  	And Updating Skill Settings In The Settings Page With LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
  	And I am on the "AI Agent" tab
  	And I am on the "Skills" sub tab
    Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And updated agent-level settings as LLM as "ACE Flash Agent Premium (gemini-2.0-flash)" and Token as "1200" and Temp as "0.4" and TopP as "0.3" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)." fallback message should be reflected in the skill settings page
  	And closing the side hug
    Then the user should be able to logout the application
    
  @TC_Skills_Settings_45 @TC_Skills_Settings_46 @TC_Skills_Settings_47 @TC_Skills_Settings_48 @TC_Skills_Settings_49
  Scenario: @TC_Skills_Settings_45 @TC_Skills_Settings_46 @TC_Skills_Settings_47 @TC_Skills_Settings_48 @TC_Skills_Settings_49 - To verify user able to view the Confirmation Model for Unsaved Changes when user click on the "X" button 
  Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
  	And To disable the toggle button in the inherit agent settings
  	And closing the side hug
  	And I observe the "You have unsaved changes" text is displayed
    And I observe the "Any unsaved settings will be lost. Do you want to save before closing?" text is displayed
    When I observe the "No" button
    When I observe the "Yes" button
    And I click on the "Yes" button
    Then Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
    And To disable the toggle button in the inherit agent settings
    And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And closing the side hug
  	And I observe the "You have unsaved changes" text is displayed
    And I observe the "Any unsaved settings will be lost. Do you want to save before closing?" text is displayed
    When I observe the "No" button
    When I observe the "Yes" button
    And I click on the "No" button
    And updated agent-level settings as LLM as "ACE Flash Agent Premium (gemini-2.0-flash)" and Token as "1200" and Temp as "0.4" and TopP as "0.3" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)." fallback message should be reflected in the skill settings page
    And closing the side hug
  	And I observe the "You have unsaved changes" text is displayed
    And I observe the "Any unsaved settings will be lost. Do you want to save before closing?" text is displayed
    When I observe the "No" button
    When I observe the "Yes" button
    And I click on the "Yes" button
    Then Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
    And closing the side hug
    Then the user should be able to logout the application
    
  @TC_Skills_Settings_50 @TC_Skills_Settings_52 @TC_Skills_Settings_53 @TC_Skills_Settings_54 @TC_Skills_Settings_55 @TC_Skills_Settings_56 @TC_Skills_Settings_57
  Scenario: @TC_Skills_Settings_50 @TC_Skills_Settings_52 @TC_Skills_Settings_53 @TC_Skills_Settings_54 @TC_Skills_Settings_55 @TC_Skills_Settings_56 @TC_Skills_Settings_57 
  Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
  	And To disable the toggle button in the inherit agent settings
  	And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
    When the user turns ON the Inherit Agent Settings toggle button only
  	And the user able to view the prompt message as Custom Settings are already live
  	And the user able to click on "Yes" button on the prompt message
  	Then the success message 'settings have been saved' should be displayed  
  	And Updating Skill Settings In The Settings Page With LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
  	And I am on the "AI Agent" tab
  	And I am on the "Skills" sub tab	
  	And Click on the settings icon on the skill tile
    Then user should see Settings Side Hug appears
  	And updated agent-level settings as LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message should be reflected in the skill settings page
  	And closing the side hug
    Then the user should be able to logout the application
   
  @TC_Skills_Settings_62
  Scenario: TC_Skills_Settings_62 - To verify user able to view the saved changes properly with updated settings
		Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
  	And To disable the toggle button in the inherit agent settings
    And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
    Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And updated agent-level settings as LLM as "ACE Flash Agent Premium (gemini-2.0-flash)" and Token as "1200" and Temp as "0.4" and TopP as "0.3" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)." fallback message should be reflected in the skill settings page
    And closing the side hug
    Then the user should be able to logout the application
    
  @TC_Skills_Settings_63 @TC_Skills_Settings_64
  Scenario: @TC_Skills_Settings_63 @TC_Skills_Settings_64 - To verify user view the Save button is in Disabled State for New and Returning user To verify user able to view the Save button enabled when toggle is Off 
		Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
    Then the Save button should be "disabled"
  	And To disable the toggle button in the inherit agent settings
    And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
    Then the user should be able to logout the application

  @TC_Skills_Settings_65 @TC_Skills_Settings_66 @TC_Skills_Settings_67 @TC_Skills_Settings_68
  Scenario: @TC_Skills_Settings_65 @TC_Skills_Settings_66 @TC_Skills_Settings_67 @TC_Skills_Settings_68 - To verify user able to view the Training Details Column with the settings
  	Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And To verify toggle button in the inherit agent settings is enabled
  	And To disable the toggle button in the inherit agent settings
    And check if LLM dropdown is enabled
    And the user updates the LLM configuration settings
    And the user navigates to the "Model Configuration" section
    And the user clicks the model dropdown
    And the user selects a model from the list as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the selected model should be displayed in the dropdown as "ACE Flash Agent Premium (gemini-2.0-flash)"
    And the user navigates to the "Max Tokens" configuration section
    And the user slides the Max Tokens slider from 0 to 1200
    And the value should be updated in the Max Tokens textbox as 1200
    And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    And the user navigates to the "Temperature" configuration section
    And the user slides the temperature slider from 0.0 to 0.4
    And the value should be updated in the temperature textbox as 0.4
    And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    And the user navigates to the "Top P" configuration section
    And the user slides the Top P slider from 0.0 to 0.3
    And the value should be updated in the TopP textbox as 0.3
    And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    And the user navigates to the "Timeout Response" section
    And the user updates the timeout response message as "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)."
    And the message should be saved successfully
    And the user confirms the LLM configuration is updated
    And the Save button should be enabled
    And the user clicks the "Save" button    
    And the success message 'settings have been saved' should be displayed
    Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And updated agent-level settings as LLM as "ACE Flash Agent Premium (gemini-2.0-flash)" and Token as "1200" and Temp as "0.4" and TopP as "0.3" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (Custom Settings)." fallback message should be reflected in the skill settings page
    And closing the side hug
    And Navigate to AI Admin Screen
    And Navigate to Workspace Audit page
    And visiblity on the workspace audit when Training Details is "Skill Settings Updated"
    Then the user should be able to logout the application
    
  @TC_Skills_Settings_69
  Scenario: TC_Skills_Settings_69 - To verify user able to view the Training Details Column with “Skill Settings Inherited” when cust...
  Given Updating Skill Settings In The Settings Page With LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message
  	And I am on the "AI Agent" tab
  	And I am on the "Skills" sub tab
    Given Click on the settings icon on the skill tile
    When user should see Settings Side Hug appears
    And updated agent-level settings as LLM as "ACE Flash Agent Pro (gemini-2.0-flash-lite)" and Token as "1000" and Temp as "0.7" and TopP as "0.7" with "I apologize, but I'm taking longer than expected to process your request. Please try again in a moment (AI agentic)" fallback message should be reflected in the skill settings page
  	And closing the side hug
  	And Navigate to AI Admin Screen
    And Navigate to Workspace Audit page
    And visiblity on the workspace audit when Training Details is "AI Agent settings updated"
    Then the user should be able to logout the application
#--- below are not scripted
  #@TC_Skills_Settings_70
  #Scenario: TC_Skills_Settings_70 - To verify updated Setting for Inherit is properly updated in the yml file in prompt editor
    #Given user is logged into the Admin Console
    #When user navigates to AI admin
    #When user creates a workspace
    #When create intent / content in the workspace
    #When user navigates to the AI agent Tab
    #When user creates personality settings
    #When user creates skills
    #When user creates skills
    #When user clicks on settings icon
    #Then user should see Settings Side Hug appears
    #When user clicks on the element
    #When navigate to the prompt editor
    #When choose the intent mapped to the skill
    #When user updates the element
    #Then updated setting in custom / inherit should properly updated in the yml file in prompt editor
#
  #@TC_Skills_Settings_71
  #Scenario: TC_Skills_Settings_71 - To verify updated Setting for custom is properly updated in the yml file in prompt editor
    #Given user is logged into the Admin Console
    #When user navigates to AI admin
    #When user creates a workspace
    #When create intent / content in the workspace
    #When user navigates to the AI agent Tab
    #When user creates personality settings
    #When user creates skills
    #When user creates skills
    #When user clicks on settings icon
    #Then user should see Settings Side Hug appears
    #When user clicks on the element
    #When navigate to the prompt editor
    #When choose the intent mapped to the skill
    #When user updates the element
    #Then updated setting for custom should properly updated in the yml file in prompt editor
#
  #@TC_Skills_Settings_72
  #Scenario: TC_Skills_Settings_72 - To verify Bot Response Properly for the Custom Settings Skill
    #Given user is logged into the Admin Console
    #When user navigates to AI admin
    #When user creates a workspace
    #When create intent / content in the workspace
    #When user navigates to the AI agent Tab
    #When user creates personality settings
    #When user creates skills
    #When user creates skills
    #When user clicks on settings icon
    #Then user should see Settings Side Hug appears
    #When user clicks on the element
    #When navigate to the prompt editor
    #When choose the intent mapped to the skill
    #When user updates the element
    #When test through api
    #Then bot response should be properly for the custom settings skill
#
  #@TC_Skills_Settings_73
  #Scenario: TC_Skills_Settings_73 - To Verify Bot response properly for the Inherit settings skill
    #Given user is logged into the Admin Console
    #When user navigates to AI admin
    #When user creates a workspace
    #When create intent / content in the workspace
    #When user navigates to the AI agent Tab
    #When user creates personality settings
    #When user creates skills
    #When user creates skills
    #When user clicks on settings icon
    #Then user should see Settings Side Hug appears
    #When user clicks on the element
    #When navigate to the prompt editor
    #When choose the intent mapped to the skill
    #When user updates the element
    #When test through api
    #Then bot response should be properly for the inherit settings skill
#
  #@TC_Skills_Settings_74
  #Scenario: TC_Skills_Settings_74 - To verify Bot response based on the settings in inference
    #Given user is logged into the Admin Console
    #When user navigates to AI admin
    #When user creates a workspace
    #When create intent / content in the workspace
    #When user navigates to the AI agent Tab
    #When user creates personality settings
    #When user creates skills
    #When user creates skills
    #When user clicks on settings icon
    #Then user should see Settings Side Hug appears
    #When user clicks on the element
    #When navigate to the prompt editor
    #When choose the intent mapped to the skill
    #When user updates the element
    #When test through api
    #Then bot response should be based on the settings in inference
#
  #@TC_Skills_Settings_75
  #Scenario: TC_Skills_Settings_75 - To verify Bot response based on the whatsapp configurations
    #Given user is logged into the Admin Console
    #When user navigates to AI admin
    #When user creates a workspace
    #When create intent / content in the workspace
    #When user navigates to the AI agent Tab
    #When user creates personality settings
    #When user creates skills
    #When user creates skills
    #When user clicks on settings icon
    #Then user should see Settings Side Hug appears
    #When user clicks on the element
    #When navigate to the prompt editor
    #When choose the intent mapped to the skill
    #When user updates the element
    #When test through jb + whatsapp
    #Then bot response should be based on the whatsapp configurations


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

#	@TC_Skills_Settings_01 @TC_Skills_Settings_02 @TC_Skills_Settings_03 @TC_Skills_Settings_04 @TC_Skills_Settings_05 @TC_Skills_Settings_06 @TC_Skills_Settings_07 @TC_Skills_Settings_08 @TC_Skills_Settings_09 @TC_Skills_Settings_10 @TC_Skills_Settings_11 @TC_Skills_Settings_12 @TC_Skills_Settings_13 @TC_Skills_Settings_14 @TC_Skills_Settings_15
#	@TC_Skills_Settings_16 @TC_Skills_Settings_17 @TC_Skills_Settings_18 @TC_Skills_Settings_19 @TC_Skills_Settings_20
#	@TC_Skills_Settings_21 @TC_Skills_Settings_22 @TC_Skills_Settings_23 @TC_Skills_Settings_24 @TC_Skills_Settings_25 
#	@TC_Skills_Settings_26 @TC_Skills_Settings_27 @TC_Skills_Settings_28 @TC_Skills_Settings_29 @TC_Skills_Settings_30
#	@TC_Skills_Settings_31 @TC_Skills_Settings_32 
  #Scenario: Skill Settings from #TC_Skills_Settings_01 to TC_Skills_Settings_32
    #Given Click on the settings icon on the skill tile
    #When user should see Settings Side Hug appears
    #Then I observe the "Skill Settings" text is displayed
    #And I observe the "Inherit Agent Setting" text is displayed
    #And I observe the "To apply agent settings on your skill" text is displayed
    #Then user should see Inherit Agent Settings toggle button
    #And closing the side hug
    #And when the user clicks the settings icon again, the side panel should reopen
    #And the "Inherit Agent Settings" label and toggle should be visible in the side panel
    #And the skill should inherit agent-level settings by default
    #And the "Inherit Agent Settings" toggle should be enabled and turned ON
    #And the agent-level settings should be reflected in the skill settings
    #And the subtext below "Inherit Agent Settings" should be displayed as "To apply agent settings on your skill"
    #And the user turns OFF the "Inherit Agent Settings" toggle
    #And the toggle should now be turned OFF
    #And the settings should be editable and updated successfully
    #And the user updates the LLM configuration settings
    #And the user navigates to the "Model Configuration" section
    #And the user clicks the model dropdown
    #And the user selects a model from the list
    #And the selected model should be displayed in the dropdown
    #And the user navigates to the "Max Tokens" configuration section
    #And the user slides the Max Tokens slider from 0 to 2048
    #And the value should be updated in the Max Tokens textbox as 2048
    #And the helper text should be "Sets the maximum length of the response; higher values allow longer responses."
    #And the user navigates to the "Temperature" configuration section
    #And the user slides the temperature slider from 0.0 to 0.9
    #And the value should be updated in the temperature textbox as 0.9
    #And the helper text should be "Adjusts randomness in text generation. Higher values produce more creative outputs. It's generally recommended to alter this or Top-p but not both."
    #And the user navigates to the "Top P" configuration section
    #And the user slides the Top P slider from 0.0 to 0.9
    #And the value should be updated in the TopP textbox as 0.9
    #And the helper text should be "Controls diversity in generation. Lower values make output more focused by limiting choices. It's generally recommended to alter this or temperature but not both."
    #And the user navigates to the "Timeout Response" section
    #And the user updates the timeout response message
    #And the message should be saved successfully
    #And the user confirms the LLM configuration is updated
    #And the Save button should be enabled
    #And the user clicks the "Save" button    
    #And the success message 'settings have been saved' should be displayed
    #Then the user should be able to logout the application
    
  @TC_Skills_Settings_33 @TC_Skills_Settings_34 @TC_Skills_Settings_35 @TC_Skills_Settings_36 @TC_Skills_Settings_51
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
  	
  #@TC_Skills_Settings_14
  #Scenario: TC_Skills_Settings_14 - To verify user able to update the settings upon turn off the toggle button
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #Then user should be able to update the settings upon turn off the toggle button
#
  #@TC_Skills_Settings_15
  #Scenario: TC_Skills_Settings_15 - To verify user able to change the LLM Configuration in updating the Model dropdown
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to change the llm configuration in updating the model dropdown
#
  #@TC_Skills_Settings_16
  #Scenario: TC_Skills_Settings_16 - To verify user able to select the Model from dropdown values
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to select the model from dropdown values
#
  #@TC_Skills_Settings_17
  #Scenario: TC_Skills_Settings_17 - To verify user able to change the LLM Configuration in updating the Max token Slider
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to change the llm configuration in updating the max token slider
#
  #@TC_Skills_Settings_18
  #Scenario: TC_Skills_Settings_18 - To verify user able to slide the Max token Slider from Zero to Max Values of 2048
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to slide the max token slider from zero to max values of 2048
#
  #@TC_Skills_Settings_19
  #Scenario: TC_Skills_Settings_19 - To verify user able to view the slide value is identified Properly in the Values text box
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view the slide value is identified properly in the values text box
#
  #@TC_Skills_Settings_20
  #Scenario: TC_Skills_Settings_20 - To verify user able to view the helper text as Sets the maximum length of the response; higher va...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view the helper text as sets the maximum length of the response; higher values allow longer responses.
#
  #@TC_Skills_Settings_21
  #Scenario: TC_Skills_Settings_21 - To verify user able to change the LLM Configuration in updating the Temp Slider
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to change the llm configuration in updating the temp slider
#
  #@TC_Skills_Settings_22
  #Scenario: TC_Skills_Settings_22 - To verify user able to slide the Temp Slider from Zero to Max Values of 1.0
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to slide the temp slider from zero to max values of 1.0
#
  #@TC_Skills_Settings_23
  #Scenario: TC_Skills_Settings_23 - To verify user able to view the slide value is identified Properly in the Values text box
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view the slide value is identified properly in the values text box
#
  #@TC_Skills_Settings_24
  #Scenario: TC_Skills_Settings_24 - To verify user able to view the helper text as Adjusts randomness in text generation. Higher valu...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view the helper text as adjusts randomness in text generation. higher values produce more creative outputs. it’s generally recommended to alter this or top-p but not both.
#
  #@TC_Skills_Settings_25
  #Scenario: TC_Skills_Settings_25 - To verify user able to change the LLM Configuration in updating the Top P
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to change the llm configuration in updating the top p
#
  #@TC_Skills_Settings_26
  #Scenario: TC_Skills_Settings_26 - To verify user able to slide the Top P Slider from Zero to Max Values of 1.0
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to slide the top p slider from zero to max values of 1.0
#
  #@TC_Skills_Settings_27
  #Scenario: TC_Skills_Settings_27 - To verify user able to view the slide value is identified Properly in the Values text box
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view the slide value is identified properly in the values text box
#
  #@TC_Skills_Settings_28
  #Scenario: TC_Skills_Settings_28 - To verify user able to view the helper text as Controls diversity in generation. Lower values mak...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view the helper text as controls diversity in generation. lower values make output more focused by limiting choices. it’s generally recommended to alter this or temperature but not both.
#
  #@TC_Skills_Settings_29
  #Scenario: TC_Skills_Settings_29 - To verify user able to update the Time out Reponse in the fields
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to update the time out reponse in the fields
#
  #@TC_Skills_Settings_30
  #Scenario: TC_Skills_Settings_30 - To verify user able to view save button is in enabled state
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to view save button is in enabled state
#
  #@TC_Skills_Settings_31
  #Scenario: TC_Skills_Settings_31 - To verify user able to click on the Save button
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #Then user should be able to click on the save button
#
  #@TC_Skills_Settings_32
  #Scenario: TC_Skills_Settings_32 - To verify user able to view the success message on click on save button as Your skill “XXXXXXX” s...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #Then user should be able to view the success message on click on save button as your skill “xxxxxxx” settings have been saved
#
  #@TC_Skills_Settings_33
  #Scenario: TC_Skills_Settings_33 - To verify user able to view the customized settings is updated properly in the side hug
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #Then user should be able to view the customized settings is updated properly in the side hug
#
  #@TC_Skills_Settings_34
  #Scenario: TC_Skills_Settings_34 - To verify user able to view the customized settings is updated properly in the side hug when togg...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #Then customized settings should update properly in the side hug when toggle is off
#
  #@TC_Skills_Settings_35
  #Scenario: TC_Skills_Settings_35 - To verify user able to view the Agent settings when the toggle Button is ON
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #Then agent settings should be displayed when the toggle button is on
#
  #@TC_Skills_Settings_36
  #Scenario: TC_Skills_Settings_36 - To Verify if user clicks on the toggle button ON after updating the Custom settings. its will pic...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #Then user clicks on the toggle button on after updating the custom settings. its should pick the agent settings
#
  #@TC_Skills_Settings_37
  #Scenario: TC_Skills_Settings_37 - To verify if user clicks on the toggle button OFF, then it will pick the existing Custom settings
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #Then user clicks on the toggle button off, then it should pick the existing custom settings
#
  #@TC_Skills_Settings_38
  #Scenario: TC_Skills_Settings_38 - To verify user unable to update the settings once the Toggle button is in ON and the fields in th...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #Then user should not be able to update the settings once the toggle button is in on and the fields in the side hug should be disabled
#
  #@TC_Skills_Settings_39
  #Scenario: TC_Skills_Settings_39 - To Verify updated Agent Settings will be applied to the Skills where Toggle is ON
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #Then updated agent settings should be applied to the skills where toggle is on
#
  #@TC_Skills_Settings_40
  #Scenario: TC_Skills_Settings_40 - To Verify updated Agent Settings will not be applied to the Skills where Toggle is OFF
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user saves the changes
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on toggle button
    #Then updated agent settings should not be applied to the skills where toggle is off
#
  #@TC_Skills_Settings_41
  #Scenario: TC_Skills_Settings_41 - To verify user able to view I button near the toggle button
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #When mouse hover on the i button
    #Then user should be able to view i button near the toggle button
#
  #@TC_Skills_Settings_42
  #Scenario: TC_Skills_Settings_42 - To verify user able to moude hover on the i button
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #When mouse hover on the i button
    #Then user should be able to mouse hover on the i button
#
  #@TC_Skills_Settings_43
  #Scenario: TC_Skills_Settings_43 - To verify it will shows the Model, Temp, Top_P Max Token & Timeout Response values from default s...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #When mouse hover on the i button
    #Then user should be able to view the model, temp, top_p max token & timeout response values from default setting when toggle button is on
#
  #@TC_Skills_Settings_44
  #Scenario: TC_Skills_Settings_44 - To verify user mouse hover on i button after toggle button is OFF it should show the Model, Temp,...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #When user updates the element
    #When user clicks on the element
    #Then user should see the expected result
    #When user clicks on Settings Side Hug
    #When user clicks on toggle button
    #When mouse hover on the i button
    #Then user should be able to mouse hover on i button after toggle button is off it should show the model, temp, top_p max token & timeout response values from agent setting
#
  #@TC_Skills_Settings_58
  #Scenario: TC_Skills_Settings_58 - To verify user able to view the settings will be available for preview only if toggle button is i...
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #Then user should be able to view the settings will be available for preview only if toggle button is in on
#
  #@TC_Skills_Settings_59
  #Scenario: TC_Skills_Settings_59 - To verify user will not be able to edit the settings when toggle is ON
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #Then user should not be able to edit the settings when toggle is on
#
  #@TC_Skills_Settings_60
  #Scenario: TC_Skills_Settings_60 - To verify user able to turn off setting toggle button to edit the settings
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #Then user should be able to turn off setting toggle button to edit the settings
#
  #@TC_Skills_Settings_61
  #Scenario: TC_Skills_Settings_61 - To verify user able to click on the save button
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #Then user should be able to click on the save button
#
  #@TC_Skills_Settings_62
  #Scenario: TC_Skills_Settings_62 - To verify user able to view the saved changes properly with updated settings
#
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
    #Then user should see Inherit Agent Settings label and toggle button
    #When user clicks on toggle button
    #Then user should be able to view the saved changes properly with updated settings
#
  #@TC_Skills_Settings_67
  #Scenario: TC_Skills_Settings_67 - To verify user able to view the Training Details Column with the settings
#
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
    #When user updates the element
    #Then user should be able to view the training details column with the settings
#
  #@TC_Skills_Settings_68
  #Scenario: TC_Skills_Settings_68 - To verify user able to view the Training Details Column with “Skill Settings Updated” when custom...
#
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
    #When user updates the element
    #Then user should be able to view the training details column with “skill settings updated” when custom setting are saved
#
  #@TC_Skills_Settings_69
  #Scenario: TC_Skills_Settings_69 - To verify user able to view the Training Details Column with “Skill Settings Inherited” when cust...
#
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
    #Then user should be able to view the training details column with “skill settings inherited” when custom setting are saved
#
  #@TC_Skills_Settings_70
  #Scenario: TC_Skills_Settings_70 - To verify updated Setting for Inherit is properly updated in the yml file in prompt editor
#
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
#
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
#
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
#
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
#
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
#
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


#@ai_admin @automated @enhanced_instructions_addition_ui
#Feature: Enhanced Instructions Addition UI Management
  #Feature for managing Enhanced Instructions Addition UI functionality in AI Admin Console
#
  #@tc_Enhanced Instructions Addition UI_01 @regression @functional
  #Scenario: To verify user able to view the Text box is appearing to add prompt in the skills page
    #User can add prompt in a single para or multiple text box depending upon the data type returned for the instruction fields (string or list). Ex Skill Objective is returned as a string and Engagement rules as list.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then Text box should appear to add prompt in the skills page
#
  #@tc_Enhanced Instructions Addition UI_02 @regression @functional
  #Scenario: To verify user able to view the prompt text box in single text box or Multiple text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the prompt text box in single text box or Multiple text box
#
  #@tc_Enhanced Instructions Addition UI_03 @regression @functional
  #Scenario: To verify user able to view the text box type is appearing based on the Data type
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the text box type is appearing based on the Data type
#
  #@tc_Enhanced Instructions Addition UI_04 @regression @functional
  #Scenario: To verify user able to view the single text box appears when data type is string
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the  single text box appears when data type is string
#
  #@tc_Enhanced Instructions Addition UI_05 @regression @functional
  #Scenario: To verify user able to view the Multiple text box appears when data type is List
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the  Multiple text box appears when data type is List
#
  #@tc_Enhanced Instructions Addition UI_06 @regression @functional
  #Scenario: To verify user able to view the Multiple text box when data type is list type in engagement rules
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the  Multiple text box when data type is list type in engagement rules
#
  #@tc_Enhanced Instructions Addition UI_07 @regression @functional
  #Scenario: To verify user able to view single text box with Clear Prompts and Save Button
    #When data type is string only then a single text field will be shown with no option to add or delete rows
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the single text box with Clear Prompts and Save Button
#
  #@tc_Enhanced Instructions Addition UI_08 @regression @functional
  #Scenario: To verify user will not able to view add or Delete rows option for Single text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should not be able to view add or Delete rows option for Single text box
#
  #@tc_Enhanced Instructions Addition UI_09 @regression @functional
  #Scenario: To verify user able to view the Add and Delete rows Options for Multiple text box
    #Functionality to add or delete multiple text box when data type is returned as list
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the Add and Delete rows Options for Multiple text box
#
  #@tc_Enhanced Instructions Addition UI_10 @regression @functional
  #Scenario: To verify user able to view the Add and Delete rows will be available in the list data type
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the Add and Delete rows will be available in the list data type
#
  #@tc_Enhanced Instructions Addition UI_11 @regression @functional
  #Scenario: To verify user able to save skill instructions using the multiple text box modal
    #When skill instructions are saved in the modal then they should be visible in skill creation screen along with the serial number
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the save skill instructions using the multiple text box modal
#
  #@tc_Enhanced Instructions Addition UI_12 @regression @functional
  #Scenario: To verify user able to view the saved instructions in the skills engagement rules
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the text box
    #Then User should be able to view the saved instructions in the skills engagement rules
#
  #@tc_Enhanced Instructions Addition UI_13 @regression @functional
  #Scenario: To verify user able to view the serial number for the saved instructions in the skill engagement rules
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #Then User should be able to view the serial number for the saved instructions in the skill engagement rules
#
  #@tc_Enhanced Instructions Addition UI_14 @regression @functional
  #Scenario: To verify user able to view the +Add button in the List type text box
    #Max 10 rows can be added inside a single text field and post that scroll will appear if more rows are added
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #Then User should be able to view the +Add button in the List type text box
#
  #@tc_Enhanced Instructions Addition UI_15 @regression @functional
  #Scenario: To verify user able to click on the +Add button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #Then User should be able to click on the +Add button
#
  #@tc_Enhanced Instructions Addition UI_16 @regression @functional
  #Scenario: To verify user able to view the new Text box is appears in the prompt
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #Then User should be able to view the new Text box is appears in the prompt
#
  #@tc_Enhanced Instructions Addition UI_17 @regression @functional
  #Scenario: To verify user able to view the Delete button next to the newly created text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Delete button
    #Then User should be able to view the Delete button next to the newly created text box
#
  #@tc_Enhanced Instructions Addition UI_18 @regression @functional
  #Scenario: To verify user able to view the serial number against the newly created text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Serial Number
    #Then User should be able to view the serial number against the newly created text box
#
  #@tc_Enhanced Instructions Addition UI_19 @regression @functional
  #Scenario: To verify user able to view the scrolling options to view all the text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Serial Number
    #And Observe the Scrolling
    #Then User should be able to view the scrolling options to view all the text box
#
  #@tc_Enhanced Instructions Addition UI_20 @regression @functional
  #Scenario: To verify user able to add more than 10 rows
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Serial Number
    #And Observe the Scrolling
    #Then User should be able to add more than 10 rows
#
  #@tc_Enhanced Instructions Addition UI_21 @regression @functional
  #Scenario: To verify user will be able to add more than 10 rows
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Serial Number
    #And Observe the Scrolling
    #Then User will be able to add more than 10 rows
#
  #@tc_Enhanced Instructions Addition UI_22 @regression @functional
  #Scenario: To verify +Add button will be enabled when it reaches 10 rows
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Serial Number
    #And Observe the Scrolling
    #Then +Add button will be enabled when it reaches 10 rows
#
  #@tc_Enhanced Instructions Addition UI_23 @regression @functional
  #Scenario: To verify user able to view the Save and Clear prompt buttons
    #Functionality to save or clear added prompt
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #Then User should be able to view the Save and Clear prompt buttons
#
  #@tc_Enhanced Instructions Addition UI_24 @regression @functional
  #Scenario: To verify user able to click on Save button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Save button
    #Then User should be able to click on Save button
#
  #@tc_Enhanced Instructions Addition UI_25 @regression @functional
  #Scenario: To verify user able to click on the Clear prompts button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Clear prompts
    #Then User should be able to click on the Clear prompts button
#
  #@tc_Enhanced Instructions Addition UI_26 @regression @functional
  #Scenario: To verify user able to view the Data is cleared when click on the clear prompts
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Clear prompts
    #Then User should be able to view the Data is cleared when click on the clear prompts
#
  #@tc_Enhanced Instructions Addition UI_27 @regression @functional
  #Scenario: To verify user unable to save the prompt if the content is empty
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Clear prompts
    #Then User should not be able to save the prompt if the content is empty
#
  #@tc_Enhanced Instructions Addition UI_28 @regression @functional
  #Scenario: To verify user able to enter the content in the text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Clear prompts
    #And Enter the context in the text box
    #Then User able to enter the content in the text box
#
  #@tc_Enhanced Instructions Addition UI_29 @regression @functional
  #Scenario: To verify user should not be able to add more than 5000 character limit
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Clear prompts
    #And Enter the context in the text box
    #Then User should not be able to able to add more than 5000 character limit
#
  #@tc_Enhanced Instructions Addition UI_30 @regression @functional
  #Scenario: To verify user able to view the error message as Max 5000 Character limit is exceeded if exceeds the character limit
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Observe the Save and Clear prompts
    #And Click on Clear prompts
    #And Enter the context in the text box
    #Then User should be able to view the error message as Max 5000 Character limit is exceeded if exceeds the character limit
#
  #@tc_Enhanced Instructions Addition UI_31 @regression @functional
  #Scenario: To verify user able to view the Save and +Add button is in disabled status if the error message is appears
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Save & Add button
    #Then User should be able to view the Save and +Add button is in disabled status if the error message is appears
#
  #@tc_Enhanced Instructions Addition UI_32 @regression @functional
  #Scenario: To verify user able to view the X icon on the Modal
    #X icon to close the modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Save & Add button
    #And X icon on the modal
    #Then User should be able to view the X icon on the Modal
#
  #@tc_Enhanced Instructions Addition UI_33 @regression @functional
  #Scenario: To verify user able to click on the X button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Save & Add button
    #And Click on X icon on the modal
    #Then User should be able to click on the X button
#
  #@tc_Enhanced Instructions Addition UI_34 @regression @functional
  #Scenario: To verify user able to close the prompt on click
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Save & Add button
    #And Click on X icon on the modal
    #Then User should be able to close the prompt on click
#
  #@tc_Enhanced Instructions Addition UI_35 @regression @functional
  #Scenario: To verify New / returning user able to view the Clear Prompt will be active if any content is present in the text box
    #Clear Prompt
#For New & Returning User: It will always be active if any text content is present. Will become inactive if all the content is removed
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Clear prompt
    #Then New / returning user able to view the Clear Prompt will be active if any content is present in the text box
#
  #@tc_Enhanced Instructions Addition UI_36 @regression @functional
  #Scenario: To verify user able to click on the Clear Prompt to clear the data.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Click the Clear prompt
    #Then User should be able to click on the Clear Prompt to clear the data.
#
  #@tc_Enhanced Instructions Addition UI_37 @regression @functional
  #Scenario: To verify user able to view the Clear Prompt button is disabled status when there is no data
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Clear prompt
    #Then User should be able to view the Clear Prompt button is disabled status when there is no data
#
  #@tc_Enhanced Instructions Addition UI_38 @regression @functional
  #Scenario: To verify once the data is entered, again Clear propmt will be active
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Clear prompt
    #Then once the data is entered, again Clear propmt will be active
#
  #@tc_Enhanced Instructions Addition UI_39 @regression @functional
  #Scenario: To verify New / returning user able to view the Save Button will be disabled.
    #Save Button:
#For new & Returning user: It will be in disabled stated if user didn’t make any change. Will become enabled when user starts editing
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Save button
    #Then New / returning user able to view the Save Button will be disabled.
#
  #@tc_Enhanced Instructions Addition UI_40 @regression @functional
  #Scenario: To verify user able to view the Save Button will be active once any changes / updates are done in the text box
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Observe the Save button
    #Then User should be able to view the Save Button will be active once any changes / updates are done in the text box
#
  #@tc_Enhanced Instructions Addition UI_41 @regression @functional
  #Scenario: To verify user able to click on the save button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Click the Save button
    #Then User should be able to click on the save button
#
  #@tc_Enhanced Instructions Addition UI_42 @regression @functional
  #Scenario: To verify data is saved properly
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And CLick on the +Add button
    #And Observe the New Text box
    #And Enter the context in the text box
    #And Click the Save button
    #And Observe the saved data
    #Then data is saved properly
#
  #@tc_Enhanced Instructions Addition UI_43 @regression @functional
  #Scenario: To verify user able to add text box when data type returned is list
    #Acceptance Ceriteria:
#User should be able to add or delete text box when data type returned is list
#User can not add or delete text box when data type returned is string
#skill instructions in the skill creation screen should be visible along with the serial number
#Max 10 rows can be added in a single text box without scroll
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #Then User should be able to add text box when data type returned is list
#
  #@tc_Enhanced Instructions Addition UI_44 @regression @functional
  #Scenario: To verify user able to delete text box when data type returned is list
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #Then User should be able to delete text box when data type returned is list
#
  #@tc_Enhanced Instructions Addition UI_45 @regression @functional
  #Scenario: To verify user not able to add text box when data type returned is String
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #Then User should be able to add text box when data type returned is String
#
  #@tc_Enhanced Instructions Addition UI_46 @regression @functional
  #Scenario: To verify user not able to delete text box when data type returned is String
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #Then User should be able to delete text box when data type returned is String
#
  #@tc_Enhanced Instructions Addition UI_47 @regression @functional
  #Scenario: To verify user able to view skill instructions in the skill creation screen should be visible along with the serial number
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #Then User should be able to view skill instructions in the skill creation screen should be visible along with the serial number
#
  #@tc_Enhanced Instructions Addition UI_48 @regression @functional
  #Scenario: To verify user able to add Max 10 rows  in a single text box without scroll
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Click on the Generate Instructions
    #And Click on the engagement rules box
    #And Click on Add button
    #Then User should be able to add Max 10 rows  in a single text box without scroll
#

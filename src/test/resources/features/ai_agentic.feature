@ai_agent @development
Feature: AI Agent Personality Validation
  As an AI Admin user
  I want to configure and validate AI Agent personality settings
  So that I can create properly configured AI agents with appropriate personality traits

  Background:
    Given the user is logged into the application
  	
 	@agent_personality 
  Scenario: Verify user able to add Agent Personality (System Prompt) tc_ai_agent_08 to tc_ai_agent_31,34,
		When the user clicks on the create workspace button
    And the user creates a generic workspace
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
   	Then the workspace status should be "Ready"
    And I am on the "AI Agent" tab
    And I click on the "Get Started" button
    Given I am on the "Agent Personality" sub tab
    When I enter "AB" in the "Agent Name" Field
    Then it should show error message as "Agent Name must be at least 3 characters long"
    When I enter "ABC" in the "Agent Name" Field
    Then it should accept the character with Agent name Field
    When I enter "sajlfbhlshblhaljs hsjlahgal shglaalshdlga sdalsh a" in the "Agent Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Agent@123" in the "Agent Name" Field
    Then it should show error message as "Special characters not allowed. Space is allowed but Name can’t be blank."
    When I enter "   " in the "Agent Name" Field
    And it should show error message as "Special characters not allowed. Space is allowed but Name can't be blank."
    When I enter "   " in the "Agent Name" Field
    And it should show error message as "Special characters not allowed. Space is allowed but Name can't be blank."
    When I enter "Clara" in the "Agent Name" Field
    Then it should accept the character with Agent name Field
		When I locate the "Behavior" options
		Then dropdown should display "behaviour" as "Clever and Playful"
		Then dropdown should display "behaviour" as "Ideal for Marketing use case" subtext
  	Then dropdown should display "behaviour" as "Empathetic and Supportive"
		Then dropdown should display "behaviour" as "Ideal for Support use case" subtext
 		Then dropdown should display "behaviour" as "Respectful and Persuasive"
		Then dropdown should display "behaviour" as "Ideal for Sales use case" subtext
		Then dropdown should display "behaviour" as "Professional and Positive"
		Then dropdown should display "behaviour" as "Ideal for Generic use case" subtext
		When I locate the "Language Style" options
		Then dropdown should display "languageStyle" as "Sophisticated"
		Then dropdown should display "languageStyle" as "Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined." subtext
  	Then dropdown should display "languageStyle" as "Straightforward"
		Then dropdown should display "languageStyle" as "Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point." subtext
		Then dropdown should display "languageStyle" as "Technical"
		Then dropdown should display "languageStyle" as "Generally used for Developer tools, technical documentation, or IT support. Tone: Precise, Factual, and Objective" subtext
		When I locate the "Use Emoticons" options
		Then dropdown should display as "Never"
  	Then dropdown should display as "Occasionally"
  	Then dropdown should display as "Frequently"
		When I locate the "Additional Remark" options
		When I enter " " in the "Additional Remark" Field
		When I enter "This is Testing" in the "Greeting Message" Field 
		And I click on the "Preview" button
		And I click on the back button
		When I locate the "Additional Remark" options
		When I enter "A" in the "Additional Remark" Field
		When I enter "This is Testing" in the "Greeting Message" Field
		And I click on the "Preview" button
		And I click on the back button
		When I locate the "Additional Remark" options
		When I enter "fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnakjsa" in the "Additional Remark" Field
		When I enter "This is Testing" in the "Greeting Message" Field
		And I click on the "Preview" button
		And I click on the back button
		When I locate the "Additional Remark" options
		When I enter "fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnak alsdnbjkank fslbnakjsaq" in the "Additional Remark" Field
		And it should show error message as "Additional remarks must not exceed 250 characters"
		When I locate the "Additional Remark" options
		When I enter "Hello, this is a test. こんにちは" in the "Greeting Message" Field
	 	When I enter " " in the "Greeting Message" Field
    And it should show error message as "Greeting message cannot be empty"
		When I enter "A" in the "Greeting Message" Field
    Then it should accept the character with Greeting Message Field
    When I enter "naldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldnaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlanbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlan" in the "Greeting Message" Field
    And it should show error message as "Greeting message must not exceed 1024 characters"
    When I enter "naldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldnaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlanasfkbnljasnfnaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldasndlbnasljdnbjlanlnlannaldbnlannaldbnlannaldbnlan" in the "Greeting Message" Field
    And it should show error message as "Greeting message must not exceed 1024 characters"
    
    
    
    
    

  #@greetings_message @tc_ai_agent_35
  #Scenario: Verify Greetings Message Functionality and Constraints
    #Given I am on the Agent Personality section
    #When I locate the "Greetings Message" field
    #Then Greetings Message field should be displayed
#
  #@greetings_message @tc_ai_agent_36
  #Scenario: Verify user able to enter a greetings message with fewer than 1 character
    #Given I am on the Agent Personality section
    #When I enter "" in the "Greetings Message" field
    #And I attempt to save
    #Then it should show error message as "Greeting message cannot be empty"
#
  #@greetings_message @tc_ai_agent_37
  #Scenario: Verify user able to enter a greetings message with exactly 1 character
    #Given I am on the Agent Personality section
    #When I enter "A" in the "Greetings Message" field
    #And I attempt to save
    #Then it should accept the minimum character
#
  #@greetings_message @tc_ai_agent_38
  #Scenario: Verify user able to enter a greetings message with exactly 1024 characters for WhatsApp
    #Given I am on the Agent Personality section
    #When I enter a string with 1024 "A" characters in the "Greetings Message" field
    #And I attempt to save
    #Then greetings message with exactly 1024 characters should be saved and show properly in WhatsApp
    #And in Instagram it should be 1000 characters
#
  #@greetings_message @tc_ai_agent_39
  #Scenario: Verify user able to enter a greetings message with more than 1024 characters for WhatsApp
    #Given I am on the Agent Personality section
    #When I enter a string with 1025 "A" characters in the "Greetings Message" field
    #And I attempt to save
    #Then it should show error message as "Greeting message must not exceed 1024 characters"
#
  #@greetings_message @tc_ai_agent_40
  #Scenario: Verify user able to enter a greetings message with emojis and set Emoticon field to Never
    #Given I am on the Agent Personality section
    #When I enter "Hello! 😊" in the "Greetings Message" field
    #And I set the Emoticon field to "Never"
    #And I attempt to save
    #Then it should allowed to save the greeting message with emojis
#
  #@greetings_message @tc_ai_agent_41
  #Scenario: Verify emojis will not be shown in channels when Never option is selected
    #Given I am on the Agent Personality section
    #When I select the "Never" option for emoticons
    #And I enter emojis in greeting message
    #Then emojis will not be shown in channels when "Never" option is selected
#
  #@greetings_message @tc_ai_agent_42
  #Scenario: Verify user able to enter a greetings message with emojis and set Emoticon field to Occasionally
    #Given I am on the Agent Personality section
    #When I enter "Hello! 😊" in the "Greetings Message" field
    #And I set the Emoticon field to "Occasionally"
    #And I attempt to save
    #Then greetings message with emojis should show the message in channels
#
  #@greetings_message @tc_ai_agent_43
  #Scenario: Verify user able to enter a greetings message with emojis and set Emoticon field to Frequently
    #Given I am on the Agent Personality section
    #When I enter "Hello! 😊" in the "Greetings Message" field
    #And I set the Emoticon field to "Frequently"
    #And I attempt to save
    #Then greetings message with emojis should show the message in channels
#
  #@greetings_message @tc_ai_agent_44
  #Scenario: Verify user able to view the message in WhatsApp and Instagram channels
    #Given I am on the Agent Personality section
    #When I locate the "Greetings Message" field
    #Then message should be visible in WhatsApp and Instagram channels 
    #
   #@new_user_experience @tc_ai_agent_45
  #Scenario: Verify user able to view Initially, only the Agent Personality sub-tab enabled
    #Given I am on the AI Agent section
    #When I enter all the fields in the Agent Personality section
    #Then "Agent Personality" sub-tab should be enabled
    #And other sub-tabs should be disabled
#
  #@cancel_functionality @tc_ai_agent_46
  #Scenario: Verify Cancel Button Functionality and Confirmation Popup
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I click on the "Cancel" button
    #Then Cancel Button Functionality and Confirmation Popup should display
#
  #@cancel_functionality @tc_ai_agent_47
  #Scenario: Verify if user clicks on the Cancel button, it shows the confirmation popup
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I click on the "Cancel" button
    #Then confirmation popup should be displayed
#
  #@cancel_functionality @tc_ai_agent_48
  #Scenario: Verify that the user is redirected to the landing page
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I click on the "Cancel" button
    #And confirmation popup appears
    #And I click on Confirm button
    #Then user should be redirected to the landing page
#
  #@cancel_functionality @tc_ai_agent_49
  #Scenario: Verify that on Confirm that the changes made to the Agent Personality are lost
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I click on the "Cancel" button
    #And confirmation popup appears
    #And I click on Confirm button
    #Then changes should be lost when he clicks on the confirm button
#
  #@preview_functionality @tc_ai_agent_50
  #Scenario: Verify Preview button will get enabled when user adds info in all the mandatory fields
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #Then preview button should get enabled when user adds info in all the mandatory fields
#
  #@preview_functionality @tc_ai_agent_51
  #Scenario: Verify Preview Screen Functionality and Discard Confirmation
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #Then Preview Screen Functionality and Discard Confirmation are displayed
#
  #@preview_functionality @tc_ai_agent_52
  #Scenario: Verify that the changes are saved successfully
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #And I observe the Save Button
    #Then changes should be saved successfully
#
  #@preview_functionality @tc_ai_agent_53
  #Scenario: Verify on Confirm that the user is redirected back to the Agent Personality section with a success message
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #And I click on the Save Button
    #Then user should be redirected back to the Agent Personality section with a success message
#
  #@preview_functionality @tc_ai_agent_54
  #Scenario: Verify that a confirmation popup appears, asking if the user wants to discard the changes
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #And I click on the Cancel Button
    #Then confirmation popup should appear, asking if the user wants to discard the changes
#
  #@preview_functionality @tc_ai_agent_55
  #Scenario: Verify that the user is redirected back to the Agent Personality section
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #And I click on the Cancel Button
    #Then user should be redirected back to the AI Agent landing page
#
  #@preview_functionality @tc_ai_agent_56
  #Scenario: Verify upon the Confirm that the changes made are discarded
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #And I click on the Cancel Button
    #Then changes should be discarded 
    
  #Scenario: Verify upon the Confirm that the changes made are discarded
    #Given I am on the Agent Personality section
    #And I have entered all the fields
    #When I observe the "Preview" button
    #And I click on the Cancel Button
    #Then changes should be discarded 
    
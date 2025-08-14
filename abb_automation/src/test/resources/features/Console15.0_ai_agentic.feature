@regression @aiagents
Feature: AI Agent Personality Validation
  As an AI Admin user
  I want to configure and validate AI Agent personality settings
  So that I can create properly configured AI agents with appropriate personality traits

  Background:
    Given the user is logged into the application
  	When the user clicks on the create workspace button
    And the user creates a generic workspace name as "AI_Agentic"
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
    Then the workspace status should be "Ready"
    
 	@agent_personality
  Scenario:  Verify user is able to add Agent Personality (System Prompt) - @TC_AI_AGENT_08 to @TC_AI_AGENT_31, @TC_AI_AGENT_34, @TC_AI_AGENT_45 to @TC_AI_AGENT_56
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
		When I enter "Hello, this is a test. こんにちは" in the "Additional Remark" Field
	 	When I enter " " in the "Greeting Message" Field
    And it should show error message as "Greeting message cannot be empty"
		When I enter "A" in the "Greeting Message" Field
    Then it should accept the character with Greeting Message Field
    When I enter "naldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldnaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlanbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlan" in the "Greeting Message" Field
    And it should show error message as "Greeting message must not exceed 1024 characters"
    When I enter "naldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldnaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlanasfkbnljasnfnaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldbnlannaldasndlbnasljdnbjlanlnlannaldbnlannaldbnlannaldbnlan" in the "Greeting Message" Field
    Then it should accept the character with Greeting Message Field
    Then verify "Agent Personality" tab is enabled
    And verify "Skills" tab is disabled
    And verify "Tools" tab is disabled
    And I click on the "Cancel" button
		Then confirmation popup should be displayed
		And I click on the "Confirm" button
		And verify user view the "Build your first AI Agent" as header text in the page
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
		Then the user should be able to logout the application
		
		
@returning_user_experience @tc_ai_agent_64 @tc_ai_agent_65 @tc_ai_agent_66 @tc_ai_agent_67 @tc_ai_agent_68 @tc_ai_agent_69
  Scenario: Verify returning user experience @tc_ai_agent_64 @tc_ai_agent_65 @tc_ai_agent_66 @tc_ai_agent_67 @tc_ai_agent_68 @tc_ai_agent_69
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
		And I click on the "Edit" button
		When I observe the "Preview" button
		When I enter "Clara Edited" in the "Agent Name" Field
    When I locate the "Behavior" options
    Then dropdown should display "behaviour" as "Clever and Playful"
		Then dropdown should display "behaviour" as "Ideal for Marketing use case" subtext
		When I locate the "Language Style" options
		Then dropdown should display "languageStyle" as "Sophisticated"
		Then dropdown should display "languageStyle" as "Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined." subtext
		When I locate the "Use Emoticons" options
  	Then dropdown should display as "Occasionally"
		When I locate the "Additional Remark" options
		When I enter "Hi, this is a test. こんにちは" in the "Additional Remark" Field
		When I enter "🤖 Welcome Message for a Bots 👋 Hello! I’m your virtual assistant, here to help you 24/7. Whether you need information, support, or just someone to chat with, I’m just a message away.How can I assist you today?" in the "Greeting Message" Field
    Then it should accept the character with Greeting Message Field
		When I observe the "Preview" button
		And I click on the "Preview" button
		And verify user view the "Clara Edited" as text in the Personality page
		And verify user view the "Clever and Playful" as text in the Personality page
		And verify user view the "Sophisticated" as text in the Personality page
		And verify user view the "Emoticon: Occasionally" as text in the Personality page
		And verify user view the "Hi, this is a test. こんにちは" as text in the Personality page
		And verify user view the "🤖 Welcome Message for a Bots 👋 Hello! I’m your virtual assistant, here to help you 24/7. Whether you need information, support, or just someone to chat with, I’m just a message away.How can I assist you today?" as text in the Personality page
		When I observe the "Save" button
		And I click on the "Save" button
		And Sucess message on saving the personality is displayed
    Then the user should be able to logout the application
    
    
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
    
    
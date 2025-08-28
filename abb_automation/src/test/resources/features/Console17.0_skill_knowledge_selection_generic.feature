@ai_admin @automated @skill_knowledge_selection @regression
Feature: Skill knowledge selection Management
  Feature for managing Skill knowledge selection functionality in AI Admin Console
  
  Background:
   Given the user is logged into the application
  	When the user clicks on the create workspace button
  	And the user creates a generic workspace name as "AI_Agentic"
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

  @TC_Skill_Knowledge_Selection_01 @TC_Skill_Knowledge_Selection_29 @regression @functional
  Scenario: To verify user able to view the Skill Knowledge Selection from tool listing UI in Generic workspace  @TC_Skill_Knowledge_Selection_01 @TC_Skill_Knowledge_Selection_29 @regression @functional
  	Given I click on the "Add Skill" button 
    When I enter "Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed	
		And text entered in the Instruction field of "0" with character as "@"
		Then I should see a list of available tools as "get_faq_answer System"
		Then I should see a list of available tools as "get_context_data System"
		Then I should see a list of available tools as "search_api"
		Then I should see a list of available tools as "get_context_data_content_tag"
		Then I should see a list of available tools as "get_faq_answer_content_tag"
		And I click on the "get_context_data System" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "search_api System" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "get_faq_answer" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And click dropdown from the "get_faq_answer_content_tag" tools dropdown with tag as "Gupshup"
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And click dropdown from the "get_faq_answer_content_tag" tools dropdown with tag as "Files"
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And click dropdown from the "get_faq_answer_content_tag" tools dropdown with tag as "TextInput"
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And click dropdown from the "get_context_data_content_tag" tools dropdown with tag as "Gupshup"
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And click dropdown from the "get_context_data_content_tag" tools dropdown with tag as "Files"
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And click dropdown from the "get_context_data_content_tag" tools dropdown with tag as "TextInput"
		And I click on the "Save" button	
    And the "search_api" tool should be displayed as a chip below the field
    And the "get_faq_answer" tool should be displayed as a chip below the field
    And the "get_context_data" tool should be displayed as a chip below the field
    And the "get_faq_answer_content_tag(Gupshup)" tool should be displayed as a chip below the field
    And the "get_faq_answer_content_tag(Files)" tool should be displayed as a chip below the field
    And the "get_faq_answer_content_tag(TextInput)" tool should be displayed as a chip below the field
    And the "get_context_data_content_tag(Gupshup)" tool should be displayed as a chip below the field
    And the "get_context_data_content_tag(Files)" tool should be displayed as a chip below the field
    And the "get_context_data_content_tag(TextInput)" tool should be displayed as a chip below the field
    When I observe the "Save" button
		And I click on the "Save" button
		When I observe the "Skip" button
		And I click on the "Skip" button
		Then the user should be able to logout the application

 @TC_Skill_Knowledge_Selection_29 @TC_Skill_Knowledge_Selection_30 @TC_Skill_Knowledge_Selection_31 @TC_Skill_Knowledge_Selection_32 @TC_Skill_Knowledge_Selection_33 @TC_Skill_Knowledge_Selection_34 @regression @functional
  Scenario: To verify user able to view the Skill Knowledge Selection from tool listing UI in Generic workspace  @TC_Skill_Knowledge_Selection_29 @TC_Skill_Knowledge_Selection_30 @TC_Skill_Knowledge_Selection_31 @TC_Skill_Knowledge_Selection_32 @TC_Skill_Knowledge_Selection_33 @TC_Skill_Knowledge_Selection_34 @regression @functional
  	Given I click on the "Add Skill" button 
    When I enter "Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed	
		And text entered in the Instruction field of "0" with character as "@"
		Then I should see a list of available tools as "get_faq_answer System"
		Then I should see a list of available tools as "get_context_data System"
		Then I should see a list of available tools as "search_api"
		Then I should see a list of available tools as "get_context_data_content_tag"
		Then I should see a list of available tools as "get_faq_answer_content_tag"
		And Tool name and description with system tool is displayed as "get_faq_answer System"
		And Tool name and description with system tool is displayed as "Query the get_faq_answer to get relevant answer from internal data"
		And Tool name and description with system tool is displayed as "get_context_data System"
		And Tool name and description with system tool is displayed as "Query the get_context_data to get relevant context from internal data"
		And Tool name and description with system tool is displayed as "search_api System"
		And Tool name and description with system tool is displayed as "Query the SERP API to get relevant results"
		And Tool name and description with system tool is displayed as "get_context_data_content_tag System"
		And Tool name and description with system tool is displayed as "Query the get_context_data to get relevant context from internal data on slected content tag"
		And I click on the "get_context_data System" text
		And I click on the "Save" button
		And text entered in the "Engagement Rules" Text Instruction field of "0" with character as "@"
		And I click on the "search_api System" text
		And I click on the "Save" button
		And text entered in the "GuardRails" Text Instruction field of "0" with character as "@"
		And I click on the "get_faq_answer" text
		And I click on the "Save" button
		And text entered in the "Tools" Text Instruction field of "0" with character as "@"
		And click dropdown from the "get_faq_answer_content_tag" tools dropdown with tag as "Gupshup"
		And I click on the "Save" button
		And text entered in the "Skill Completion Criteria" Text Instruction field of "0" with character as "@"
		And click dropdown from the "get_faq_answer_content_tag" tools dropdown with tag as "Files"
		And I click on the "Save" button
    And the "search_api" tool should be displayed as a chip below the field
    And the "get_faq_answer" tool should be displayed as a chip below the field
    And the "get_context_data" tool should be displayed as a chip below the field
    And the "get_faq_answer_content_tag(Gupshup)" tool should be displayed as a chip below the field
    And the "get_faq_answer_content_tag(Files)" tool should be displayed as a chip below the field
    When I observe the "Save" button
		And I click on the "Save" button
		When I observe the "Skip" button
		And I click on the "Skip" button
		Then the user should be able to logout the application
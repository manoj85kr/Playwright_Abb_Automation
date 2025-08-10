@skills_management @regression @functional @aiagents
Feature: Skills Management
  As an AI Admin user
  I want to create and manage AI agent skills
  So that I can define specific capabilities and behaviors for the AI agent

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
  
  @skill_name_validation @tc_ai_agent_70 @tc_ai_agent_71 @tc_ai_agent_72 @tc_ai_agent_73 @tc_ai_agent_74 @tc_ai_agent_77 @tc_ai_agent_78 @tc_ai_agent_79 @tc_ai_agent_80 @tc_ai_agent_81
  Scenario Outline: Validate skill name field constraints @skill_name_validation @tc_ai_agent_70 @tc_ai_agent_71 @tc_ai_agent_72 @tc_ai_agent_73 @tc_ai_agent_74 @tc_ai_agent_77 @tc_ai_agent_78 @tc_ai_agent_79 @tc_ai_agent_80 @tc_ai_agent_81 @tc_ai_agent_92 @tc_ai_agent_93 @tc_ai_agent_94 @tc_ai_agent_95 @tc_ai_agent_96 @tc_ai_agent_97 @tc_ai_agent_98 @tc_ai_agent_99 @tc_ai_agent_100 @tc_ai_agent_101 @tc_ai_agent_102
    Given I click on the "Add Skill" button
    When I enter "AB" in the "Name" Field
    Then it should show error message as "Minimum 3 characters are required"
    When I enter "ThisSkillNameIsWayTooLongToBeAcceptedByTheSystemAndShouldFail" in the "Name" Field
    Then it should show error message as "Maximum 50 characters limit exceeded"
    When I enter "Skill@Name!" in the "Name" Field
    Then it should show error message as "Invalid skill name, only alphanumeric and spaces are allowed"
    When I enter "  " in the "Name" Field
    Then it should show error message as "Minimum 3 characters are required"
    When I enter "" in the "Name" Field
    Then it should show error message as "Skill name is required"
    When I enter "Travel Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "AB" in the "Description" Field
    Then it should show error message as "Minimum 10 characters are required"
    When I enter "            " in the "Description" Field
    Then it should show error message as "Please enter a valid description"
    When I enter "ajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnblajlsdbnljnbl" in the "Description" Field
    Then it should show error message as "Maximum 500 characters limit exceeded"
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
    When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "Save" text is displayed
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
		When I click on the saved skill to edit it
		When I enter "" in the "Name" Field
    Then it should show error message as "Skill name is required"
		When I enter "            " in the "Description" Field
    Then it should show error message as "Please enter a valid description"
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And I observe the "Invalid skill name, only alphanumeric and spaces are allowed" skill text is displayed
		Then the user should be able to logout the application
		
 @duplicate_skill_validation @tc_ai_agent_75 @tc_ai_agent_76
  Scenario: Prevent duplicate skill names @tc_ai_agent_75 @tc_ai_agent_76
   Given I click on the "Add Skill" button 
   	When I enter "Travel Assistant" in the "Name" Field
   	Then it should accept the character with Agent name Field
   	When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
   	Then it should accept the character with Agent name Field
   	And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
   	When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
   	When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "Save" text is displayed
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
   	Given I click on the "Add Skill" button 
   	When I enter "Travel Assistant" in the "Name" Field
   	When I enter "Travel Assistant" in the "Name" Field
   	Then it should accept the character with Agent name Field
   	When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
   	Then it should accept the character with Agent name Field
   	And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
   	When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
   	When I observe the "Save" button
		And I click on the "Save" button
		And duplicate skill name error message is displayed
		Then the user should be able to logout the application
	
  @base_template @tc_ai_agent_82 @tc_ai_agent_83 @tc_ai_agent_84 @tc_ai_agent_85 @tc_ai_agent_86
  Scenario: Test base template functionality @tc_ai_agent_82 @tc_ai_agent_83 @tc_ai_agent_84 @tc_ai_agent_85 @tc_ai_agent_86
  	Given I click on the "Add Skill" button 
    When I enter "Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And Instructions fields close button
		And I click on the "Base Template (Optional)" dropdown
		And I click on the "Agentic Lead Generation" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "sales assistant" is displayed
		And Instructions fields close button
		And I click on the "Base Template (Optional)" dropdown
		And I click on the "Restaurant Reservation Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "booking assistant" is displayed
		And Instructions fields close button
		And I click on the "Base Template (Optional)" dropdown
		And I click on the "Warranty/Return/Replace Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "customer service assistant" is displayed
		And Instructions fields close button
		Then the user should be able to logout the application

  @linked_intent @tc_ai_agent_103 @tc_ai_agent_104 @tc_ai_agent_105 @tc_ai_agent_106 @tc_ai_agent_107 @tc_ai_agent_108 @tc_ai_agent_109 @tc_ai_agent_110 @tc_ai_agent_111 @tc_ai_agent_112 @tc_ai_agent_113 @tc_ai_agent_114 @tc_ai_agent_115
  Scenario: Test linked intent functionality @linked_intent @tc_ai_agent_103 @tc_ai_agent_104 @tc_ai_agent_105 @tc_ai_agent_106 @tc_ai_agent_107 @tc_ai_agent_108 @tc_ai_agent_109 @tc_ai_agent_110 @tc_ai_agent_111 @tc_ai_agent_112 @tc_ai_agent_113 @tc_ai_agent_114 @tc_ai_agent_115
  Given I click on the "Add Skill" button 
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
		Given I click on the "Add Skill" button 
    When I enter "Travel Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Select Intent" dropdown
    And I observe the "mobile_recharge" text is displayed
   	Then the user should be able to logout the application

  @engagement_rules @tc_ai_agent_133 @tc_ai_agent_134 @tc_ai_agent_135 @tc_ai_agent_136 @tc_ai_agent_137 @tc_ai_agent_138
  Scenario: Validate engagement rules field @engagement_rules @tc_ai_agent_133 @tc_ai_agent_134 @tc_ai_agent_135 @tc_ai_agent_136 @tc_ai_agent_137 @tc_ai_agent_138
  Given I click on the "Add Skill" button 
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
  	And "Engagement Rules" Instruction field is clicked
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "1" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "2" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "3" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "4" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "5" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "6" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "7" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "8" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "9" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "10" with character count as "10000"
  	And I click on the "Save" button
  	And error text message should be displayed as "Maximum 100000 characters limit exceeded"
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "10"
  	And I click on the "Add" button
  	And I click on the "Save" button
  	And error text message should be displayed as "Minimum 25 characters are required"
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "25"
  	And I click on the "Add" button
  	And I click on the "Save" button
  	Then it should accept the character with Agent name Field	
  	Then the user should be able to logout the application

  @guard_rails @tc_ai_agent_139 @tc_ai_agent_140 @tc_ai_agent_141 @tc_ai_agent_142 @tc_ai_agent_143 @tc_ai_agent_144
  Scenario: Validate guard rails field @guard_rails @tc_ai_agent_139 @tc_ai_agent_140 @tc_ai_agent_141 @tc_ai_agent_142 @tc_ai_agent_143 @tc_ai_agent_144
  	Given I click on the "Add Skill" button 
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
  	And "GuardRails" Instruction field is clicked
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "1" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "2" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "3" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "4" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "5" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "6" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "7" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "8" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "9" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "10" with character count as "10000"
  	And I click on the "Save" button
  	And error text message should be displayed as "Maximum 100000 characters limit exceeded"
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "0"
  	And I click on the "Add" button
  	And I click on the "Save" button
  	And "GuardRails" Instruction field is clicked
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character as "The bot should not provide medical advice, engage in political discussions, or use offensive language." 
  	And I click on the "Add" button
  	And I click on the "Save" button
  	Then it should accept the character with Agent name Field	
  	Then the user should be able to logout the application
  	
  @tools_functions @tc_ai_agent_145 @tc_ai_agent_146 @tc_ai_agent_147 @tc_ai_agent_148 @tc_ai_agent_149 @tc_ai_agent_150 @tc_ai_agent_151 @tc_ai_agent_152 @tc_ai_agent_153 @tc_ai_agent_154 @tc_ai_agent_155 @tc_ai_agent_156 @tc_ai_agent_157 @tc_ai_agent_158 @tc_ai_agent_159
  Scenario: Test tools/functions functionality @tools_functions @tc_ai_agent_145 @tc_ai_agent_146 @tc_ai_agent_147 @tc_ai_agent_148 @tc_ai_agent_149 @tc_ai_agent_150 @tc_ai_agent_151 @tc_ai_agent_152 @tc_ai_agent_153 @tc_ai_agent_154 @tc_ai_agent_155 @tc_ai_agent_156 @tc_ai_agent_157 @tc_ai_agent_158 @tc_ai_agent_159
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
		And click dropdown from the "get_context_data_content_tag" tools dropdown with tag as "Gupshup"
		And I click on the "Save" button
    And the "search_api" tool should be displayed as a chip below the field
    And the "get_faq_answer" tool should be displayed as a chip below the field
    And the "get_context_data" tool should be displayed as a chip below the field
    And the "get_context_data" tool should be displayed as a chip below the field
    And the "get_faq_answer_content_tag(Gupshup)" tool should be displayed as a chip below the field
    And the "get_context_data_content_tag(Gupshup)" tool should be displayed as a chip below the field
		Then the user should be able to logout the application
    #Then I should be able to add up to 10 tools
    #When I attempt to add an 11th tool
    #Then I should see an error message about maximum tool limit
    #When I click the "X" on a tool chip
    #Then the tool should be removed from the selection
  	
 	@journey_completion_criteria @tc_ai_agent_160 @tc_ai_agent_161 @tc_ai_agent_162 @tc_ai_agent_163 @tc_ai_agent_164 @tc_ai_agent_165 @tc_ai_agent_166
  Scenario: Validate journey completion criteria field @journey_completion_criteria @tc_ai_agent_160 @tc_ai_agent_161 @tc_ai_agent_162 @tc_ai_agent_163 @tc_ai_agent_164 @tc_ai_agent_165 @tc_ai_agent_166
  	Given I click on the "Add Skill" button 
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
  	And "Skill Completion Criteria" Instruction field is clicked
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "1" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "2" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "3" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "4" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "5" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "6" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "7" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "8" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "9" with character count as "10000"
  	And I click on the "Add" button
  	And text entered in the Instruction field of "10" with character count as "10000"
  	And I click on the "Save" button
  	And error text message should be displayed as "Maximum 100000 characters limit exceeded"
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character count as "0"
  	And I click on the "Add" button
  	And I click on the "Save" button
  	And "Skill Completion Criteria" Instruction field is clicked
  	And clear prompt button is clicked
  	And text entered in the Instruction field of "0" with character as "The user will exit the journey when they confirm their order."
  	And I click on the "Add" button
  	And I click on the "Save" button
  	Then it should accept the character with Agent name Field
  	Then the user should be able to logout the application
 
 @skill_save_cancel @tc_ai_agent_193 @tc_ai_agent_194 @tc_ai_agent_195 @tc_ai_agent_196 @tc_ai_agent_197 @tc_ai_agent_198 @tc_ai_agent_199
  Scenario: Test save and cancel functionality @skill_save_cancel @tc_ai_agent_193 @tc_ai_agent_194 @tc_ai_agent_195 @tc_ai_agent_196 @tc_ai_agent_197 @tc_ai_agent_198 @tc_ai_agent_199
  Given I click on the "Add Skill" button
    When I enter "Travel Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
    When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "Save" text is displayed
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
		When I click on the "Add Skill" button
    And I enter "Travel Assistant2" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
    When I observe the "Cancel" button
		And I click on the "Cancel" button
		And I observe the "You have unsaved changes" text is displayed
		And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
		When I observe the "Confirm" button
		And I click on the "Confirm" button
		And I observe the "Add Skill" button
    Then the user should be able to logout the application
 
 @skill_limits @tc_ai_agent_207 @tc_ai_agent_208 @tc_ai_agent_209 @tc_ai_agent_210 @tc_ai_agent_211 @tc_ai_agent_212
  Scenario: Test skill creation limit of 25 skills @skill_limits @tc_ai_agent_207 @tc_ai_agent_208 @tc_ai_agent_209 @tc_ai_agent_210 @tc_ai_agent_211 @tc_ai_agent_212
    Given I create the following skills:
      | skillName  |
      | Skill1     |
      | Skill2     |
      | Skill3     |
      | Skill4     |
      | Skill5     |
      | Skill6     |
      | Skill7     |
      | Skill8     |
      | Skill9     |
      | Skill10    |
      | Skill11    |
      | Skill12    |
      | Skill13    |
      | Skill14    |
      | Skill15    |
      | Skill16    |
      | Skill17    |
      | Skill18    |
      | Skill19    |
      | Skill20    |
      | Skill21    |
      | Skill22    |
      | Skill23    |
      | Skill24    |
      | Skill25    |
    And hovering on skills button observe the Max skills allowed text is displayed
    Then the user should be able to logout the application

  @skill_edit @tc_ai_agent_226 @tc_ai_agent_227 @tc_ai_agent_228 @tc_ai_agent_229 @tc_ai_agent_230 @tc_ai_agent_231 @tc_ai_agent_232
  Scenario: Test skill editing functionality @skill_edit @tc_ai_agent_226 @tc_ai_agent_227 @tc_ai_agent_228 @tc_ai_agent_229 @tc_ai_agent_230 @tc_ai_agent_231 @tc_ai_agent_232
   Given I click on the "Add Skill" button
    When I enter "Travel Assistant" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
    Then it should accept the character with Agent name Field
    And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
    When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
    When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
    When I click on the saved skill to edit it
    Then verify "Save" button is disabled
    Then verify "Cancel" button is disabled
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyables." in the "Description" Field
    Then verify "Save" button is enabled
    Then verify "Cancel" button is enabled
    When I observe the "Save" button
		And I click on the "Save" button
		When I click on the saved skill to edit it
    Then verify "Save" button is disabled
    Then verify "Cancel" button is disabled
    When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyables to caNCEL." in the "Description" Field
    When I observe the "Cancel" button
		And I click on the "Cancel" button
    And I observe the "You have unsaved changes" text is displayed
		And I observe the "The changes made will not be saved. Would you like to continue ?" text is displayed
		When I observe the "Confirm" button
		And I click on the "Confirm" button
		And I observe the "Add Skill" button
    Then the user should be able to logout the application

  @skill_duplicate_validation @tc_ai_agent_233 @tc_ai_agent_234 @tc_ai_agent_235 @tc_ai_agent_236
  Scenario: Test skill duplicate validation @skill_duplicate_validation @tc_ai_agent_233 @tc_ai_agent_234 @tc_ai_agent_235 @tc_ai_agent_236
   Given I click on the "Add Skill" button 
   	When I enter "Travel Assistant" in the "Name" Field
   	Then it should accept the character with Agent name Field
   	When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
   	Then it should accept the character with Agent name Field
   	And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
   	When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
   	When I observe the "Save" button
		And I click on the "Save" button
		And I observe the "Save" text is displayed
		And I observe the "You have added a skill to your agent successfully" text is displayed
		And I observe the "Add new tool or view existing in Tools tab." text is displayed
		When I observe the "Skip" button
		And I click on the "Skip" button
   	Given I click on the "Add Skill" button 
   	When I enter "Travel Assistant" in the "Name" Field
   	When I enter "Travel Assistant" in the "Name" Field
   	Then it should accept the character with Agent name Field
   	When I enter "Your smart travel companion for seamless trip planning and exploration. Get personalized itineraries, real-time updates, booking assistance, local recommendations, packing lists, and more—all in one place. Whether you’re traveling for work or adventure, the Travel Assistant makes every journey easier and more enjoyable." in the "Description" Field
   	Then it should accept the character with Agent name Field
   	And I click on the "Base Template (Optional)" dropdown
		And I click on the "Travel Assistant Agent" text
   	When I observe the "Generate Generate Instructions" button
		And I click on the "Generate Generate Instructions" button
   	When I observe the "Save" button
		And I click on the "Save" button
		And duplicate skill name error message is displayed
		Then the user should be able to logout the application
    
    
    #not Scripted
    #When I add tools to a skill
    #Then I should be able to add only unique tools
    #And I should be able to add up to 10 unique tools
    #When I attempt to add an 11th tool
    #Then I should see a red toast message "Max 10 tools can be added in a skill" 
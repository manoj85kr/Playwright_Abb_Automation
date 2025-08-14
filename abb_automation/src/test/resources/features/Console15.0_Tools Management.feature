@tools_management @regression @functional @aiagents
Feature: Tools Management
  As an AI Admin user
  I want to create and manage AI agent tools
  So that I can define custom tools and APIs for the AI agent to use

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

  @tool_navigation @tc_ai_agent_272 @tc_ai_agent_273 @tc_ai_agent_274
  Scenario: Navigate to Tools section and create new tool  @tool_navigation @tc_ai_agent_272 @tc_ai_agent_273 @tc_ai_agent_274
    Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    And I observe the "Create Tool" text is displayed
   Then the user should be able to logout the application

  @tool_name_validation @tc_ai_agent_275 @tc_ai_agent_276 @tc_ai_agent_277 @tc_ai_agent_278 @tc_ai_agent_279 @tc_ai_agent_280 @tc_ai_agent_281 @tc_ai_agent_282
  Scenario Outline: Validate tool name field constraints @tool_name_validation @tc_ai_agent_275 @tc_ai_agent_276 @tc_ai_agent_277 @tc_ai_agent_278 @tc_ai_agent_279 @tc_ai_agent_280 @tc_ai_agent_281 @tc_ai_agent_282
    Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "AB" in the "Name" Field
    Then it should show error message as "Minimum 3 characters required"
    When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Name" Field
    Then it should show error message as "Max 50 characters limit exceeded."
    When I enter "test name" in the "Name" Field
    Then it should show error message as "Only alphanumeric characters, underscores, and hyphens are allowed. Spaces not allowed."
    When I enter "test name " in the "Name" Field
    Then it should show error message as "Only alphanumeric characters, underscores, and hyphens are allowed. Spaces not allowed."
    When I enter "test name" in the "Name" Field
    Then it should show error message as "Only alphanumeric characters, underscores, and hyphens are allowed. Spaces not allowed."
    When I enter "Test@123" in the "Name" Field
    Then it should show error message as "Only alphanumeric characters, underscores, and hyphens are allowed. Spaces not allowed."
    When I enter "Test-123_name " in the "Name" Field
    Then it should show error message as "Only alphanumeric characters, underscores, and hyphens are allowed. Spaces not allowed."
    When I enter "Test.123" in the "Name" Field
    Then it should show error message as "Only alphanumeric characters, underscores, and hyphens are allowed. Spaces not allowed."
    When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "ABC" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "test_name" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "test__name" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "_test" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "test_" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "test-name" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "test--name" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "-test" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "test-" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Test123" in the "Name" Field
    Then it should accept the character with Agent name Field
    Then the user should be able to logout the application
      
 
  @tool_description_validation @tc_ai_agent_285 @tc_ai_agent_286 @tc_ai_agent_287 @tc_ai_agent_288 @tc_ai_agent_289 @tc_ai_agent_290 @tc_ai_agent_291 @tc_ai_agent_292 @tc_ai_agent_293
  Scenario Outline: Validate tool description field @tool_description_validation @tc_ai_agent_285 @tc_ai_agent_286 @tc_ai_agent_287 @tc_ai_agent_288 @tc_ai_agent_289 @tc_ai_agent_290 @tc_ai_agent_291 @tc_ai_agent_292 @tc_ai_agent_293
		Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "ABC" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Short" in the "Description" Field
    Then it should show error message as "Minimum 10 characters required"
  	When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Description" Field
    Then it should show error message as "Max 500 characters limit exceeded."
    When I enter "                  " in the "Description" Field
    Then it should show error message as "Please enter a Description"
    When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Description" Field
    Then it should accept the character with Agent name Field
  	When I enter "@#$%^& special characters" in the "Description" Field
    Then it should accept the character with Agent name Field
  	When I enter "@#$%^& special \n characters" in the "Description" Field
    Then it should accept the character with Agent name Field
  	When I enter "Description with emojis 😊" in the "Description" Field
    Then it should accept the character with Agent name Field
    When I enter "中文描述中文描述中文描述中文描述中文描述中文描述" in the "Description" Field
    Then it should accept the character with Agent name Field
    When I enter "Mixed 中文 and EnglishMixed 中文 and English" in the "Description" Field
    Then it should accept the character with Agent name Field
    When I enter "Mixed 中文 and EnglishMixed 中文 and English" in the "Description" Field
    Then it should accept the character with Agent name Field
    Then the user should be able to logout the application
    
  @character_count_display @tc_ai_agent_287
  Scenario: Verify character count display for description @character_count_display @tc_ai_agent_287
    Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "ABC" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Short" in the "Description" Field
    Then it should show error message as "Minimum 10 characters required"
  	When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Description" Field
    Then it should show error message as "Max 500 characters limit exceeded."
    Then the user should be able to logout the application
    
  @copy_paste_functionality @tc_ai_agent_288
  Scenario: Test copy-paste functionality with character limits @copy_paste_functionality @tc_ai_agent_288
    Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "ABC" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Short" in the "Description" Field
    Then it should show error message as "Minimum 10 characters required"
  	When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Description" Field
    Then it should show error message as "Max 500 characters limit exceeded."
    When I enter "                  " in the "Description" Field
    Then it should show error message as "Please enter a Description"
    When I enter "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA" in the "Description" Field
    Then it should accept the character with Agent name Field
    Then the user should be able to logout the application
    
  @tool_definition_generation @tc_ai_agent_294 @tc_ai_agent_295 @tc_ai_agent_296
  Scenario: Generate tool definition with input and output schema @tool_definition_generation @tc_ai_agent_294 @tc_ai_agent_295 @tc_ai_agent_296
  Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "loan_amount" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs." in the "Description" Field
    Then it should accept the character with Agent name Field
    Then verify "Enhance with AI Generate Tool" button is enabled
    When I enter " " in the "Name" Field
    Then it should show error message as "Minimum 3 characters required"
    When I enter "                  " in the "Description" Field
    Then it should show error message as "Please enter a Description"
    Then verify "Enhance with AI Generate Tool" button is disabled
    When I enter "loan_amount" in the "Name" Field
    When I enter "Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs." in the "Description" Field
    Then it should accept the character with Agent name Field    
    When I observe the "Enhance with AI Generate Tool" button
		And I click on the "Enhance with AI Generate Tool" button
		And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Cancel" button
    And I click on the "Cancel" button
		Then the user should be able to logout the application
		
	@tc_ai_agent_326 @tc_ai_agent_327 @tc_ai_agent_328
  Scenario: Test API specification functionality error on invalid Url @tc_ai_agent_326 @tc_ai_agent_327 @tc_ai_agent_328
  Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "loan_amount" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs." in the "Description" Field
    Then it should accept the character with Agent name Field
    Then verify "Enhance with AI Generate Tool" button is enabled
    When I observe the "Enhance with AI Generate Tool" button
		And I click on the "Enhance with AI Generate Tool" button
    And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "API Specifications Share API" button
    And I click on the "API Specifications Share API" button
    And I click on the "API Endpoint" radio button
    And I enter "ndbl jknadljbnaljnbljansljbnaljsnbljanslb" in the "URL" Field
    Then it should show error message as "Please enter a valid URL"
		
	@api_specification @tc_ai_agent_322 @tc_ai_agent_323 @tc_ai_agent_324 @tc_ai_agent_325
  Scenario: Test API specification functionality @api_specification @tc_ai_agent_322 @tc_ai_agent_323 @tc_ai_agent_324 @tc_ai_agent_325
  Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "loan_amount" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs." in the "Description" Field
    Then it should accept the character with Agent name Field
    When I observe the "Enhance with AI Generate Tool" button
    And I click on the "Enhance with AI Generate Tool" button
    And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "API Specifications Share API" button
    And I click on the "API Specifications Share API" button
    And I observe the "API Sample request & response" text is displayed in the prompt
    And I observe the "API Endpoint" text is displayed in the prompt
    When I click on the "API Sample request & response" radio button
    And I observe the "Sample Request" text is displayed in the prompt
    And I observe the "Sample Response" text is displayed in the prompt
    When I enter the curl in the Sample Request text field
    When I enter the curl in the Sample Respone text field
    And I observe the "Tool Code Generate tool code" button
    And I click on the "Tool Code Generate tool code" button
    When I observe the "Generate tool code" exact button
    And I click on the "Generate tool code" exact button
    And Loader should be invisible
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "Save Tool" button
    And I click on the "Save Tool" button
    And Sucess message on saving the personality is displayed
    Then the user should be able to logout the application
    
  Scenario: Test API specification functionality for end points
  Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "loan_amount" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs." in the "Description" Field
    Then it should accept the character with Agent name Field
    When I observe the "Enhance with AI Generate Tool" button
    And I click on the "Enhance with AI Generate Tool" button
    And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "API Specifications Share API" button
    And I click on the "API Specifications Share API" button
    And I observe the "API Sample request & response" text is displayed in the prompt
    And I observe the "API Endpoint" text is displayed in the prompt
    When I click on the "API Endpoint" radio button
    And I enter "https://petstore3.swagger.io/api/v3/openapi.json" in the "URL" Field
    And I observe the "Get endpoints" button
    And I click on the "Get endpoints" button
    And I observe the "Select API" text is displayed
    And I click on the "Description: pet Path: /pet Method: PUT" radio button
    And I observe the "Add" button
    And I click on the "Add" button
    And Sucess message is displayed
    And I observe the "Tool Code Generate tool code" button
    And I click on the "Tool Code Generate tool code" button
    When I observe the "Generate tool code" exact button
    And I click on the "Generate tool code" exact button
    And Loader should be invisible
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "Save Tool" button
    And I click on the "Save Tool" button
    And Sucess message on saving the personality is displayed
    Then the user should be able to logout the application
    
  Scenario: Test button validation of tool functionality
  Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "MacBook_Inventory_Fetcher" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "This tool sends a GET request to the RESTful API at https://api.restful-api.dev/objects to retrieve information related to a specific object—an Apple MacBook Pro 16. Although typically used for data retrieval, this request includes a JSON payload describing the laptop’s specifications, such as year, price, CPU model, and hard disk size. The tool is useful for querying or matching MacBook inventory records based on detailed attributes." in the "Description" Field
    Then it should accept the character with Agent name Field
    When I observe the "Enhance with AI Generate Tool" button
    And I click on the "Enhance with AI Generate Tool" button
    And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "API Specifications Share API" button
    And I click on the "API Specifications Share API" button
    And I observe the "API Sample request & response" text is displayed in the prompt
    And I observe the "API Endpoint" text is displayed in the prompt
    When I click on the "API Sample request & response" radio button
    And I observe the "Sample Request" text is displayed in the prompt
    And I observe the "Sample Response" text is displayed in the prompt
    When I enter the curl in the Sample Request text field
    When I enter the curl in the Sample Respone text field
    And I observe the "Tool Code Generate tool code" button
    And I click on the "Tool Code Generate tool code" button
    When I observe the "Generate tool code" exact button
    And I click on the "Generate tool code" exact button
    And Loader should be invisible
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "Save Tool" button
    And I click on the "Save Tool" button
    And Sucess message on saving the personality is displayed
    And I observe the "Test" button
    And I click on the "Test" button
    And I enter the sample request in the test button field
    And I observe the "Cancel" button
    And I click on the "Cancel" button
    Then the user should be able to logout the application
    
  @duplicate_tool_validation @tc_ai_agent_283 @tc_ai_agent_284
  Scenario: Prevent duplicate tool names @duplicate_tool_validation @tc_ai_agent_283 @tc_ai_agent_284
   Given I am on the "Tools" sub tab
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "MacBook_Inventory_Fetcher" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "This tool sends a GET request to the RESTful API at https://api.restful-api.dev/objects to retrieve information related to a specific object—an Apple MacBook Pro 16. Although typically used for data retrieval, this request includes a JSON payload describing the laptop’s specifications, such as year, price, CPU model, and hard disk size. The tool is useful for querying or matching MacBook inventory records based on detailed attributes." in the "Description" Field
    Then it should accept the character with Agent name Field
    When I observe the "Enhance with AI Generate Tool" button
    And I click on the "Enhance with AI Generate Tool" button
    And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "API Specifications Share API" button
    And I click on the "API Specifications Share API" button
    And I observe the "API Sample request & response" text is displayed in the prompt
    And I observe the "API Endpoint" text is displayed in the prompt
    When I click on the "API Sample request & response" radio button
    And I observe the "Sample Request" text is displayed in the prompt
    And I observe the "Sample Response" text is displayed in the prompt
    When I enter the curl in the Sample Request text field
    When I enter the curl in the Sample Respone text field
    And I observe the "Tool Code Generate tool code" button
    And I click on the "Tool Code Generate tool code" button
    When I observe the "Generate tool code" exact button
    And I click on the "Generate tool code" exact button
    And Loader should be invisible
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "Save Tool" button
    And I click on the "Save Tool" button
    And Sucess message on saving the personality is displayed
    And I click on the Tools back button
    When I observe the "Add Tool" button
    When I click on the "Add Tool" button
    When I enter "MacBook_Inventory_Fetcher" in the "Name" Field
    Then it should accept the character with Agent name Field
    When I enter "This tool sends a GET request to the RESTful API at https://api.restful-api.dev/objects to retrieve information related to a specific object—an Apple MacBook Pro 16. Although typically used for data retrieval, this request includes a JSON payload describing the laptop’s specifications, such as year, price, CPU model, and hard disk size. The tool is useful for querying or matching MacBook inventory records based on detailed attributes." in the "Description" Field
    Then it should accept the character with Agent name Field
    When I observe the "Enhance with AI Generate Tool" button
    And I click on the "Enhance with AI Generate Tool" button
    And Loader should be invisible
    And I observe the "Input Schema" text is displayed in the Prompt
    And I observe the "Output Schema" text is displayed in the Prompt
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "API Specifications Share API" button
    And I click on the "API Specifications Share API" button
    And I observe the "API Sample request & response" text is displayed in the prompt
    And I observe the "API Endpoint" text is displayed in the prompt
    When I click on the "API Sample request & response" radio button
    And I observe the "Sample Request" text is displayed in the prompt
    And I observe the "Sample Response" text is displayed in the prompt
    When I enter the curl in the Sample Request text field
    When I enter the curl in the Sample Respone text field
    And I observe the "Tool Code Generate tool code" button
    And I click on the "Tool Code Generate tool code" button
    When I observe the "Generate tool code" exact button
    And I click on the "Generate tool code" exact button
    And Loader should be invisible
    And I observe the "Confirm" button
    And I click on the "Confirm" button
    And I observe the "Save Tool" button
    And I click on the "Save Tool" button
    And I observe the "Tool already exists with name MacBook_Inventory_Fetcher" duplicate tool text is displayed
    Then the user should be able to logout the application
    
 @multiple_tools
 Scenario Outline: Creating multiple tools
  Given As a user wants to create multiple tools
   	| ToolName                   | ToolDescription                |
    | MacBook_Inventory_Fetcher  | Fetches MacBook inventory data  |
    | loan_amount | Loan amount refers to the total sum of money that a borrower receives from a lender  |
    | loan_type | To identify the type of loan like home loan, personal loan, mortgage loan  |
    | loan_interest_rate | The loan rate of interest, commonly referred to as the interest rate  |
    | loan_tenure | Loan tenure refers to the period of time for which a borrower agrees to repay a loan.  |
    | Mobile_Number | To identify the mobile number of the user  |
    | Recharge_Amount | To identify the recharge amount user wishes to recharge  |
    | Airline_Name | To identify the airline company user wishes to travel  |
    | Mode_Of_Recharge_Payment | To identify the recharge payment mode like from online, gpay, cash or counter recharge  |
    | Type_Of_Recharge| recharge type user wishes to do like topup,validity, data recharge  |
    | No_of_Passenger| To identify number of passenger travelling in the flight  |
    And I am on the "Skills" sub tab
    And Click on the edit icon on the skill tile
    And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "loan_interest_rate" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "MacBook_Inventory_Fetcher" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "loan_amount" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "loan_type" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "Type_Of_Recharge" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "loan_tenure" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "Mobile_Number" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "Recharge_Amount" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "Airline_Name" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "Mode_Of_Recharge_Payment" text
		And I click on the "Save" button
		And "Skill Objective" Instruction field is clicked
		And Instruction field is displayed with "travel assistant" is displayed
		And text entered in the Instruction field of "0" with character as "@"
		And I click on the "get_faq_answer_content_tag" text
		And I click on the "Save" button
		And I observe the "Maximum limit reached. Only 10 tools can be added in a skill." skill text is displayed
		And closing the error toast message
		And closing the error Prompt
		Then the user should be able to logout the application    
		
		#---
	
	#
  #@tool_integration_with_skills @tc_ai_agent_532 @tc_ai_agent_533 @tc_ai_agent_534 @tc_ai_agent_535 @tc_ai_agent_536 @tc_ai_agent_537 @tc_ai_agent_538 @tc_ai_agent_539 @tc_ai_agent_540
  #Scenario: Integrate tools with skills
    #Given I have created a tool
    #When I navigate to the Skills section
    #And I add the tool to a skill's instructions
    #Then I should be able to add and refer to the tool in the instructions
    #And the added tool should be visible as a chip in the skill
    #When I set completion criteria for the skill
    #Then the AI Agent must exit the journey when completion criteria is met
    #When I sync catalog categories from the sync popup
    #Then I should be able to sync catalog categories from the sync popup
    #And I should not be able to manually edit synced catalog categories
    #When I try to create another skill with the same name
    #Then no two skills should have the same name
    #When I link an intent to the skill
    #Then I should be able to trigger the skill from JB using the linked intent
    #When I add multiple tools to a skill
    #Then a maximum of 10 tools can be attached to a skill
    #When I save the skill
    #Then I should be able to view saved skills in the skill listing page
#	
		
		
		
 
  #@content_persistence @tc_ai_agent_291
  #Scenario: Verify description content persists during session
    #Given I am on the create tool page
    #When I enter a valid description
    #And I navigate to a different tab or page
    #And I return to the description field
    #Then the previously entered content should be retained
    
# Not scripted
  #@json_schema_editor @tc_ai_agent_297 @tc_ai_agent_298 @tc_ai_agent_299 @tc_ai_agent_300 @tc_ai_agent_301
  #Scenario: Test JSON schema editor functionality
    #Given I have generated a tool definition
    #When I switch to dark mode theme
    #Then the editor should display in dark mode with appropriate colors and contrast
    #When I switch to light mode theme
    #Then the editor should display in light mode with appropriate colors and contrast
    #And the schema content should remain unchanged during theme switch
    #When I view the generated schema in the editor
    #Then the schema should be properly formatted and readable
    #When I attempt to edit the Input schema
    #Then the Input schema should be editable
    #When I attempt to edit the Output schema
    #Then the Output schema should be editable
    #And syntax highlighting should work correctly
    #And code sections should be foldable/expandable
    #When I edit the schema with valid JSON
    #Then the changes should be accepted without errors
    #When I edit the schema with invalid JSON syntax
    #Then I should see error indicators for invalid syntax
    #When I remove required fields
    #Then missing required fields should be highlighted
    #When I add invalid field types
    #Then I should see error messages for invalid field types
    #And real-time validation feedback should be provided

  #@schema_generation_errors @tc_ai_agent_299
  #Scenario: Handle schema generation errors gracefully
    #Given I am on the create tool page
    #When I click the "Generate Tool Definition" button
    #And a network error occurs during generation
    #Then I should see an appropriate error message for network error
    #When I retry the generation
    #And an invalid response is received
    #Then I should see an appropriate error message for invalid response
    #And the error messages should be clear and user-friendly
    #And a retry option should be available and functional
#
  #@schema_persistence @tc_ai_agent_301
  #Scenario: Verify schema changes persist during session
    #Given I have generated a tool definition
    #When I make changes to the Input schema
    #And I make changes to the Output schema
    #And I navigate to a different section
    #And I return to the schema editor
    #Then the changes should be retained
    #And the modified schema should be displayed correctly
 # End of # Not scripted   
  

  #@tool_code_generation @tc_ai_agent_342 @tc_ai_agent_343 @tc_ai_agent_344 @tc_ai_agent_345
  #Scenario: Generate and edit tool code
    #Given I am on the create tool page
    #And I navigate to the "Tool Code" section
    #When I click on the "Generate Tool Code" button
    #Then I should see a "Verify Generated Tool Code" popup
    #And I should see the generated code
    #And I should see a scroll option to view the generated tool code
    #When I review the generated code
    #Then I should be able to view the review of the generated code
    #When I edit the generated code
    #Then I should be able to edit the generated code
    #When I try to save the tool with empty generated code
    #Then I should see an error message for empty tool code

  #@safety_checks @tc_ai_agent_346 @tc_ai_agent_347 @tc_ai_agent_348 @tc_ai_agent_349 @tc_ai_agent_350 @tc_ai_agent_351
  #Scenario: Run safety checks when saving tool
    #Given I have generated tool code
    #When I click on the "Save" button
    #Then I should be able to view and click on the "Save" button
    #And a safety results popup should appear with "Function Safety Result" header
    #And I should see 3 safety tests:
      #| File system ops |
      #| System command execution |
      #| Harmful patterns |
    #And I should see a summary in the popup
    #And I should see a helper text message
    #And I should see the summary message "The function passes all security & safety checks. It does not perform any file writing or deleting operations, does not execute any system commands or use dynamic code execution, and does not contain harmful coding patterns"
#
  #@tool_management @tc_ai_agent_544 @tc_ai_agent_545 @tc_ai_agent_546 @tc_ai_agent_547 @tc_ai_agent_548 @tc_ai_agent_549 @tc_ai_agent_550 @tc_ai_agent_551 @tc_ai_agent_552 @tc_ai_agent_553
  #Scenario: Manage tools in tool listing page
    #Given I have created and saved a tool
    #When I navigate to the Tools tab
    #Then I should be able to view tools in the tool listing page
    #When I select a tool from the listing
    #Then I should be able to view and edit the generated tool schema
    #And I should be able to view and edit the generated tool code
    #When I test the saved tool code
    #Then I should be able to test the saved tool code
    #When I save the tool
    #Then safety checks should run when I save the tool
    #When I create a skill and add the tool to it
    #Then I should be able to call the tool from the skill
    #When I view system tools
    #Then I should be able to only view name and description of system tools
    #When I add API credentials to the tool
    #Then I should be able to add and call API credentials in the tool
    #When I update the tool schema
    #Then I should be able to generate tool code again to save it

  #@settings_management @tc_ai_agent_541 @tc_ai_agent_542 @tc_ai_agent_543
  #Scenario: Manage AI agent settings
    #Given I navigate to the Settings tab
    #When I update the LLM Model options
    #Then I should be able to update LLM Model options
    #When I change token, temp & top_p values
    #Then I should be able to change token, temp & top_p
    #When a timeout occurs
    #Then I should see standard/edited timeout message on timeout 
   
     

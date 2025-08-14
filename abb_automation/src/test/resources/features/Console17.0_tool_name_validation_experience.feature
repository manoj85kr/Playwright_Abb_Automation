#@ai_admin @automated @tool_name_validation_experience
#Feature: Tool Name Validation Experience Management
  #Feature for managing Tool Name Validation Experience functionality in AI Admin Console
#
  #@tc_Tool_Name_Validation_Experience_01 @regression @functional
  #Scenario: To verify system able to validate the user provided tool name & Schema tool name should be same
    #Tool Name Validation : User provided tool name & schema tool name should be same
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #Then System should be able to validate the user provided tool name & Schema tool name should be same
#
  #@tc_Tool_Name_Validation_Experience_02 @regression @functional
  #Scenario: To verify user provided tool name and the schema tool name is different, then it should display a modal with header name as Action Required!!!!!
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User provided tool name and the schema tool name is different, then it should display a modal with header name as Action Required!!!!!
#
  #@tc_Tool_Name_Validation_Experience_03 @regression @functional
  #Scenario: To verify user able to view the sub text as For better accuracy, it's mandatory that tool name in tool schema should be same as user provided tool name in the modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to view the sub text as For better accuracy, it's mandatory that tool name in tool schema should be same as user provided tool name in the modal
#
  #@tc_Tool_Name_Validation_Experience_04 @regression @functional
  #Scenario: To verify user able to view the modal with Tool Name Details section with User provided: label with the tool name provided by user.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to view the modal with Tool Name Details section with User provided: label with the tool name provided by user.
#
  #@tc_Tool_Name_Validation_Experience_05 @regression @functional
  #Scenario: To verify user able to view the modal with Tool Name Details section with Schema: label with the tool name generate by Schema.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to view the modal with Tool Name Details section with Schema: label with the tool name generate by Schema.
#
  #@tc_Tool_Name_Validation_Experience_06 @regression @functional
  #Scenario: To verify user able to view the message as Would you like to use name provided in the schema as the final tool name? in the modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to view the message as Would you like to use name provided in the schema as the final tool name? in the modal
#
  #@tc_Tool_Name_Validation_Experience_07 @regression @functional
  #Scenario: To verify user able to view the additional text as Note: Please click on X icon to close the modal if you wish to update names manually
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to view the additional text as Note: Please click on X icon to close the modal if you wish to update names manually
#
  #@tc_Tool_Name_Validation_Experience_08 @regression @functional
  #Scenario: To verify user able to view the Yes button in the Modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to view the Yes button in the Modal
#
  #@tc_Tool_Name_Validation_Experience_09 @regression @functional
  #Scenario: To verify user able to view the X button in the Modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #Then User should be able to  view the X button in the Modal
#
  #@tc_Tool_Name_Validation_Experience_10 @regression @functional
  #Scenario: To verify user able to Click the Yes button in the Modal
    #If user clicks on Yes on modal then User provided tool name will be replaced with schema tool name
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #And Click on the Yes Button
    #Then User should be able to Click the Yes button in the Modal
#
  #@tc_Tool_Name_Validation_Experience_11 @regression @functional
  #Scenario: To verify user able to view user provided tool name will be replaced with schema tool name on click on the Yes button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #And Click on the Yes Button
    #Then User should be able to view user provided tool name will be replaced with schema tool name on click on the Yes button
#
  #@tc_Tool_Name_Validation_Experience_12 @regression @functional
  #Scenario: To verify user clicks on the X in the modal, User can update the name manually in the schema tool name
    #Is user clicks on X then names can be updated manually
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #And Observe the Modal is appears
    #And Click on the X Button
    #Then User clicks on the X in the modal, User can update the name manually in the schema tool name
#
  #@tc_Tool_Name_Validation_Experience_13 @regression @functional
  #Scenario: To verify validation modal should appear when user clicks on the generate tool code button
    #validation needs to be checked when user clicks on generate tool code button. if validation fails then name updation modal will appear & tool code will not be generated. If validation is successful then directly tool code generation will start
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then validation modal should appear when user clicks on the generate tool code button
#
  #@tc_Tool_Name_Validation_Experience_14 @regression @functional
  #Scenario: To verify until the name should be matched between user and schema tool name untill then it should display the modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then Until the name should be matched between user and schema tool name untill then it should display the modal
#
  #@tc_Tool_Name_Validation_Experience_15 @regression @functional
  #Scenario: To verify until name is not matching it will not generate the tool code
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then Until name is not matching it will not generate the tool code
#
  #@tc_Tool_Name_Validation_Experience_16 @regression @functional
  #Scenario: To verify if the user name and schema tool name is matching then validation modal will not appear and tool code generation will progress
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then User name and schema tool name is matching then validation modal will not appear and tool code generation will progress
#
  #@tc_Tool_Name_Validation_Experience_17 @regression @functional
  #Scenario: To verify user able to view the validation check upon click on the generate tool code button
    #Acceptance criteria:
#Check validation on click of Generate Tool Code button
#if user proceed on the modal then user provided name should get automatically updated with schema name. modal will close and updated names will be visible in the UI
#if user update names manually and both name are same then validation will pass
#Validation will pass only when user provided and schema tool name is same
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then User should be able to view the validation check upon click on the generate tool code button
#
  #@tc_Tool_Name_Validation_Experience_18 @regression @functional
  #Scenario: To verify user able to click Yes to proceed on the modal then user provided name should get automatically updated with schema name
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then User should be able to click Yes to proceed on the modal then user provided name should get automatically updated with schema name
#
  #@tc_Tool_Name_Validation_Experience_19 @regression @functional
  #Scenario: To verify user able to view modal will close and updated names will be visible in the UI
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then User should be able to view modal will close and updated names will be visible in the UI
#
  #@tc_Tool_Name_Validation_Experience_20 @regression @functional
  #Scenario: To verify user able to update names manually upon clicking on X on the modal
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then User should be able to update names manually upon clicking on X on the modal
#
  #@tc_Tool_Name_Validation_Experience_21 @regression @functional
  #Scenario: To verify user will not able to view the validation modal when both name are same then validation will pass
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then User should not be able to able to view the validation modal when both name are same then validation will pass
#
  #@tc_Tool_Name_Validation_Experience_22 @regression @functional
  #Scenario: To verify Validation will be pass only when user provided and schema tool name is same
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Create a AI agents
    #And Enter the Tool Name & Description
    #And Click on the Generate Tool Definition
    #And Observe the Tool Name in the Schema
    #And Click on the Generate tool code
    #Then Validation will be pass only when user provided and schema tool name is same
#
  #@tc_Advanced WebSite Scrapper_01 @regression @functional
  #Scenario: To verify basic & advanced scraper options for website training
    #Advanced Website Scrapping:  Basic & Advanced Scraper options to be introduced for website training. Feature will be enabled for all projects.
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #Then basic & advanced scraper options should be visible for website training
#
  #@tc_Advanced WebSite Scrapper_02 @regression @functional
  #Scenario: To verify basic & advanced scraper options for website training will be available for all Projects (Dev / Non-Dev)
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #Then basic & advanced scraper options for website training should be available for all Projects (Dev / Non-Dev)
#
  #@tc_Advanced WebSite Scrapper_03 @regression @functional
  #Scenario: To verify user able to scrap simple websites using basic scraper options
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Basic option
    #And Try to train the content
    #And Observe the training is successful
    #Then User should be able to scrap simple websites using basic scraper options
#
  #@tc_Advanced WebSite Scrapper_04 @regression @functional
  #Scenario: To verify user able to scrap complex websites using advanced scraper options
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #Then User should be able to scrap complex websites using advanced scraper options
#
  #@tc_Advanced WebSite Scrapper_05 @regression @functional
  #Scenario: To verify user able to view the helper Text in the I button Scraper label
    #Info Icon Content:
#
#When to use:
#Basic: Recommended when there is a simple website. Use it for first time training. If training is failing repeatedly or accuracy is less, then only move to Advanced
#Advanced: Recommended for more complex websites, JS enabled & dynamic content
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Scraper label
    #And Observe the I button
    #And Mouse hover the i button
    #Then User should be able to view the helper Text in the I button Scraper label
#
  #@tc_Advanced WebSite Scrapper_06 @regression @functional
  #Scenario: To verify user able to view the helper text on hover the i button
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Scraper label
    #And Observe the I button
    #And Mouse hover the i button
    #Then User should be able to view the helper text on hover the i button
#
  #@tc_Advanced WebSite Scrapper_07 @regression @functional
  #Scenario: To verify user able to view the helper message as When to use:
#Basic: Recommended when there is a simple website. Use it for first time training. If training is failing repeatedly or accuracy is less, then only move to Advanced
#Advanced: Recommended for more complex websites, JS enabled & dynamic content
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Scraper label
    #And Observe the I button
    #And Mouse hover the i button
    #Then User should be able to view the helper message as When to use:
#Basic: Recommended when there is a simple website. Use it for first time training. If training is failing repeatedly or accuracy is less, then only move to Advanced
#Advanced: Recommended for more complex websites, JS enabled & dynamic content
#
  #@tc_Advanced WebSite Scrapper_08 @regression @functional
  #Scenario: To verify user able to view the changes available in the Workspace Audit
    #Changes in Workspace Audit:
#Scrapping Type Info to be shown: Add new field “Website Scraper” below Website links in side hug. Module = Content
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then User should be able to view the changes available in the Workspace Audit
#
  #@tc_Advanced WebSite Scrapper_09 @regression @functional
  #Scenario: To verify user able to view the record in the Workspace Audit and  on click side hug appears
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then User should be able to view the record in the Workspace Audit and  on click side hug appears
#
  #@tc_Advanced WebSite Scrapper_10 @regression @functional
  #Scenario: To verify user able to view the WebSite Scraper field below Website links in side hug
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then User should be able to view the WebSite Scraper field below Website links in side hug
#
  #@tc_Advanced WebSite Scrapper_11 @regression @functional
  #Scenario: To verify user able to view the Module name as Content
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then User should be able to view the Module name as Content
#
  #@tc_Advanced WebSite Scrapper_12 @regression @functional
  #Scenario: To verify user able to view the Scrapping Type in the Website Scraper field in the side hug
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then User should be able to view the Scrapping Type in the Website Scraper field in the side hug
#
  #@tc_Advanced WebSite Scrapper_13 @regression @functional
  #Scenario: To verify if user choose Scraper as Basic , In workspace audit it displayed as Basic
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then if user chooses Scraper as Basic , In workspace audit it should displayed as Basic
#
  #@tc_Advanced WebSite Scrapper_14 @regression @functional
  #Scenario: To verify if user choose Scraper as Advanced , In workspace audit it displayed as Advanced
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the Workspace Audit
    #And Observe the Side hug
    #Then if user chooses Scraper as Advanced , In workspace audit it should displayed as Advanced
#
  #@tc_Advanced WebSite Scrapper_15 @regression @functional
  #Scenario: To verify user able to use Advanced option which uses firecrawl scraper for all the URL added for training
    #Acceptance Criteria:
#Advanced option to use firecrawl scraper for all the URL added for training
#New field (Website Scraper) should be visible in the audit side hug for content module
#Basic/Advanced info to be captured in audit of content module when URL are trained
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #Then All the url should be trained successful
#
  #@tc_Advanced WebSite Scrapper_16 @regression @functional
  #Scenario: To verify user able to use complex urls to train using Advanced options
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #Then All the url should be trained successful
#
  #@tc_Advanced WebSite Scrapper_17 @regression @functional
  #Scenario: To verify user able to view the side hug when user clicks on the record in workspace Audit
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the workspace Auidt
    #And Click on the record and Observe the Side Hug
    #And Observe the Module
    #Then User should be able to view the side hug when user clicks on the record in workspace Audit
#
  #@tc_Advanced WebSite Scrapper_18 @regression @functional
  #Scenario: To verify user able to view the Module as Content
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the workspace Auidt
    #And Click on the record and Observe the Side Hug
    #And Observe the Module
    #Then User should be able to view the Module as Content
#
  #@tc_Advanced WebSite Scrapper_19 @regression @functional
  #Scenario: To verify user able to view a new field as WebSite Scraper
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the workspace Auidt
    #And Click on the record and Observe the Side Hug
    #And Observe the Website Scraper field
    #Then User should be able to  view a new field as WebSite Scraper
#
  #@tc_Advanced WebSite Scrapper_20 @regression @functional
  #Scenario: To verify user able to view the Scrapping Type in the Website Scraper field in the side hug
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And Observe the Basic Scraper and Advnaced Scraper Options
    #And Select the Advanced option
    #And Try to train the content
    #And Observe the training is successful
    #And Navigate to the workspace Auidt
    #And Click on the record and Observe the Side Hug
    #And Observe the Website Scraper field
    #Then User should be able to view the Scrapping Type in the Website Scraper field in the side hug
#
  #@tc_Advanced WebSite Scrapper_21 @regression @functional
  #Scenario: To verify user able to view the Advance Pdf Parser options
    #Advanced Pdf Parser: User to have flexibility to use Basic & Advanced parsing option for pdf training
#By default all the pdf will use basic parser
#User can select checkbox (Select Multiselect with Select All functionality) in the advanced column if pdf requires advanced parsing
#Advanced selection will not be present for other format like csv, text.
#Okay button renamed to Submit in Upload UI
#Feature will be enabled for all projects
#Design:
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the Advance Pdf Parser options
#
  #@tc_Advanced WebSite Scrapper_22 @regression @functional
  #Scenario: To verify user able to view the Advance Pdf Parser options are Basic and Advanced
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the Advance Pdf Parser options are Basic and Advanced
#
  #@tc_Advanced WebSite Scrapper_23 @regression @functional
  #Scenario: To verify user able to use the options for PDF parsing
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to use the options for PDF parsing
#
  #@tc_Advanced WebSite Scrapper_24 @regression @functional
  #Scenario: To verify user able to train the pdf using these parsing option
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to train the pdf using these parsing option
#
  #@tc_Advanced WebSite Scrapper_25 @regression @functional
  #Scenario: To verify user able to use pdf parser by default with basic option
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to use pdf parser by default with basic option
#
  #@tc_Advanced WebSite Scrapper_26 @regression @functional
  #Scenario: To verify user able to view prompt appears when uploading the pdf
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view prompt appears when uploading the pdf
#
  #@tc_Advanced WebSite Scrapper_27 @regression @functional
  #Scenario: To verify user able to view checkbox with Multiselect in the advanced column if pdf requires advanced parsing
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view checkbox with Multiselect in the advanced column if pdf requires advanced parsing
#
  #@tc_Advanced WebSite Scrapper_28 @regression @functional
  #Scenario: To verify user able to view checkbox with SelectAll in the advanced column if pdf requires advanced parsing
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view checkbox with SelectAll in the advanced column if pdf requires advanced parsing
#
  #@tc_Advanced WebSite Scrapper_29 @regression @functional
  #Scenario: To verify user able to click on the Multiselect in the advanced column if pdf requires advanced parsing
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to click on the Multiselect in the advanced column if pdf requires advanced parsing
#
  #@tc_Advanced WebSite Scrapper_30 @regression @functional
  #Scenario: To verify user able to click on the checkbox with SelectAll in the advanced column if pdf requires advanced parsing
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to click on the checkbox with SelectAll in the advanced column if pdf requires advanced parsing
#
  #@tc_Advanced WebSite Scrapper_31 @regression @functional
  #Scenario: To verify user able to view the message as Select the 'Advanced' option for PDFs containing images and tabular data, as this may increase training time and incur additional LLM cost.
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the message as Select the 'Advanced' option for PDFs containing images and tabular data, as this may increase training time and incur additional LLM cost.
#
  #@tc_Advanced WebSite Scrapper_32 @regression @functional
  #Scenario: To verify user can select the checkbox when user wants to go for advanced PDF parser
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to select the checkbox when user wants to go for advanced PDF parser
#
  #@tc_Advanced WebSite Scrapper_33 @regression @functional
  #Scenario: To verify user can go for basic pdf parser if user not clicks on the Checkbox
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User can go for basic pdf parser if user not clicks on the Checkbox
#
  #@tc_Advanced WebSite Scrapper_34 @regression @functional
  #Scenario: To verify user able to view the  Advanced selection will not be present for other format like csv, text.
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the  Advanced selection will not be present for other format like csv, text.
#
  #@tc_Advanced WebSite Scrapper_35 @regression @functional
  #Scenario: To verify user able to view the advanced selection will be only for the PDF format
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the advanced selection will be only for the PDF format
#
  #@tc_Advanced WebSite Scrapper_36 @regression @functional
  #Scenario: To verify user able to view Submit button in Upload UI
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view Submit button in Upload UI
#
  #@tc_Advanced WebSite Scrapper_37 @regression @functional
  #Scenario: To verify user able to view the features enabled for all project like Dev or Non-Dev
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the features enabled for all project like Dev or Non-Dev
#
  #@tc_Advanced WebSite Scrapper_38 @regression @functional
  #Scenario: To verify user able to view the X on the prompt and Click on the X button
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the X on the prompt and Click on the X button
#
  #@tc_Advanced WebSite Scrapper_39 @regression @functional
  #Scenario: To verify user able to view the Prompt for unsaved changes when user made changes in the prompt
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the Prompt for unsaved changes when user made changes in the prompt
#
  #@tc_Advanced WebSite Scrapper_40 @regression @functional
  #Scenario: To verify user able to click on cancel will stay on the prompt
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to click on cancel will stay on the prompt
#
  #@tc_Advanced WebSite Scrapper_41 @regression @functional
  #Scenario: To verify user able to click on Confirm will close the prompt
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to click on Confirm will close the prompt
#
  #@tc_Advanced WebSite Scrapper_42 @regression @functional
  #Scenario: To verify user able to view the helper Text in the I button Scraper label
    #Content for Info Icon:
#Default Parsing option for all the pdf files is Basic. Simple pdfs which contains some images and mainly text can be easily parsed without Advanced option.
#
#Use Advanced option only when PDF contains lots of images and nested tabular data (High training time as compared to Basic)
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the helper Text in the I button Scraper label
#
  #@tc_Advanced WebSite Scrapper_43 @regression @functional
  #Scenario: To verify user able to view the helper text on hover the i button
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the helper text on hover the i button
#
  #@tc_Advanced WebSite Scrapper_44 @regression @functional
  #Scenario: To verify user able to view the helper message as 
#
#Default Parsing option for all the pdf files is Basic. Simple pdfs which contains some images and mainly text can be easily parsed without Advanced option.
#
#Use Advanced option only when PDF contains lots of images and nested tabular data (High training time as compared to Basic)
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the helper message as 
#
#Default Parsing option for all the pdf files is Basic. Simple pdfs which contains some images and mainly text can be easily parsed without Advanced option.
#
#Use Advanced option only when PDF contains lots of images and nested tabular data (High training time as compared to Basic)
#
  #@tc_Advanced WebSite Scrapper_45 @regression @functional
  #Scenario: To verify user able to view the Advanced parser to be available for pdf format only
    #Acceptance Criteria:
#Advanced parser to be available for pdf format only
#Pdf to be parsed with advanced option when checkbox is selected in Advanced column
#Pdf to be parsed with basic option (current implementation) when checkbox is not selected in Advanced column
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to view the Advanced parser to be available for pdf format only
#
  #@tc_Advanced WebSite Scrapper_46 @regression @functional
  #Scenario: To veruify user able to parsed the Pdf with advanced option when checkbox is selected in Advanced column
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to parsed the Pdf with advanced option when checkbox is selected in Advanced column
#
  #@tc_Advanced WebSite Scrapper_47 @regression @functional
  #Scenario: To veruify user able to parsed the Pdf with basic option (current implementation) when checkbox is not selected in Advanced column
    #Given I am logged into the AI Admin interface
    #When Log in to the Admin Console.
    #And Navigate to the AI admin Console
    #And Create Generic / Commerce Workspace
    #And Navigate to the content tab
    #And navigate to the File Upload section
    #And Upload the File and Observe the Popup
    #Then User should be able to parsed the Pdf with basic option (current implementation) when checkbox is not selected in Advanced column
#

#@ai_admin @automated @skill_knowledge_selection
#Feature: Skill knowledge selection Management
  #Feature for managing Skill knowledge selection functionality in AI Admin Console
#
  #@tc_TC_Skill_Knowledge_Selection_01 @regression @functional
  #Scenario: To verify user able to view the Skill Knowledge Selection from tool listing UI
    #Skill knowledge selection: To allow user control over content selection from tool listing UI.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then User should be able to view the Skill Knowledge Selection from tool listing UI
#
  #@tc_TC_Skill_Knowledge_Selection_02 @regression @functional
  #Scenario: To verify user able to click the Skill Knowledge Selection from tool listing UI
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then User should be able to click the Skill Knowledge Selection from tool listing UI
#
  #@tc_TC_Skill_Knowledge_Selection_03 @regression @functional
  #Scenario: To verify user able to View & Click on the Skill Knowledge Selection available for generic domain
    #Domain Coverage: Generic & Commerce
#Content Tag Selection : Individual content tag selection will be available only for Get_faq_answer_content_tag FAQ system tool when @ is pressed in skills
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then User should be able to View & Click on the Skill Knowledge Selection available for generic domain
#
  #@tc_TC_Skill_Knowledge_Selection_04 @regression @functional
  #Scenario: To verify user able to View & Click on the Skill Knowledge Selection available for commerce domain
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then User should be able to View & Click on the Skill Knowledge Selection available for commerce domain
#
  #@tc_TC_Skill_Knowledge_Selection_05 @regression @functional
  #Scenario: To verify user able to enter @ and view the FAQ system tool
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then To verify user able to enter @ and view the FAQ system tool
#
  #@tc_TC_Skill_Knowledge_Selection_06 @regression @functional
  #Scenario: To verify user able to enter @ and view the FAQ system tool in any fields in the skills page.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then To verify user able to enter @ and view the FAQ system tool in any fields in the skills page.
#
  #@tc_TC_Skill_Knowledge_Selection_07 @regression @functional
  #Scenario: To verify user able to view the added tools in the speciifed field
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then To verify user able to view the added tools in the speciifed field
#
  #@tc_TC_Skill_Knowledge_Selection_08 @regression @functional
  #Scenario: To verify user able to view the created content tag if user selects only for Get_faq_answer_content_tag
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then To verify user able to view the created content tag if user selects only for Get_faq_answer_content_tag
#
  #@tc_TC_Skill_Knowledge_Selection_09 @regression @functional
  #Scenario: To verify user able to view the tags inform of menu dropdown as in the Figma
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #Then To verify user able to view the tags inform of menu dropdown as in the Figma
#
  #@tc_TC_Skill_Knowledge_Selection_10 @regression @functional
  #Scenario: To verify user able to view the created content tag in the content tab in the menu dropdown when user selects only for Get_faq_answer_content_tag
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then To verify user able to view the created content tag in the content tab in the menu dropdown when user selects only for Get_faq_answer_content_tag
#
  #@tc_TC_Skill_Knowledge_Selection_11 @regression @functional
  #Scenario: To verify user able to choose the content tags from the dropdown
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then To verify user able to choose the content tags from the dropdown
#
  #@tc_TC_Skill_Knowledge_Selection_12 @regression @functional
  #Scenario: To verify user will not be able to view the content tags for other FAQ system tools
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then To verify user will not be able to view the content tags for other FAQ system tools
#
  #@tc_TC_Skill_Knowledge_Selection_13 @regression @functional
  #Scenario: To verify user able to view the FAQ system tool
    #FAQ System tools will be available to answer user queries
#Get_faq_answer: Will refer all content tags
#Get_faq_answer_content_tag: Will refer Selected specific content tag
#Get_context_data: Will refer all content tags
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should be able to view the FAQ system tool
#
  #@tc_TC_Skill_Knowledge_Selection_14 @regression @functional
  #Scenario: To verify user able to get answer user queries using FAQ system tools
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should be able to get answer user queries using FAQ system tools
#
  #@tc_TC_Skill_Knowledge_Selection_15 @regression @functional
  #Scenario: To verify user able to get answer from all content tags using Get_faq_answer
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer
    #Then User should be able to get answer from all content tags using Get_faq_answer
#
  #@tc_TC_Skill_Knowledge_Selection_16 @regression @functional
  #Scenario: To verify user able to view FAQ answer generated by Get_faq_answer
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer
    #Then User should be able to view FAQ answer generated by Get_faq_answer
#
  #@tc_TC_Skill_Knowledge_Selection_17 @regression @functional
  #Scenario: To verify user able to get answer from specified content tags using Get_faq_answer_content_tag
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then User should be able to get answer from specified content tags using Get_faq_answer_content_tag
#
  #@tc_TC_Skill_Knowledge_Selection_18 @regression @functional
  #Scenario: To verify user able to view FAQ answer from specified content tags using Get_faq_answer_content_tag
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then User should be able to view FAQ answer from specified content tags using Get_faq_answer_content_tag
#
  #@tc_TC_Skill_Knowledge_Selection_19 @regression @functional
  #Scenario: To verify user able to get context from specified content tags using Get_context_data will refer all content tags
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_context_data
    #Then User should be able to get context from specified content tags using Get_context_data will refer all content tags
#
  #@tc_TC_Skill_Knowledge_Selection_20 @regression @functional
  #Scenario: To verify user able to view the context from specified content tags using Get_context_data will refer all content tags
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_context_data
    #Then User should be able to view the context from specified content tags using Get_context_data will refer all content tags
#
  #@tc_TC_Skill_Knowledge_Selection_21 @regression @functional
  #Scenario: To verify user able to view the tags format when selecting Get_faq_answer_content_tag  as per the FIgma
    #Format to show in UI when faq tool is selected: Applicable only for Get_faq_answer_content_tag  tool where specific tag can be selected. When all content tags are referred then by then only tool name will be displayed in the instructions.
#
#Get_faq_answer_content_tag (Debit) - Here Debit is the tag name
#Get_faq_answer
#Get_context_data
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then Uer should be able to view the tags format when selecting Get_faq_answer_content_tag  as per the FIgma
#
  #@tc_TC_Skill_Knowledge_Selection_22 @regression @functional
  #Scenario: To verify user able to select the specific tags on selecting the Get_faq_answer_content_tag
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then Uer should be able to select the specific tags on selecting the Get_faq_answer_content_tag
#
  #@tc_TC_Skill_Knowledge_Selection_23 @regression @functional
  #Scenario: To verify user able to view the selected content tag after the tool as Get_faq_answer_content_tag (Debit) - Here Debit is the tag name
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then Uer should be able to view the selected content tag after the tool as Get_faq_answer_content_tag (Debit) - Here Debit is the tag name
#
  #@tc_TC_Skill_Knowledge_Selection_24 @regression @functional
  #Scenario: To verify user able to select all the content tag he can choose Get_faq_answer to refer all the tags
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer
    #Then Uer should be able to select all the content tag he can choose Get_faq_answer to refer all the tags
#
  #@tc_TC_Skill_Knowledge_Selection_25 @regression @functional
  #Scenario: To verify user able to view the context from specified content tags using Get_context_data will refer all content tags
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer
    #Then Uer should be able to view the context from specified content tags using Get_context_data will refer all content tags
#
  #@tc_TC_Skill_Knowledge_Selection_26 @regression @functional
  #Scenario: To verify user able to view available content tags in tool listing UI for Get_faq_answer_content_tag tool
    #Acceptance Criteria:
#Show available content tags in tool listing UI for Get_faq_answer_content_tag tool
#Tool & associated tag should be added in the required format in skill instructions
#Agent to refer all/specific tags based on tool selection while answering user queries
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then User should be able to view available content tags in tool listing UI for Get_faq_answer_content_tag tool
#
  #@tc_TC_Skill_Knowledge_Selection_27 @regression @functional
  #Scenario: To verify user able to view Tool & associated tag should be added in the required format in skill instructions as per FIgma
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then User should be able to view Tool & associated tag should be added in the required format in skill instructions as per FIgma
#
  #@tc_TC_Skill_Knowledge_Selection_28 @regression @functional
  #Scenario: To verify Agent to refer all/specific tags based on tool selection while answering user queries
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then Agent should be able to refer all/specific tags based on tool selection while answering user queries
#
  #@tc_TC_Skill_Knowledge_Selection_29 @regression @functional
  #Scenario: To verify user able to select the multiple content tag using the Get_faq_answer_content_tag tool in the same field multiple times, But Multi selection is not available
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention Get_faq_answer_content_tag
    #Then User should be able to select the tool in the same field multiple times, But Multi selection is not available Get_faq_answer_content_tag tool
#

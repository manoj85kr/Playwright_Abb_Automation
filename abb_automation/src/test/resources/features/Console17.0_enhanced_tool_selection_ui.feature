#@ai_admin @automated @enhanced_tool_selection_ui
#Feature: Enhanced tool selection UI Management
  #Feature for managing Enhanced tool selection UI functionality in AI Admin Console
#
  #@tc_TC_Skill_Knowledge_Selection_30 @regression @functional
  #Scenario: To verify user able to view the Tool Name and Description on pressing @
    #3.  Enhanced tool selection UI: 
#Show tool name & description when @ is pressed to referring tool name in the instructions
#Add a label for system tool
#
#Acceptance Criteria:
#System tool tag to be visible for system tool
#Tool Name & Description to be visible when @ is pressed
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should be able to view the Tool Name and Description on pressing @
#
  #@tc_TC_Skill_Knowledge_Selection_31 @regression @functional
  #Scenario: To verify user able to view the Tool Name and Description as it is while creation of Tool Name and Description
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should be able to view the Tool Name and Description as it is while creation of Tool Name and Description
#
  #@tc_TC_Skill_Knowledge_Selection_32 @regression @functional
  #Scenario: To verify user able to view the label as System for the System tools
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should be able to view the label as System for the System tools
#
  #@tc_TC_Skill_Knowledge_Selection_33 @regression @functional
  #Scenario: To verify user will not be able to view the label as System for non-system tool
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should not be able to view the label as System for non-system tool
#
  #@tc_TC_Skill_Knowledge_Selection_34 @regression @functional
  #Scenario: To verify user able to view system tool tag as per Figma
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention
    #Then User should be able to view system tool tag as per Figma
#
  #@tc_TC_Skill_Knowledge_Selection_35 @regression @functional
  #Scenario: To verify user asks question is not referred to the specific selected Content Tag, Then Bot should respond as I don't know the answer
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention select the content Tag
    #And Ask the question in the BOT which is not referred
    #Then User asks question is not referred to the specific selected Content Tag, Then Bot should respond as I don't know the answer
#
  #@tc_TC_Skill_Knowledge_Selection_36 @regression @functional
  #Scenario: To verify user asks questions which is relevant to the training data and user chooses the relevant content tag, Then Bot should respond FAQ answer from All/specific content tag Agent to fetch
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the AI agent
    #And Create the Personality Tab
    #And Create the Skills
    #And Enter @ mention select the content Tag
    #And Ask the question in the BOT which is referred
    #Then User asks questions which is relevant to the training data and user chooses the relevant content tag, Then Bot should respond FAQ answer from All/specific content tag Agent to fetch
#

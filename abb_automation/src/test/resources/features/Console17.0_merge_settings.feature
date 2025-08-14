#@ai_admin @automated @merge_settings
#Feature: Merge Settings Management
  #Feature for managing Merge Settings functionality in AI Admin Console
#
  #@tc_Merge_Settings_01 @regression @functional
  #Scenario: To verify user able to view the Agent settings inside Workspace Settings tab
    #4. Merging Agent Settings inside Workspace Settings tab
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #Then User should be able to view the Agent settings inside Workspace Settings tab
#
  #@tc_Merge_Settings_02 @regression @functional
  #Scenario: To verify user able to view the Agent settings only in the Dev mode
    #Applicable only for dev mode
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #Then User should be able to view the Agent settings only in the Dev mode
#
  #@tc_Merge_Settings_03 @regression @functional
  #Scenario: To verify user unable to view the agent settings in the Non dev mode
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #Then User should not  be able to  view the agent settings in the Non dev mode
#
  #@tc_Merge_Settings_04 @regression @functional
  #Scenario: To Verify user able to view the settings tab
    #Workspace & Agent Settings to be merged under Single Settings Tab
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #Then User should be able to view the settings tab
#
  #@tc_Merge_Settings_05 @regression @functional
  #Scenario: To verify user able to view the Workspace and Agent sub tab under settings Main Tab
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #Then User should be able to view the Workspace and Agent sub tab under settings Main Tab
#
  #@tc_Merge_Settings_06 @regression @functional
  #Scenario: To verify user able to view Cancel and Save/Train button
    #Static bar introduced for Cancel and Save/Save & Train button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And Observe the Cancel and Save & Train button
    #Then User should be able to view Cancel and Save/Train button
#
  #@tc_Merge_Settings_07 @regression @functional
  #Scenario: To verify user able to view Cancel and Save/Train button visible in both the tabs
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And Observe the Cancel and Save & Train button
    #Then User should be able to view Cancel and Save/Train button visible in both the tabs
#
  #@tc_Merge_Settings_08 @regression @functional
  #Scenario: To verify user able to view Cancel and Save/Train button in static bar
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And Observe the Cancel and Save & Train button
    #Then User should be able to view Cancel and Save/Train button in static bar
#
  #@tc_Merge_Settings_09 @regression @functional
  #Scenario: To verify user able to view Cancel and Save/Train button in static bar at the bottom of screen
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And Observe the Cancel and Save & Train button
    #Then User should be able to view Cancel and Save/Train button in static bar at the bottom of screen
#
  #@tc_Merge_Settings_10 @regression @functional
  #Scenario: To verify user able to add the configurations in the settings tab
    #Confirmation modal to appear when user make changes but clicks on Cancel or tries to move away from the settings sub tab. Applicable for both the sub tabs
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #Then User should be able to add the configurations in the settings tab
#
  #@tc_Merge_Settings_11 @regression @functional
  #Scenario: To verify user able to view the cancel button enabled
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #Then User should be able to view the cancel button enabled
#
  #@tc_Merge_Settings_12 @regression @functional
  #Scenario: To verify user able to click on the cancel button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #Then User should be able to click on the cancel button
#
  #@tc_Merge_Settings_13 @regression @functional
  #Scenario: To verify user able to view the Unsaved confirmation modal appears
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then User should be able to view the Unsaved confirmation modal appears
#
  #@tc_Merge_Settings_14 @regression @functional
  #Scenario: To verify user able to view the Unsaved confirmation modal with Yes and No button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #And Observe yes and No button
    #Then User should be able to view the Unsaved confirmation modal with Yes and No button
#
  #@tc_Merge_Settings_15 @regression @functional
  #Scenario: To verify user clicks on the Yes buton, it will reset the configuration changes to the original state
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then user clicks on the Yes buton, it will reset the configuration changes to the original state
#
  #@tc_Merge_Settings_16 @regression @functional
  #Scenario: To verify user clicks on the No buton, it will navigate to the settings page again with recent chages, so that user can click on save to proceed the settings savings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then User clicks on the No buton, it will navigate to the settings page again with recent chages, so that user can click on save to proceed the settings savings
#
  #@tc_Merge_Settings_17 @regression @functional
  #Scenario: To verify user able to view the Unsaved confirmation modal appears when user switch to other tabs without savings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then User should be able to view the Unsaved confirmation modal appears when user switch to other tabs without savings
#
  #@tc_Merge_Settings_18 @regression @functional
  #Scenario: To verify user able to view the Unsaved confirmation modal with Yes and No button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then User should be able to view the Unsaved confirmation modal with Yes and No button
#
  #@tc_Merge_Settings_19 @regression @functional
  #Scenario: To verify user clicks on the Yes buton, it will reset the configuration changes and navigates to the tab
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then User clicks on the Yes buton, it will reset the configuration changes and navigates to the tab
#
  #@tc_Merge_Settings_20 @regression @functional
  #Scenario: To verify user clicks on the No buton, it will navigate to the settings page again with , so that user can click on save to proceed the settings savings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then User clicks on the No buton, it will navigate to the settings page again with , so that user can click on save to proceed the settings savings
#
  #@tc_Merge_Settings_21 @regression @functional
  #Scenario: To verify this changes will be applicable for both the tabs
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on cancel button
    #And Observe the Unsaved Confirmation message
    #Then changes will be applicable for both the tabs
#
  #@tc_Merge_Settings_22 @regression @functional
  #Scenario: To verify user able to view the Save & Train button is enabled when updating the settings in workspace settings
    #For Workspace Settings: a)  Save & Train to get enabled when user updates the settings or import intent/entity file. b) Edit functionality is not required as by default user will be able to change the settings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on Save & train
    #Then User should be able to view the Save & Train button is enabled when updating the settings in workspace settings
#
  #@tc_Merge_Settings_23 @regression @functional
  #Scenario: To verify user able to view the Save & Train button is enabled when updating the  import intent/entity file in workspace settings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on Save & train
    #Then User should be able to view the Save & Train button is enabled when updating the  import intent/entity file in workspace settings
#
  #@tc_Merge_Settings_24 @regression @functional
  #Scenario: To verify if new user / returning naviagte to the settings , Save & Train button will be disbaled untill there is some changes happening
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on Save & train
    #Then new user / returning naviagte to the settings , Save & Train button will be disbaled untill there is some changes happening
#
  #@tc_Merge_Settings_25 @regression @functional
  #Scenario: To verify user will not able to view the edit settings button
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on Save & train
    #Then User will not able to view the edit settings button
#
  #@tc_Merge_Settings_26 @regression @functional
  #Scenario: To verify Edit functionality is not required as by default user will be able to change the settings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And update configurations in settings tab
    #And Click on Save & train
    #Then Edit functionality is not required as by default user will be able to change the settings
#
  #@tc_Merge_Settings_27 @regression @functional
  #Scenario: To verify user able to view Agent settings tab in disabled if no AI agent is confgured
    #Agent Settings tab will remain in disabled state if no AI agent is configured. On hover over Agent tab show message “Please configure the AI agent to view Agent settings”
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #Then User should be able to view Agent settings tab in disabled if no AI agent is confgured
#
  #@tc_Merge_Settings_28 @regression @functional
  #Scenario: To verify user able to hover over the agent tab if it disabled, it shows message as “Please configure the AI agent to view Agent settings”
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And Mouse Hover Agents Tab
    #Then User should be able to hover over the agent tab if it disabled, it shows message as “Please configure the AI agent to view Agent settings”
#
  #@tc_Merge_Settings_29 @regression @functional
  #Scenario: To verify Agent settings tab will be enabled once the AI agents is configured
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Workspace and Agent tabs
    #And Mouse Hover Agents Tab
    #Then Agent settings tab will be enabled once the AI agents is configured
#
  #@tc_Merge_Settings_30 @regression @functional
  #Scenario: To Verify user able to view the Cancel and Save & Train button is in disabled state by Default
    #Cancel and Save/Save & Train Experience: 
#By default Cancel and Save & Train will be in disable state
#Buttons will get enabled when user tries to update settings
#Once Settings are saved then cancel & Save/Save& Train will go in disabled state
#Green success toast when Save/Save & Train is successful
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Cancel and Save & Train
    #Then User should be able to view the Cancel and Save & Train button is in disabled state by Default
#
  #@tc_Merge_Settings_31 @regression @functional
  #Scenario: To verify user able to view the Cancel and Save & Train button is in enabled state when user updates the settings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Cancel and Save & Train
    #Then User should be able to view the Cancel and Save & Train button is in enabled state when user updates the settings
#
  #@tc_Merge_Settings_32 @regression @functional
  #Scenario: To verify user able to click on the Save & Train it should save the data properly
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Cancel and Save & Train
    #Then User should be able to click on the Save & Train it should save the data properly
#
  #@tc_Merge_Settings_33 @regression @functional
  #Scenario: To verify user able to view the Save & Train and Cancel button is in disabled state once user saves the data
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Cancel and Save & Train
    #Then User should be able to view the Save & Train and Cancel button is in disabled state once user saves the data
#
  #@tc_Merge_Settings_34 @regression @functional
  #Scenario: To verify user able to view the Green toast message when save & train is successful
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Cancel and Save & Train
    #And Click on Save & Train
    #Then User should be able to view the Green toast message when save & train is successful
#
  #@tc_Merge_Settings_35 @regression @functional
  #Scenario: To verify its applicable for both the tabs
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe Cancel and Save & Train
    #And Click on Save & Train
    #Then its applicable for both the tabs
#
  #@tc_Merge_Settings_36 @regression @functional
  #Scenario: To verify user able to view the message as Workspace settings successfully updated. for Workspace Settings
    #Toast Message on Success
                #Workspace Settings: Workspace settings successfully updated.
                #Agent Settings: Agent settings successfully updated.
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Workspace Tab and Update the configuratio
    #And Click on Save & Train
    #Then User should be able to view the message as Workspace settings successfully updated. for Workspace Settings
#
  #@tc_Merge_Settings_37 @regression @functional
  #Scenario: To verify user able to view the message as Agent settings successfully updated. for Agent Settings
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab and Update the configuratio
    #And Click on Save & Train
    #Then User should be able to view the message as Agent settings successfully updated. for Agent Settings
#
  #@tc_Merge_Settings_38 @regression @functional
  #Scenario: To verify user able to view the Merged settings option only if projects has Dev mode where AI agent is enabled
    #Acceptance Criteria:
#Merged settings to be visible only in projects with dev mode access where AI agent is enabled
#Toast message on success/failure of settings updation/training
#Confirmation modal to appear when user make changes but clicks on Cancel or tries to move away from the settings sub tab
#Agent Settings tab will remain in disabled state if no AI agent is configured
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then User should be able to view the Merged settings option only if projects has Dev mode where AI agent is enabled
#
  #@tc_Merge_Settings_39 @regression @functional
  #Scenario: To verify user unable to view the Merged settings option if projects does not have Dev mode where AI agent is not enabled
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then User should be able to view the Merged settings option if projects does not have Dev mode where AI agent is not enabled
#
  #@tc_Merge_Settings_40 @regression @functional
  #Scenario: To verify Toast message on success of settings updation
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then Toast message on success of settings updation as XXXXXXXX
#
  #@tc_Merge_Settings_41 @regression @functional
  #Scenario: To verify Toast message on success of settings training
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then Toast message on success of settings training as XXXXXXXX
#
  #@tc_Merge_Settings_42 @regression @functional
  #Scenario: To verify Toast message on failure of settings updation
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then Toast message on failure of settings updation as XXXXXXXX
#
  #@tc_Merge_Settings_43 @regression @functional
  #Scenario: To verify Toast message on failure of settings training
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #Then Toast message on failure of settings training as XXXXXXXX
#
  #@tc_Merge_Settings_44 @regression @functional
  #Scenario: To verify user able to view Confirmation modal to appear when user make changes but clicks on Cancel or tries to move away from the settings sub tab
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Navigate to the Agent Tab
    #And Update the configurations
    #And Click on the cancel button
    #Then User should be able to view Confirmation modal to appear when user make changes but clicks on Cancel or tries to move away from the settings sub tab
#
  #@tc_Merge_Settings_45 @regression @functional
  #Scenario: To verify user able to view Agent Settings tab will remain in disabled state if no AI agent is configured
    #Given I am logged into the AI Admin interface
    #When Login to the Admin Console
    #And Navigate to AI admin
    #And Click on the Commerce /generic Create Workspace
    #And Create Intent / Content in the Workspace
    #And Navigate to the Settings tab
    #And Observe the Agent Tab
    #Then User should be able to view Agent Settings tab will remain in disabled state if no AI agent is configured
#

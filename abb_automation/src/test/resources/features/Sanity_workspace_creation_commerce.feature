	@sanity
Feature: Verify user able to create a commerce workspace with content,Intent,Entities,Teach data upload and Manual utterances and should be ready status
  As a user
  I want to create a comprehensive workspace with all necessary components
  So that I can have a fully functional commerce workspace ready for use with content, intents, entities, and teach data

  Background:
    Given the user is logged into the application
   	
   Scenario: Verify user able to create a commerce workspace with content,Intent,Entities,Teach data upload and Manual utterances and should be ready status
    When the user clicks on the Create Commerce Workspace button
    And the user creates a workspace
    And the user navigates to content tab and creates category "Catalog"
    And the user adds a catalog file to the workspace
    Then the commerce workspace status should be "Ready"
    And the user navigates to content tab and creates category "Gupshup" by clicking on edit content button
    And the user adds a link to the workspace
    Then the workspace status should be "Ready"
    And the user navigates to content tab and creates category "Files" by clicking on edit content button
    And the user adds a Files to the workspace
    Then the workspace status should be "Ready"
    And the user navigates to content tab and creates category "TextInput" by clicking on edit content button
    And the user adds a TextInput to the workspace
    Then the workspace status should be "Ready"
    When the user navigates to the Intent tab
    And the user clicks on Create Intent button
    And the user fills the intent form with name "Order Food" and description "User wants to order food from the restaurant"
    And the user generates utterances for the intent
    And the user adds manual utterances "I want to order food;Can I get some food;I'm hungry"
    And the user saves and trains the intent
    Then the intent should be created successfully
    And the user skips to the next step
    Then the workspace Intent status should be "Ready"
    When the user navigates to the Entities tab
    And the user clicks on Create Entity button
    And the user fills the entity form with name "Order_Item" and description "Item to be ordered"
    And the user selects entity type "Intent-Related"
    And the user maps the entity to intent "Order Food"
    And the user expands the additional parameters section
    And the user adds sample value "1234567890"
    And the user adds root value "pizza"
    And the user adds accepted values "burger;pasta;salad"
    And the user sets regex pattern "^[0-9]{10}$"
    Then the workspace entity status should be "Ready"
    When the user navigates to the Teach tab
   	And the user fills the Teach utterance field with "Show me sneakers in white ?"
    And the user clicks on Teach add button
    And the Teach utterances should be added successfully and message should be displayed as "Utterance has been added successfully"
   	And the user uploads the teach data
   	And the user able to view the upload sucess message as 21
   	Then the user should be able to logout the application
   	
    
    
    
    
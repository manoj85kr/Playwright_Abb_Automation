@sanity
Feature: Verify user able to view the workspace Audit captures the workspace status
  As a user
  I want to create a comprehensive workspace with intent So that I can validate workspace validation

  Background:
    Given the user is logged into the application

  Scenario: Verify user able to view the workspace Audit captures the workspace status
   	When the user clicks on the create workspace button
    And the user creates a generic workspace
    When the user navigates to the Intent tab
    And the user clicks on Create Intent button
    And the user fills the intent form with name "Order Food" and description "User wants to order food from the restaurant"
    And the user generates utterances for the intent
    And the user adds manual utterances "I want to order food;Can I get some food;I'm hungry"
    And the user saves and trains the intent
    Then the intent should be created successfully
    And the user skips to the next step
    Then the workspace Intent status should be "Ready"
    And the user navigates to the AI Admin menu in the side menu by clicking on it
    And the user naviagtes to the workspace audit icon by clicking on it
    And the user observes the workspace audit tab
    And the user observes workspace name in the workspace audit tab
    And the user clicks on workspace name in the workspace audit tab
    And the user observes side hug is opened
    Then the module name should be "Intent"
    And the training details should be "Intent Added"
    And the training status should be "Success"
    And the user close the workspace audit sidehug
   	Then the user should be able to logout the application
   	
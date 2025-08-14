@sanity
Feature: Verify user able to view the workspace validation is working
  As a user
  I want to create a comprehensive workspace with intent So that I can validate workspace validation

  Background:
    Given the user is logged into the application

  Scenario: Verify user able to view the workspace validation is working
    When the user clicks on the Create Workspace button
    And the user creates a workspace
     When the user navigates to the Intent tab
    And the user clicks on Create Intent button
    And the user fills the intent form with name "Order Food" and description "User wants to order food from the restaurant"
    And the user generates utterances for the intent
    And the user adds manual utterances "I want to order food;Can I get some food;I'm hungry"
    And the user saves and trains the intent
    Then the intent should be created successfully
    And the user skips to the next step
    Then the workspace Intent status should be "Ready"
    And the user naviagtes to the workspace validation icon by clicking on it
    And the user observes the Warnings and Recommendation tabs
    And the user observes "Intent-Entity Mapping Missing" in the "Warnings" tab
    And the user observes "Content Missing in Content section" in the "Warnings" tab
    And the user observes "Instructions for answers  missing in Settings section" in the "Warnings" tab
    And the user navigate to the "Recommendation" tabs by clicking on it
    And the user close the workspace validation popup by click on the close button
   	Then the user should be able to logout the application
   	
@sanity
Feature: Verify user able to view the AI Enhanced description in Intent and Entities
  As a user
  I want to create a intent with AI Enhancement description

  Background:
    Given the user is logged into the application

  Scenario: Verify user able to view the AI Enhanced description in Intent and Entities
  When the user clicks on the create workspace button
    And the user creates a generic workspace
    When the user clicks on the Create Workspace button
    And the user creates a workspace
    When the user navigates to the Intent tab
    And the user clicks on Create Intent button
    And the user fills the intent form with name "Order Food" and description "User wants to order food from the restaurant"
    And the user clicks on Enhance with AI button
    And the user able to view the success message as "Generated description enhanced by AI"
    And the user able to view the "Enhance with AI" header in the prompt
    And the user clicks on the insert button 
    Then the user should be able to logout the application
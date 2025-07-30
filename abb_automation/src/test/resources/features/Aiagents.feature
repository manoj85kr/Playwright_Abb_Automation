@sanity
Feature: Verify user able to create a AI agent with skills and should be ready status
  As a user
  I want to create a comprehensive workspace with all necessary components
  So that I can have a fully functional workspace ready for use with AI agents

  Background:
    Given the user is logged into the application

  Scenario: Verify user able to create a AI agent with skills and should be ready status
    When the user clicks on the create workspace button
    And the user creates a generic workspace
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
   	Then the workspace status should be "Ready"
    And the user naviagtes to the "AI Agent" tab
    And the user clicks on the "Get Started" button to navigate to the agent personality tab
    And the user creates Agent personality tab
    And the user able to create a skill in skill tab
    And the user able to view the status as "Ready"
    Then the user should be able to logout the application
   	
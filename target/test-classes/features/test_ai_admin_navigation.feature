@test
Feature: Test AI Admin Navigation
  As a user
  I want to navigate to the AI Admin menu
  So that I can access AI Admin functionality

  @ai-admin-navigation
  Scenario: Navigate to AI Admin menu
    Given the user is logged into the application
    And the user navigates to the AI Admin menu in the side menu by clicking on it
    Then the user should be able to see the AI Admin page 
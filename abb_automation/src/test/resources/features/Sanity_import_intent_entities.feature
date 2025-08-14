@sanity
Feature: Verify user able to upload the Intent and Entities in Settings and should be ready status
  As a user
  I want to import intents and entities from files in a generic workspace
  So that I can efficiently create and manage multiple intents and entities at once

  Background:
   Given the user is logged into the application

  Scenario: Verify user able to upload the Intent and Entities in Settings and should be ready status
  	When the user clicks on the create workspace button
    And the user creates a generic workspace
    And the user navigates to the Settings tab
  	And the user uploads a valid intent and entities file "Valid_Intent_Entities_Minimal.zip"
  	And the user clicks on the Continue button and its in "Ready" status
   	Then the user should be able to logout the application
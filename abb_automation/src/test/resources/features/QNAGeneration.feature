@sanity
Feature: Verify user able to view the QNA generation in commerce and generic workspace
  As a user
  I want to create a comprehensive workspace with links
	So that I can have a fully functional workspace ready for QNA Generation

  Background:
    Given the user is logged into the application

  Scenario: Verify user able to view the QNA generation in commerce and generic workspace
  	When the user clicks on the create workspace button
    And the user creates a generic workspace
    And the user navigates to content tab and creates category "Gupshup"
    And the user adds a link to the workspace with "Only provided page" depth
   	Then the workspace status should be "Ready"
  	And the user navigates to the Evaluate tab
    And the user clicks on the upload Questions button to navigate to the QNA generation prompt
    And the user clicks on the select Content Tag to view the tags
    And the user selects the "Gupshup" from the Content Tag dropdown
    And the user upload the file in the upload Question Field
    And the user view the file upload success message as "Your file has been uploaded successfully"
    And the user able to click on the generate button
    And the user able to view the QNA Generate Progress Loader
    And the user able to view the status as "Ready"
    Then the user should be able to logout the application
   	
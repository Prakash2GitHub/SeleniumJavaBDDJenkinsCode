Feature: Lead functionality

  Background:



  Scenario: Create Lead with Mandatory fields
    When user enters the mandatory details
    And user clicks on save button
    Then user should navigate to view lead page
    And user can see the lead details


  Scenario: Create Lead with all fields
    When user enters the all details
    And user clicks on save button
    Then user should navigate to view lead page
    And user can see the lead details

    @Bulk
  Scenario: Create bulk Leads
    Given user should be on login page
    And user enters valid credentials
    And user need to click on new lead link and fill the mandatory fields and save
    | lastname | company |
    | test1    | test1   |
    | test2    | test2   |
    | test3    | test3   |
    Then clicks on logout and close the browser



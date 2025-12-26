@Loginall
Feature: login functionality

  Background:
    Given user should be on login page

      @Valid @Smoke @Regression
  Scenario: valid login
    When user enters valid credentials
    Then user should navigate to home page
    And user can see the logout option

    @Invalid @Sanity @Regression
  Scenario: Invalid login
    When user enters invalid credentials
    Then user should navigate to login page
    And user can see the error message


    @Invalid @Sanity @Regression
  Scenario Outline: Invalid login with multiset data
    When user enters invalid credentials userid as "<username>" and password as "<password>"
    Then user should navigate to login page
    And user can see the error message

  Examples:
    |username | password |
    | admin1  | test1    |
    | admin2  | test2    |
    | admin3  | test3    |
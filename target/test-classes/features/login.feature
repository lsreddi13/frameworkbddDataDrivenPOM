Feature: Login functionality

  Scenario: failure login
    Given user is on login page
    When user enters invalid username and password
    And clicks on login button
    Then user should see failure message
    Then validate error message

  Scenario: Successful login
    Given user is on login page
    When user enters username and password
    And clicks on login button
    Then user should navigate to dashboard

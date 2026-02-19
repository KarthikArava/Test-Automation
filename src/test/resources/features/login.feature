Feature: Login Functionality

  Scenario: valid login to SauceDemo
    Given user opens the browser
    When user navigate to SauceDemo
    And user enters username
    And user enters password
    And user clicks the login button
    Then user navigate to dashboard
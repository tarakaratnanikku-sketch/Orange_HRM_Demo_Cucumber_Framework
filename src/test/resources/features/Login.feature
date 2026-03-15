Feature: OrangeHRM Logout Functionality

  @TC001_Login
  Scenario: Login with valid credentials
    Given user is on the OrangeHRM login page
    When user enters valid username and password
    And user click on the login button
    Then user should be logged in successfully     

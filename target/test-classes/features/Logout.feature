Feature: OrangeHRM Logout Functionality

  @TC002_Logout
  Scenario: Logout from application successfully
    Given user is logged into the OrangeHRM application
    When user clicks on the user dropdown
    And user clicks on logout option
    Then user should be logged out successfully

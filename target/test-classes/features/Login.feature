@automation
Feature: infoez web application

  @Login
  Scenario Outline: To Verify the valid and invalid login functionality
    Given the user launch the application
    And User click Sign button
    When the user enter username "<username>"
    And the user enter password "<password>"
    And user click on login button
    Then the user redirected the home page "<HomePage>"

    Examples:
      | username            | password     | HomePage |
      |                     | 34567        | InValid1 |
      | 12345678            | 12345678     | InValid2 |
      | 12345678            | 123456       | InValid3 |
      # | surya@gmail.com     | 12345678910  | InValid4 |
      | surya               | 11223344     | InValid5 |
      | aryagmail.com       | arya123      | InValid6 |
      | customer@infoez.com | Customer@123 | Valid    |

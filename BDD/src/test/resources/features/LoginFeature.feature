Feature: Login Functionality
Background:
   Given Open login page
Rule: Login functionality validation
   @smoke
   Scenario Outline: Test login with multiple credentials
    When User enter username "<username>"
    And User enter password "<password>"
    And User clicked login button
    Then "<result>" should be displayed

    Examples:
        | username       | password     | result |
        | standard_user  | secret_sauce | success|
        | wrong_user     | wrong-pass   | fail   |
        |                |              | fail   |
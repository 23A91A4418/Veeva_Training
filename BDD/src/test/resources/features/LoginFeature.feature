Feature: Website browser testing

  Scenario: Open example website
    Given Chrome browser is launched
    When user opens the example website
    Then page title should be "Example Domain"
   Scenario Outline: Test login with multiple credentials
    Given Open login page
    When User enter username "<username>"
    And User enter password "<password>"
    And User clicked login button
    Then "<result>" should be displayed

    Examples:
        | username       | password     | result |
        | standard_user  | secret_sauce | success|
        | wrong_user     | wrong-pass   | fail   |
        |                |              | fail   |

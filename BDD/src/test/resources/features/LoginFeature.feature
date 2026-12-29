Feature: Login Functionality
Background:
   Given Open login page
Rule: Login functionality validation
   @positive
   Scenario Outline: Test login with positive cases
    When User enter username "<username>"
    And User enter password "<password>"
    And User clicked login button
    Then "<result>" should be displayed

    Examples:
        | username               | password     | result |
        | standard_user          | secret_sauce | success|
        | problem_user           | secret_sauce | success|
        | performance_glitch_user| secret_sauce | success|
    @negative
    Scenario Outline: Test Login with negative cases
    When User enter username "<username>"
    And User enter password "<password>"
    And User clicked login button
    Then "<result>" should be displayed

    Examples:
        | username     | password | result |
        | wrong_user   | secret_sauce| fail|
        | standard-user | wrong-pass | fail|
        | wrong_user|wrong-pass|fail|
        |          |secret_sauce|fail|
        |standard_user|       |fail|
        |locked_out_user|secret_sauce|fail|
        |STANDARD_USER|secret_sauce|fail|
    @boundary
    Scenario Outline: Test Login with boundary cases
    When User enter password "<username>"
    And User enter password "<password>"
    And User clicked login button
    Then "<result>" should be displayed

    Examples:
        | username       | password     | result |
        |  standard_user | secret_sauce | fail   |
        | standard_user  |  secret_sauce| fail   |
        | <long_username> | secret_sauce | fail |
        | standard_user | <long_password> | fail |
        | user@#$%       | pass@#$%     | fail   |


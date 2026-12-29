Feature: Login Functionality
Background:
  Given Open login page
Rule: Login Should be successful only with valid credentials
  @positive
  Scenario Outline: Test Login with positive test cases
    When user enter username as "<username>"
    And user enter password as "<password>"
    And user clicked login button
    Then User was directed to dashboard
    Examples:
    | username | password |
    | Admin | admin123 |
  @negative
  Scenario Outline: Test Login with negative Test cases
    When user enter username as "<username>"
    And user enter password as "<password>"
    And user clicked login button
    Then A error message was displayed as "<expected>"
    Examples:
    | username | password | expected |
    | Admin | wrong-pass  | Invalid credentials|
    |WrongUsr|admin123    | Invalid credentials|
    | Admin |            | Required           |
    |      |admin123     | Required           |
    |       |            | Required           |
    |WrongUsr|wrong-pass |Invalid credentials |
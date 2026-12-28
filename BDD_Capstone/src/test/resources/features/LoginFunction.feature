Feature: Login Functionality
Background:
    Given open a OrangeHRM login page
Rule: Valid users can login and logout to OrangeHRM
    @positive
    Scenario: user login with valid credentials
     When User enter username as "Admin"
     And User enter password as "admin123"
     And User clicked login button
     Then User navigated to HR dashboard
Rule: Invalid or missing credentials must be rejected
    @negative
    Scenario Outline: User try login with invalid credentials
     When User enter password "<username>"
     And User enter password "<password>"
     And User clicked login button
     Then The login error message "<expectedMessage>" was displayed
     Examples:
     | username  | password  | expectedMessage   |
     | Admin     | wrong-pass|Invalid Credentials|
     |WrongUsr   | admin123  |Invalid Credentials|
     |           | admin123  |Required           |
     |Admin      |           | Required          |
     |           |           |Required           |
     |Wrongusr   | wrong-pass|Invalid Credentials|




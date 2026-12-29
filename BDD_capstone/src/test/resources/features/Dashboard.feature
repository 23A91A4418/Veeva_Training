Feature: Dashboard Function
Background:
  Given Open login page
  When user enter username as "Admin"
  And user enter password as "admin123"
  And user clicked login button
  Then User was directed to dashboard
Rule: Only valid user with valid credentials can access dashboard
  @smoke @positive
  Scenario Outline: Checking visibility of Widgets
    Then Dashboard widget "<widgetName>" should be visible
    Examples:
    | widgetName              |
    | Time at Work            |
    | My Actions              |
    | Quick Launch            |
    | Buzz Latest Posts       |
    | Employees on Leave Today|
  @positive
  Scenario Outline: Navigate Using Quick Launch shortcuts
    When User clicks quick launch button "<buttonName>"
    Then user should navigated to link containg "<urlPart>"
    Examples:
    | buttonName | urlPart |
    | Assign Leave| assignLeave|
    | Leave List | viewLeaveList|
    | Timesheets    | viewEmployeeTimesheet |
    | Apply Leave   | applyLeave            |
    | My Leave      | viewMyLeaveList       |
    | My Timesheet  | viewMyTimesheet       |
  @positive
  Scenario: Logout from the Dashboard
    When user logs out from the user dropdown
    Then user should be redirected to the login page
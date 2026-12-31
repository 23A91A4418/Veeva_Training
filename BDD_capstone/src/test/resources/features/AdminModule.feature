Feature: Admin Module Functions
    Background:
     Given Open login page
     When user enter username as "Admin"
     And user enter password as "admin123"
     And user clicked login button
     Then User was directed to dashboard
    Scenario: Search for existing system user by username
     When user navigate to Admin Module
     And  user searches for system username "Admin"
     Then system user search results should display "Admin"
    Scenario: Create a new ESS user account with role permissions
     When user navigate to Admin Module
     And user clicks Add user button
     And user selects user role "ESS" and status "Enabled"
     And user selects employee name "a" for the new account
     And  user enters unique username "capstoneUser" and password "password@123"
     And user clicks Save button
     Then success toast message "Successfully Saved" should be displayed

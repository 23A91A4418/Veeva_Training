@hrm @PIM
Feature: Employee Records Management (PIM)
    Background:
      Given Open login page
      When user enter username as "Admin"
      And  user enter password as "admin123"
      And user clicked login button
      Then User was directed to dashboard
    Scenario: Add new Employee with Valid details
     When user navigate to PIM module
     And user clicks Add Employee button
     And user enters first name "James" and last name "Doe"
     And user uploads employee photo
     And user clicks Save button
     Then new employee "James Doe" should be created
    Scenario: Fail to add employee without mandatory fields
     When user navigate to PIM module
     And user clicks Add Employee button
     And user clicks Save button
     Then required field validation error should be displayed
    Scenario: Search for an existing employee by name
     When user navigate to PIM module
     And  user searches for employee name "James Doe"
     Then employee search results should be displayed
    Scenario: Edit an existing employee's personal details
     When user navigate to PIM module
     And  user searches for employee name "James Doe"
     And user clicks the edit icon for the first employee in the results
     And  user updates employee's middle name to "Alexander"
     And user clicks Save button
     Then success toast message "Successfully Updated" should be displayed
    Scenario: Delete an existing employee from the list
     When user navigate to PIM module
     And user searches for employee name "James Doe"
     And user clicks the delete icon for the first employee in the results
     And user confirms the deletion
     Then success toast message "Successfully Deleted" should be displayed


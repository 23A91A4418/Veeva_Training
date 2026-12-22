Feature: Website browser testing

  Scenario: Open example website
    Given Chrome browser is launched
    When user opens the example website
    Then page title should be "Example Domain"
  @smoke
  Scenario: Test Login page with valid credentials
    Given Open login page
    When User enter correct username
    And User enter correct password
    Then User redirected to home page
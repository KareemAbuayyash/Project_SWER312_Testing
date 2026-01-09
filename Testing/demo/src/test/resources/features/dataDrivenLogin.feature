Feature: Data driven login
  As an LMS user
  I want to verify login for multiple roles using external data

  @datadriven
  Scenario: Login with multiple users from CSV
    Given I am on the login page
    When I try all login combinations from "loginData.csv"
    Then each login result should match the expected role

Feature: User Management
  As an admin of the LMS system
  I want to manage users
  So that I can control access to the system

  Scenario: Admin manages users
    Given I am logged in as admin
    When I navigate to the users page
    Then I should see the users management interface
    When I delete user "kareem" if exists
    When I add a new user with username "kareem" email "kareem@gmail.com" name "Kareem" password "123456" role "INSTRUCTOR"
    Then the user "kareem" should appear in the users list

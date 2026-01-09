Feature: Login Functionality
  As a user of the LMS system
  I want to be able to login with different roles
  So that I can access role-specific features

  Scenario: Admin login successfully
    Given I am on the login page
    When I enter username "Ahmad" and password "123456"
    And I click the login button
    Then I should see the "Admin Dashboard" title

  Scenario: Instructor login successfully
    Given I am on the login page
    When I enter username "Elora" and password "123456"
    And I click the login button
    Then I should see the "Instructor Dashboard" title

  Scenario: Student login successfully
    Given I am on the login page
    When I enter username "Sarah" and password "123456"
    And I click the login button
    Then I should see the "Student" title

  Scenario: Student views profile settings
    Given I am on the login page
    When I enter username "Sarah" and password "123456"
    And I click the login button
    When I click the profile menu
    And I click settings
    Then I should see the profile settings page with title "Profile Settings"

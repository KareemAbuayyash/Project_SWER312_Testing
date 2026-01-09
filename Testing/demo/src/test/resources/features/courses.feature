Feature: Course Management
  As a user of the LMS system
  I want to interact with courses
  So that I can learn or manage course content

  Scenario: Instructor manages course content
    Given I am logged in as instructor
    When I navigate to courses and manage content
    And I add content titled "Week 3 Slides" with description "Introduction to French grammar and vocabulary"
    Then the content "Week 3 Slides" should appear in the course

  Scenario: Student views course and content
    Given I am logged in as student
    When I navigate to the courses page
    Then I should see available courses
    When I view the "Beginner French" course
    Then I should see the course details page
    And the course title should be "Course Details"
    When I click on "Week 3 Slides" content
    Then the content should be displayed

  Scenario: Student views assignment answer
    Given I am logged in as student
    When I navigate to coursework page
    And I click on "Testing" assignment
    Then I should see the assignment title "Testing"
    When I click view submission file
    Then the submission file should be displayed

  

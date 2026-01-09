Feature: Quiz Management
  As an instructor of the LMS system
  I want to create and manage quizzes
  So that I can assess student learning

  Scenario: Instructor creates a new quiz
    Given I am logged in as instructor
    When I navigate to the quizzes page
    Then I should see the "Quizzes" page title
    When I create a quiz for "Beginner French" course
    And I set quiz title to "Midterm Review"
    And I set questions per page to "2"
    And I add a question "2+2 =" with options "3,4,5" and correct answer "4"
    Then the quiz should be created successfully

  Scenario: Instructor checks quiz submissions
    Given I am logged in as instructor
    When I navigate to quiz submissions page
    And I select course "Beginner French" for submissions
    And I select quiz "QUIZ 1" for submissions
    Then I should see student "Sarah" in the submissions list
    When I click view answer for the submission
    Then I should see the student's quiz answers

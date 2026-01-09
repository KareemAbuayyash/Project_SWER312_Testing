# BDD Test Scenarios - Quick Reference

## Summary
- **Total Scenarios:** 12
- **Feature Files:** 4
- **Step Definition Classes:** 4
- **Test Status:** ✅ All Passing

---

## 📋 Feature Files Overview

### 1️⃣ login.feature (3 scenarios)
```gherkin
Feature: Login Functionality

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
```

---

### 2️⃣ users.feature (3 scenarios)
```gherkin
Feature: User Management

Scenario: Admin navigates to users page
  Given I am logged in as admin
  When I navigate to the users page
  Then I should see the users management interface

Scenario: Admin searches for existing user
  Given I am logged in as admin
  And I am on the users page
  When I search for username "kareem"
  Then I should see user "kareem" in the search results

Scenario: Admin adds a new user
  Given I am logged in as admin
  And I am on the users page
  When I add a new user with username "testuser" email "testuser@gmail.com" name "Test User" password "123456" role "STUDENT"
  Then the user "testuser" should appear in the users list
```

---

### 3️⃣ courses.feature (4 scenarios)
```gherkin
Feature: Course Management

Scenario: Student navigates to courses page
  Given I am logged in as student
  When I navigate to the courses page
  Then I should see available courses

Scenario: Student views a specific course
  Given I am logged in as student
  And I am on the courses page
  When I view the "Beginner French" course
  Then I should see the course details page
  And the course title should be "Course Details"

Scenario: Student views course content
  Given I am logged in as student
  And I am viewing the "Beginner French" course
  When I click on "Week 3 Slides" content
  Then the content should be displayed

Scenario: Instructor manages course content
  Given I am logged in as instructor
  When I navigate to courses and manage content
  And I add content titled "Week 3 Slides" with description "Introduction to French grammar and vocabulary"
  Then the content "Week 3 Slides" should appear in the course
```

---

### 4️⃣ quizzes.feature (2 scenarios)
```gherkin
Feature: Quiz Management

Scenario: Instructor navigates to quizzes page
  Given I am logged in as instructor
  When I navigate to the quizzes page
  Then I should see the "Quizzes" page title

Scenario: Instructor creates a new quiz
  Given I am logged in as instructor
  And I am on the quizzes page
  When I create a quiz for "Beginner French" course
  And I set quiz title to "Midterm Review"
  And I set questions per page to "2"
  And I add a question "2+2 =" with options "3,4,5" and correct answer "4"
  Then the quiz should be created successfully
```

---

## 🔧 Step Definitions Mapping

### LoginSteps.java
| Step Pattern | Method |
|-------------|---------|
| `Given I am on the login page` | i_am_on_the_login_page() |
| `When I enter username {string} and password {string}` | i_enter_username_and_password() |
| `When I click the login button` | i_click_the_login_button() |
| `Then I should see the {string} title` | i_should_see_the_title() |
| `Given I am logged in as admin` | i_am_logged_in_as_admin() |
| `Given I am logged in as instructor` | i_am_logged_in_as_instructor() |
| `Given I am logged in as student` | i_am_logged_in_as_student() |

### UsersSteps.java
| Step Pattern | Method |
|-------------|---------|
| `When I navigate to the users page` | i_navigate_to_the_users_page() |
| `Then I should see the users management interface` | i_should_see_the_users_management_interface() |
| `Given I am on the users page` | i_am_on_the_users_page() |
| `When I search for username {string}` | i_search_for_username() |
| `Then I should see user {string} in the search results` | i_should_see_user_in_the_search_results() |
| `When I add a new user with...` | i_add_a_new_user() |
| `Then the user {string} should appear in the users list` | the_user_should_appear_in_the_users_list() |

### CoursesSteps.java
| Step Pattern | Method |
|-------------|---------|
| `When I navigate to the courses page` | i_navigate_to_the_courses_page() |
| `Then I should see available courses` | i_should_see_available_courses() |
| `Given I am on the courses page` | i_am_on_the_courses_page() |
| `When I view the {string} course` | i_view_the_course() |
| `Then I should see the course details page` | i_should_see_the_course_details_page() |
| `Then the course title should be {string}` | the_course_title_should_be() |
| `Given I am viewing the {string} course` | i_am_viewing_the_course() |
| `When I click on {string} content` | i_click_on_content() |
| `Then the content should be displayed` | the_content_should_be_displayed() |
| `When I navigate to courses and manage content` | i_navigate_to_courses_and_manage_content() |
| `When I add content titled {string} with description {string}` | i_add_content_titled_with_description() |
| `Then the content {string} should appear in the course` | the_content_should_appear_in_the_course() |

### QuizzesSteps.java
| Step Pattern | Method |
|-------------|---------|
| `When I navigate to the quizzes page` | i_navigate_to_the_quizzes_page() |
| `Then I should see the {string} page title` | i_should_see_the_page_title() |
| `Given I am on the quizzes page` | i_am_on_the_quizzes_page() |
| `When I create a quiz for {string} course` | i_create_a_quiz_for_course() |
| `When I set quiz title to {string}` | i_set_quiz_title_to() |
| `When I set questions per page to {string}` | i_set_questions_per_page_to() |
| `When I add a question {string} with options {string} and correct answer {string}` | i_add_a_question_with_options_and_correct_answer() |
| `Then the quiz should be created successfully` | the_quiz_should_be_created_successfully() |

---

## 📊 Test Coverage by Role

### Admin (4 scenarios)
- Login ✅
- Navigate to users ✅
- Search users ✅
- Add new user ✅

### Instructor (5 scenarios)
- Login ✅
- Navigate to quizzes ✅
- Create quiz ✅
- Navigate to courses ✅
- Manage course content ✅

### Student (3 scenarios)
- Login ✅
- Navigate to courses ✅
- View course ✅
- View course content ✅

---

## 🚀 Quick Commands

```bash
# Run all tests
mvn clean test

# Run with Chrome
mvn test -Dbrowser=chrome

# Run with Firefox
mvn test -Dbrowser=firefox

# View HTML report
Invoke-Item target\cucumber-reports\cucumber.html

# View test results
cat target\surefire-reports\TEST-*.xml
```

---

## ✅ Test Execution Results

```
[INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

**All 12 BDD scenarios passing successfully!** 🎉

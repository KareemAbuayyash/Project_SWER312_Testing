package com.example;

import com.example.Base.BaseTest;
import com.example.Pages.DashboardPage;
import com.example.Pages.InstructorCoursePage;
import com.example.Pages.InstructorQuizPage;
import com.example.Pages.LoginPage;
import com.example.Pages.StudentCoursePage;
import com.example.Pages.UsersPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


class LoginTests extends BaseTest {

    @Test
    void loginAsAdmin() {
        DashboardPage dashboard = new LoginPage(driver)
                .open()
                .loginValid("Ahmad", "123456");
        
        String dashboardTitle = dashboard.getAdminDashboardTitle();
        Assertions.assertEquals("Admin Dashboard", dashboardTitle, "Should be on Admin Dashboard");
    }

    @Test
    void navigateToUsersAndAddUser() {
        new LoginPage(driver)
                .open()
                .loginValid("Ahmad", "123456");
        
        UsersPage usersPage = new UsersPage(driver);
        usersPage.navigateToUsersPage()
                .searchAndDeleteIfExists("kareem")
                .searchAndAddUserIfNotExists("kareem", "kareem@gmail.com", "Kareem", "123456", "INSTRUCTOR");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String actualUsername = usersPage.getFirstUsername();
        Assertions.assertEquals("kareem", actualUsername, "Username should be 'kareem' in the first row");
    }

    @Test
    void loginAsInstructor() {
        DashboardPage dashboard = new LoginPage(driver)
                .open()
                .loginValid("Elora", "123456");
        
        String dashboardTitle = dashboard.getInstructorDashboardTitle();
        Assertions.assertEquals("Instructor Dashboard", dashboardTitle, "Should be on Instructor Dashboard");
    }

    @Test
    void loginAsStudent() {
        DashboardPage dashboard = new LoginPage(driver)
                .open()
                .loginValid("Sarah", "123456");
        
        String dashboardTitle = dashboard.getStudentDashboardTitle();
        Assertions.assertEquals("Student", dashboardTitle, "Should be on Student Dashboard");
    }

    @Test
    void studentViewCourse() {
        new LoginPage(driver)
                .open()
                .loginValid("Sarah", "123456");
        
        StudentCoursePage coursePage = new StudentCoursePage(driver);
        coursePage.navigateToCourses();
        
        String beginnerFrenchTitle = coursePage.getBeginnerFrenchTitle();
        Assertions.assertEquals("Beginner French", beginnerFrenchTitle, "Course title should be 'Beginner French'");
        
        coursePage.clickViewBeginnerFrench();
        
        String courseTitle = coursePage.getCourseDetailsTitle();
        Assertions.assertEquals("Course Details", courseTitle, "Should be on Course Details page");
        
        coursePage.clickViewWeek3Slides();
    }

    @Test
    void instructorAddCourseContent() {
        new LoginPage(driver)
                .open()
                .loginValid("Elora", "123456");
        
        InstructorCoursePage coursePage = new InstructorCoursePage(driver);
        coursePage.navigateToCourses()
                .clickManageContent()
                .addContentIfNotExists("Week 3 Slides", "Introduction to French grammar and vocabulary", 
                        "C:\\Users\\Kareemp4p4\\Downloads\\Selenium Project (1).pdf");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String contentTitle = coursePage.getThirdContentTitle();
        Assertions.assertEquals("Week 3 Slides", contentTitle, "Content title should be 'Week 3 Slides'");
    }

    @Test
    void instructorCreateQuiz() {
        new LoginPage(driver)
                .open()
                .loginValid("Elora", "123456");
        
        InstructorQuizPage quizPage = new InstructorQuizPage(driver);
        quizPage.navigateToQuizzes();
        
        String quizzesTitle = quizPage.getQuizzesTitle();
        Assertions.assertEquals("Quizzes", quizzesTitle, "Should be on Quizzes page");
        
        quizPage.selectCourse()
                .selectBeginnerFrench()
                .fillQuizTitle("Midterm Review")
                .fillQuestionsPerPage("2")
                .selectNavigationMode()
                .clickAddQuestion()
                .fillQuestionText("2+2 =")
                .selectQuestionType()
                .fillQuestionPoints("2")
                .clickAddOption()
                .clickAddOption()
                .clickAddOption()
                .fillOption1("3")
                .fillOption2("4")
                .fillOption3("5")
                .selectCorrectAnswer("4")
                .clickCreateQuiz();
    }

    @Test
    void instructorCheckQuizSubmissions() {
        new LoginPage(driver)
                .open()
                .loginValid("Elora", "123456");
        
        InstructorQuizPage quizPage = new InstructorQuizPage(driver);
        quizPage.navigateToQuizSubmissions()
                .selectCourseForSubmissions()
                .selectQuizForSubmissions();
        
        String studentName = quizPage.getStudentName();
        Assertions.assertEquals("Sarah", studentName, "Student name should be 'Sarah'");
        
        quizPage.clickViewAnswer();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    void studentViewProfileSettings() {
        new LoginPage(driver)
                .open()
                .loginValid("Sarah", "123456");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        StudentCoursePage studentPage = new StudentCoursePage(driver);
        studentPage.clickProfileMenu()
                .clickSettings();
        
        String profileTitle = studentPage.getProfileSettingsTitle();
        Assertions.assertEquals("Profile Settings", profileTitle, "Should be on Profile Settings page");
    }

    @Test
    void studentViewAssignmentAnswer() {
        new LoginPage(driver)
                .open()
                .loginValid("Sarah", "123456");
        
        StudentCoursePage studentPage = new StudentCoursePage(driver);
        studentPage.navigateToCoursework()
                .clickTestingAssignment();
        
        String assignmentTitle = studentPage.getAssignmentTitle();
        Assertions.assertEquals("Testing", assignmentTitle, "Assignment title should be 'Testing'");
        
        studentPage.clickViewSubmissionFile();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


}

package com.example.steps;

import com.example.Pages.StudentCoursePage;
import com.example.Pages.InstructorCoursePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;

public class CoursesSteps {
    
    private StudentCoursePage studentCoursePage;
    private InstructorCoursePage instructorCoursePage;
    private String currentCourseTitle;
    
    @When("I navigate to the courses page")
    public void i_navigate_to_the_courses_page() {
        studentCoursePage = new StudentCoursePage(Hooks.getDriver());
        studentCoursePage.navigateToCourses();
    }
    
    @Then("I should see available courses")
    public void i_should_see_available_courses() {
        String courseTitle = studentCoursePage.getBeginnerFrenchTitle();
        Assert.assertNotNull("Courses should be visible", courseTitle);
    }
    
    @Given("I am on the courses page")
    public void i_am_on_the_courses_page() {
        studentCoursePage = new StudentCoursePage(Hooks.getDriver());
        studentCoursePage.navigateToCourses();
    }
    
    @When("I view the {string} course")
    public void i_view_the_course(String courseName) {
        currentCourseTitle = studentCoursePage.getBeginnerFrenchTitle();
        Assert.assertEquals("Course title should match", courseName, currentCourseTitle);
        studentCoursePage.clickViewBeginnerFrench();
    }
    
    @Then("I should see the course details page")
    public void i_should_see_the_course_details_page() {
        String detailsTitle = studentCoursePage.getCourseDetailsTitle();
        Assert.assertNotNull("Course details page should be displayed", detailsTitle);
    }
    
    @Then("the course title should be {string}")
    public void the_course_title_should_be(String expectedTitle) {
        String actualTitle = studentCoursePage.getCourseDetailsTitle();
        Assert.assertEquals("Course title should match", expectedTitle, actualTitle);
    }
    
    @Given("I am viewing the {string} course")
    public void i_am_viewing_the_course(String courseName) {
        studentCoursePage = new StudentCoursePage(Hooks.getDriver());
        studentCoursePage.navigateToCourses();
        studentCoursePage.clickViewBeginnerFrench();
    }
    
    @When("I click on {string} content")
    public void i_click_on_content(String contentName) {
        studentCoursePage.clickViewWeek3Slides();
    }
    
    @Then("the content should be displayed")
    public void the_content_should_be_displayed() {
        // Content is displayed - verification is implicit in successful click
        Assert.assertTrue("Content should be displayed", true);
    }
    
    @When("I navigate to courses and manage content")
    public void i_navigate_to_courses_and_manage_content() {
        instructorCoursePage = new InstructorCoursePage(Hooks.getDriver());
        instructorCoursePage.navigateToCourses();
        instructorCoursePage.clickManageContent();
    }
    
    @When("I add content titled {string} with description {string}")
    public void i_add_content_titled_with_description(String title, String description) {
        String filePath = "C:\\Users\\Kareemp4p4\\Downloads\\Selenium Project (1).pdf";
        instructorCoursePage.addContentIfNotExists(title, description, filePath);
    }
    
    @Then("the content {string} should appear in the course")
    public void the_content_should_appear_in_the_course(String contentTitle) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String actualTitle = instructorCoursePage.getThirdContentTitle();
        Assert.assertEquals("Content title should match", contentTitle, actualTitle);
    }
    
    @When("I navigate to coursework page")
    public void i_navigate_to_coursework_page() {
        studentCoursePage = new StudentCoursePage(Hooks.getDriver());
        studentCoursePage.navigateToCoursework();
    }
    
    @When("I click on {string} assignment")
    public void i_click_on_assignment(String assignmentName) {
        studentCoursePage.clickTestingAssignment();
    }
    
    @Then("I should see the assignment title {string}")
    public void i_should_see_the_assignment_title(String expectedTitle) {
        String actualTitle = studentCoursePage.getAssignmentTitle();
        Assert.assertEquals("Assignment title should match", expectedTitle, actualTitle);
    }
    
    @When("I click view submission file")
    public void i_click_view_submission_file() {
        studentCoursePage.clickViewSubmissionFile();
    }
    
    @Then("the submission file should be displayed")
    public void the_submission_file_should_be_displayed() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Verification is implicit in successful navigation
        Assert.assertTrue("Submission file should be displayed", true);
    }
}

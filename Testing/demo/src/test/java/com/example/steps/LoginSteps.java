package com.example.steps;

import com.example.Pages.DashboardPage;
import com.example.Pages.LoginPage;
import com.example.Pages.StudentCoursePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class LoginSteps {
    
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private StudentCoursePage studentCoursePage;
    
    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage = new LoginPage(Hooks.getDriver());
        loginPage.open();
    }
    
    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        dashboardPage = loginPage.loginValid(username, password);
    }
    
    @When("I click the login button")
    public void i_click_the_login_button() {
        // Login button is already clicked in the loginValid method
                System.out.println("Login");
    }
    
    @Then("I should see the {string} title")
    public void i_should_see_the_title(String expectedTitle) {
        String actualTitle;
        
        if (expectedTitle.equals("Admin Dashboard")) {
            actualTitle = dashboardPage.getAdminDashboardTitle();
        } else if (expectedTitle.equals("Instructor Dashboard")) {
            actualTitle = dashboardPage.getInstructorDashboardTitle();
        } else {
            actualTitle = dashboardPage.getStudentDashboardTitle();
        }
        
        Assert.assertEquals(expectedTitle, actualTitle);
    }

    @Given("I am logged in as admin")
    public void i_am_logged_in_as_admin() {
        loginPage = new LoginPage(Hooks.getDriver());
        dashboardPage = loginPage.open().loginValid("Ahmad", "123456");
    }

    @Given("I am logged in as instructor")
    public void i_am_logged_in_as_instructor() {
        loginPage = new LoginPage(Hooks.getDriver());
        dashboardPage = loginPage.open().loginValid("Elora", "123456");
    }

    @Given("I am logged in as student")
    public void i_am_logged_in_as_student() {
        loginPage = new LoginPage(Hooks.getDriver());
        dashboardPage = loginPage.open().loginValid("Sarah", "123456");
    }
    
    @When("I click the profile menu")
    public void i_click_the_profile_menu() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        studentCoursePage = new StudentCoursePage(Hooks.getDriver());
        studentCoursePage.clickProfileMenu();
    }
    
    @When("I click settings")
    public void i_click_settings() {
        studentCoursePage.clickSettings();
    }
    
    @Then("I should see the profile settings page with title {string}")
    public void i_should_see_the_profile_settings_page_with_title(String expectedTitle) {
        String actualTitle = studentCoursePage.getProfileSettingsTitle();
        Assert.assertEquals(expectedTitle, actualTitle);
    }
}

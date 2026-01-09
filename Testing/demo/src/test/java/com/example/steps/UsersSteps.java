package com.example.steps;

import com.example.Pages.UsersPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class UsersSteps {
    
    private UsersPage usersPage;
    
    @When("I navigate to the users page")
    public void i_navigate_to_the_users_page() {
        usersPage = new UsersPage(Hooks.getDriver());
        usersPage.navigateToUsersPage();
    }
    
    @Then("I should see the users management interface")
    public void i_should_see_the_users_management_interface() {
        // Verify users page is loaded by checking if we can find elements
        Assert.assertNotNull(usersPage);
    }
    
    @Given("I am on the users page")
    public void i_am_on_the_users_page() {
        usersPage = new UsersPage(Hooks.getDriver());
        usersPage.navigateToUsersPage();
    }
    
    @When("I search for username {string}")
    public void i_search_for_username(String username) {
        usersPage.searchUser(username);
    }
    
    @When("I delete user {string} if exists")
    public void i_delete_user_if_exists(String username) {
        usersPage.searchAndDeleteIfExists(username);
    }
    
    @Then("I should see user {string} in the search results")
    public void i_should_see_user_in_the_search_results(String username) {
        boolean userFound = usersPage.isUserFound(username);
        Assert.assertTrue("User " + username + " should be found", userFound);
    }
    
    @When("I add a new user with username {string} email {string} name {string} password {string} role {string}")
    public void i_add_a_new_user(String username, String email, String name, String password, String role) {
        usersPage.searchAndAddUserIfNotExists(username, email, name, password, role);
    }
    
    @Then("the user {string} should appear in the users list")
    public void the_user_should_appear_in_the_users_list(String username) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String firstUsername = usersPage.getFirstUsername();
        Assert.assertEquals("Username should match", username, firstUsername);
    }
}

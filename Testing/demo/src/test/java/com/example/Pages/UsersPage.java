package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class UsersPage extends BasePage {

    // XPath to navigate to Users page from sidebar
    private By usersMenuLink = By.xpath("//*[@id=\"root\"]/div/aside/nav/a[3]");
    
    // XPath to click Add User button
    private By addUserButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[1]/button[1]");
    
    // Search field
    private By searchField = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[1]/div/input");
    
    // Username in table first row
    private By firstUsernameInTable = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/table/tbody/tr/td[1]");
    
    // Delete button for first user
    private By deleteFirstUserButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/table/tbody/tr[1]/td[6]/button[2]");
    
    // Form fields
    private By usernameField = By.xpath("//input[@placeholder='Username']");
    private By emailField = By.xpath("//input[@placeholder='Email']");
    private By nameField = By.xpath("//input[@placeholder='Name']");
    private By passwordField = By.xpath("//input[@placeholder='Password']");
    private By roleDropdown = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[3]/div/form/div[3]/select");
    private By createButton = By.xpath("//button[normalize-space()='Create']");

    public UsersPage(WebDriver driver) {
        super(driver);
    }

    public UsersPage navigateToUsersPage() {
        click(usersMenuLink);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage clickAddUser() {
        click(addUserButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage fillUsername(String username) {
        type(usernameField, username);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage fillEmail(String email) {
        type(emailField, email);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage fillName(String name) {
        type(nameField, name);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage fillPassword(String password) {
        type(passwordField, password);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage selectRole(String role) {
        selectByVisibleText(roleDropdown, role);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage clickCreate() {
        click(createButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public UsersPage searchUser(String username) {
        type(searchField, username);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public boolean isUserFound(String username) {
        try {
            driver.findElement(By.xpath("//td[normalize-space()='" + username + "']"));
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public UsersPage addNewUser(String username, String email, String name, String password, String role) {
        fillUsername(username);
        fillEmail(email);
        fillName(name);
        fillPassword(password);
        selectRole(role);
        clickCreate();
        return this;
    }

    public UsersPage searchAndAddUserIfNotExists(String username, String email, String name, String password, String role) {
        searchUser(username);
        
        if (isUserFound(username)) {
            System.out.println("User '" + username + "' already exists. Skipping creation.");
        } else {
            System.out.println("User '" + username + "' not found. Adding new user.");
            clickAddUser();
            addNewUser(username, email, name, password, role);
        }
        
        return this;
    }

    public UsersPage searchAndDeleteIfExists(String username) {
        searchUser(username);
        
        if (isUserFound(username)) {
            System.out.println("User '" + username + "' found. Deleting user.");
            click(deleteFirstUserButton);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("User '" + username + "' not found. Nothing to delete.");
        }
        
        return this;
    }

    public String getFirstUsername() {
        return text(firstUsernameInTable);
    }

}

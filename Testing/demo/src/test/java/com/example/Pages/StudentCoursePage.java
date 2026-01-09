package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StudentCoursePage extends BasePage {

    // XPath to navigate to Courses from sidebar
    private By coursesMenuLink = By.xpath("//*[@id=\"root\"]/div/aside/nav/a[2]");
    
    // XPath to click View Course button for Beginner French
    private By viewBeginnerFrenchButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/div[8]/div/button");
    
    // XPath for Course Details title
    private By courseDetailsTitle = By.xpath("//*[@id=\"root\"]/div/div/div/div/h1");
    
    // XPath for Beginner French course title
    private By beginnerFrenchTitle = By.xpath("//h3[@class='card-title' and text()='Beginner French']");
    
    // XPath to click View button for Week 3 Slides content
    private By viewWeek3SlidesButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[3]/div[2]/ul/li[3]/button[2]");
    
    // Profile Settings
    private By profileMenuButton = By.xpath("//*[@id=\"root\"]/div/div/header/div[2]/button[3]/span");
    private By settingsButton = By.xpath("//*[@id=\"root\"]/div/div/header/div[2]/div/button[1]");
    private By profileSettingsTitle = By.xpath("//*[@id=\"root\"]/div/div/div/div/h1");
    
    // Coursework and Assignments
    private By courseworkMenuLink = By.xpath("//*[@id=\"root\"]/div/aside/nav/a[3]");
    private By testingAssignmentCard = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/div[3]");
    private By assignmentTitle = By.xpath("//*[@id=\"root\"]/div/div/div/div/header/h1");
    private By viewSubmissionFileButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/section[2]/div[1]/button[1]");

    public StudentCoursePage(WebDriver driver) {
        super(driver);
    }

    public StudentCoursePage navigateToCourses() {
        click(coursesMenuLink);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public StudentCoursePage clickViewBeginnerFrench() {
        scrollToElement(viewBeginnerFrenchButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        click(viewBeginnerFrenchButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public String getCourseDetailsTitle() {
        return text(courseDetailsTitle);
    }

    public String getBeginnerFrenchTitle() {
        scrollToElement(beginnerFrenchTitle);
        return text(beginnerFrenchTitle);
    }

    public StudentCoursePage clickViewWeek3Slides() {
        scrollToElement(viewWeek3SlidesButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        click(viewWeek3SlidesButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public StudentCoursePage clickProfileMenu() {
        click(profileMenuButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public StudentCoursePage clickSettings() {
        click(settingsButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public String getProfileSettingsTitle() {
        return text(profileSettingsTitle);
    }
    
    public StudentCoursePage navigateToCoursework() {
        click(courseworkMenuLink);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public StudentCoursePage clickTestingAssignment() {
        scrollToElement(testingAssignmentCard);
        click(testingAssignmentCard);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public String getAssignmentTitle() {
        return text(assignmentTitle);
    }
    
    public StudentCoursePage clickViewSubmissionFile() {
        scrollToElement(viewSubmissionFileButton);
        click(viewSubmissionFileButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

}

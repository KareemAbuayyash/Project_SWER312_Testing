package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class InstructorCoursePage extends BasePage {

    // XPath to navigate to Courses from sidebar
    private By coursesMenuLink = By.xpath("//*[@id=\"root\"]/div/aside/nav/a[2]");
    
    // XPath to click Manage Content button for first course
    private By manageContentButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/div/div/div/div/div/div/div/table/tbody/tr[1]/td[4]/a/button");
    
    // Form fields for new content
    private By titleField = By.xpath("//*[@id=\"title\"]");
    private By descriptionField = By.xpath("//*[@id=\"description\"]");
    private By selectFileButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/div[2]/form/div[3]/div[1]/div[2]/div[1]/div/span/div[1]/span/button");
    private By fileInput = By.cssSelector("input[type='file']");
    private By uploadButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/div[2]/form/div[4]/div/div/div/div/button");

    public InstructorCoursePage(WebDriver driver) {
        super(driver);
    }

    public InstructorCoursePage navigateToCourses() {
        click(coursesMenuLink);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorCoursePage clickManageContent() {
        click(manageContentButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorCoursePage fillTitle(String title) {
        type(titleField, title);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorCoursePage fillDescription(String description) {
        type(descriptionField, description);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorCoursePage uploadFile(String filePath) {
        driver.findElement(fileInput).sendKeys(filePath);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorCoursePage clickUpload() {
        click(uploadButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorCoursePage addNewContent(String title, String description) {
        fillTitle(title);
        fillDescription(description);
        clickUpload();
        return this;
    }

    public InstructorCoursePage addNewContentWithFile(String title, String description, String filePath) {
        fillTitle(title);
        fillDescription(description);
        uploadFile(filePath);
        clickUpload();
        return this;
    }

    public boolean isContentExists(String contentTitle) {
        try {
            driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div/div[3]/div[2]/div/div/div/ul/li[3]/div/div/h4[text()='" + contentTitle + "']"));
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public String getThirdContentTitle() {
        try {
            return driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div/div[3]/div[2]/div/div/div/ul/li[3]/div/div/h4")).getText();
        } catch (NoSuchElementException e) {
            return "";
        }
    }

    public InstructorCoursePage addContentIfNotExists(String title, String description, String filePath) {
        if (isContentExists(title)) {
            System.out.println("Content '" + title + "' already exists. Skipping creation.");
        } else {
            System.out.println("Content '" + title + "' not found. Adding new content.");
            addNewContentWithFile(title, description, filePath);
        }
        return this;
    }

}

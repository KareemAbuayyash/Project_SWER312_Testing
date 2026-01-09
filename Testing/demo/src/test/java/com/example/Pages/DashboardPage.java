package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    // XPath for Admin Dashboard title
    private By adminDashboardTitle = By.xpath("//*[@id=\"root\"]/div/div/div/div/header/h1");
    
    // XPath for Instructor Dashboard title
    private By instructorDashboardTitle = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[1]/h1");
    
    // XPath for Student Dashboard title
    private By studentDashboardTitle = By.xpath("//*[@id=\"root\"]/div/aside/div/div/span");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getAdminDashboardTitle() {
        return text(adminDashboardTitle);
    }

    public String getInstructorDashboardTitle() {
        return text(instructorDashboardTitle);
    }

    public String getStudentDashboardTitle() {
        return text(studentDashboardTitle);
    }

    public boolean isAdminDashboard() {
        try {
            return getAdminDashboardTitle().equals("Admin Dashboard");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isInstructorDashboard() {
        try {
            return getInstructorDashboardTitle().equals("Instructor Dashboard");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isStudentDashboard() {
        try {
            return getStudentDashboardTitle().equals("Student");
        } catch (Exception e) {
            return false;
        }
    }

}

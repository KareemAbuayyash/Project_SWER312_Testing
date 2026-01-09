package com.example.Base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        // Get browser from system property, default to chrome
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.createDriver(browser);
    }

    // @AfterEach
    // void tearDown() {
    //     if (driver != null) {
    //         driver.quit();
    //     }
    // }
}

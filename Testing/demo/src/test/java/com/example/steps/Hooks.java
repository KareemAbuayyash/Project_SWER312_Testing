package com.example.steps;

import com.example.Base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class Hooks {
    
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    
    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver.set(DriverFactory.createDriver(browser));
    }
    
    @After
    public void tearDown() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
    
    public static WebDriver getDriver() {
        return driver.get();
    }
}

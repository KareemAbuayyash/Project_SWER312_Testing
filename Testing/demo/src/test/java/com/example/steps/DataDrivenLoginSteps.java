package com.example.steps;

import com.example.Pages.DashboardPage;
import com.example.Pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.junit.Assert;

import java.io.FileReader;
import java.io.Reader;
import java.nio.file.Paths;

public class DataDrivenLoginSteps {

    private LoginPage loginPage;

    @When("I try all login combinations from {string}")
    public void i_try_all_login_combinations_from(String fileName) throws Exception {
        // Path to CSV file
        String path = Paths.get("src", "test", "resources", "data", fileName).toString();
        Reader in = new FileReader(path);
        Iterable<CSVRecord> records = CSVFormat.DEFAULT
                .withFirstRecordAsHeader()
                .parse(in);

        loginPage = new LoginPage(Hooks.getDriver());

        for (CSVRecord record : records) {
            String username = record.get("username");
            String password = record.get("password");
            String expectedRole = record.get("expectedRole");

            // Open login page for each user
            DashboardPage dashboard = loginPage.open().loginValid(username, password);

            String actualTitle;
            if ("Admin Dashboard".equals(expectedRole)) {
                actualTitle = dashboard.getAdminDashboardTitle();
            } else if ("Instructor Dashboard".equals(expectedRole)) {
                actualTitle = dashboard.getInstructorDashboardTitle();
            } else {
                actualTitle = dashboard.getStudentDashboardTitle();
            }

            Assert.assertEquals(
                    "Role dashboard title should match for user " + username,
                    expectedRole,
                    actualTitle
            );
            
            System.out.println("✓ User " + username + " logged in successfully as " + expectedRole);
        }
        
        in.close();
    }

    @Then("each login result should match the expected role")
    public void each_login_result_should_match_the_expected_role() {
        // All assertions completed in the loop
        System.out.println("✓ All data-driven login tests passed");
    }
}

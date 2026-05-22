package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverSetup;

public class LoginTest {
    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = DriverSetup.initDriver();  // open browser before each test
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Valid login should go to home page")
    public void validLoginTest() {
        loginPage.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
        // Assert URL changed after login
        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory"),
            "Login failed — inventory page not loaded"
        );
    }

    @Test(description = "Invalid login should show error message")
    public void invalidLoginTest() {
        loginPage.login("wrong_user", "wrong_pass");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(
            error.contains("Username and password do not match"),
            "Error message not displayed for invalid login"
        );
    }

    @AfterMethod
    public void teardown() {
        driver.quit();  // close browser after each test
    }
}
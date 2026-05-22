package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.HomePage;
import pages.LoginPage;
import pages.SearchPage;
import utils.ConfigReader;
import utils.DriverSetup;

public class SearchTest {
    WebDriver driver;
    LoginPage loginPage;
    HomePage homePage;
    SearchPage searchPage;

    @BeforeMethod
    public void setup() {
        driver = DriverSetup.initDriver();
        loginPage = new LoginPage(driver);
        homePage  = new HomePage(driver);
        searchPage = new SearchPage(driver);

        // Login before each test — prerequisite
        loginPage.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
    }

    @Test(description = "All 6 products should be displayed on home page")
    public void verifyProductCountTest() {
        int count = searchPage.getProductCount();
        Assert.assertEquals(count, 6, "Product count mismatch — expected 6");
    }

    @Test(description = "Products should be sorted A to Z by default")
    public void verifyDefaultSortingAtoZTest() {
        boolean isSorted = searchPage.isSortedAtoZ();
        Assert.assertTrue(isSorted, "Products are NOT sorted A to Z by default");
    }

    @Test(description = "Products should sort low to high when selected")
    public void verifySortLowToHighTest() {
        homePage.sortProducts("lohi"); // sort by low to high
        boolean isSorted = searchPage.isSortedLowToHigh();
        Assert.assertTrue(isSorted, "Products are NOT sorted low to high price");
    }

    @Test(description = "Specific product should be present in product list")
    public void verifyProductPresentTest() {
        boolean isPresent = homePage.isProductPresent("Sauce Labs Backpack");
        Assert.assertTrue(isPresent, "Product 'Sauce Labs Backpack' not found on page");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
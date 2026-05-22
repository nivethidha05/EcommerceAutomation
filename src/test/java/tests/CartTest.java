package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverSetup;

public class CartTest {
    WebDriver driver;
    LoginPage loginPage;
    HomePage homePage;
    CartPage cartPage;

    @BeforeMethod
    public void setup() {
        driver = DriverSetup.initDriver();
        loginPage = new LoginPage(driver);
        homePage  = new HomePage(driver);
        cartPage  = new CartPage(driver);

        // Login before each test
        loginPage.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
    }

    @Test(description = "Cart badge should show 1 after adding one product")
    public void addToCartBadgeTest() {
        homePage.addFirstProductToCart();
        int cartCount = homePage.getCartCount();
        Assert.assertEquals(cartCount, 1, "Cart badge count should be 1");
    }

    @Test(description = "Added product should appear in cart page")
    public void verifyProductInCartTest() {
        String productName = "Sauce Labs Backpack";
        homePage.addProductToCartByName(productName);
        homePage.goToCart();

        boolean isPresent = cartPage.isProductInCart(productName);
        Assert.assertTrue(isPresent, productName + " not found in cart");
    }

    @Test(description = "Cart item count should match products added")
    public void verifyCartItemCountTest() {
        // Add 2 products
        homePage.addFirstProductToCart();
        homePage.addProductToCartByName("Sauce Labs Bike Light");
        homePage.goToCart();

        int count = cartPage.getCartItemCount();
        Assert.assertEquals(count, 2, "Cart should have 2 items");
    }

    @Test(description = "Cart should be empty after removing item")
    public void removeFromCartTest() {
        homePage.addFirstProductToCart();
        homePage.goToCart();

        cartPage.removeFirstItem();

        boolean isEmpty = cartPage.isCartEmpty();
        Assert.assertTrue(isEmpty, "Cart should be empty after removal");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
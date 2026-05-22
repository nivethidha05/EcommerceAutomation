package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By cartItems       = By.className("cart_item");
    By cartItemNames   = By.className("inventory_item_name");
    By removeButtons   = By.cssSelector(".cart_item button");
    By checkoutButton  = By.id("checkout");
    By continueShopBtn = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Get count of items in cart page
    public int getCartItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));
        return driver.findElements(cartItems).size();
    }

    // Check if specific product is in cart
    public boolean isProductInCart(String productName) {
        List<WebElement> items = driver.findElements(cartItemNames);
        for (WebElement item : items) {
            if (item.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    // Remove first item from cart
    public void removeFirstItem() {
        List<WebElement> buttons = driver.findElements(removeButtons);
        if (!buttons.isEmpty()) {
            buttons.get(0).click();
        }
    }

    // Click checkout
    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    // Check if cart is empty
    public boolean isCartEmpty() {
        return driver.findElements(cartItems).isEmpty();
    }
}
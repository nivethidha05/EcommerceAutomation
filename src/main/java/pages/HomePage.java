package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By productNames    = By.className("inventory_item_name");
    By sortDropdown    = By.className("product_sort_container");
    By addToCartBtns   = By.cssSelector(".inventory_item button");
    By cartIcon        = By.className("shopping_cart_link");
    By cartBadge       = By.className("shopping_cart_badge");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Get all product names as a list
    public List<WebElement> getProductList() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productNames));
        return driver.findElements(productNames);
    }

    // Check if a specific product exists on the page
    public boolean isProductPresent(String productName) {
        List<WebElement> products = getProductList();
        for (WebElement product : products) {
            if (product.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    // Sort products using dropdown
    public void sortProducts(String sortOption) {
        // sortOption values: "az", "za", "lohi", "hilo"
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByValue(sortOption);
    }

    // Get first product name after sorting
    public String getFirstProductName() {
        List<WebElement> products = getProductList();
        return products.get(0).getText();
    }

    // Add first product to cart
    public void addFirstProductToCart() {
        List<WebElement> buttons = driver.findElements(addToCartBtns);
        buttons.get(0).click();
    }

    // Add product by name to cart
    public void addProductToCartByName(String productName) {
        List<WebElement> products = getProductList();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getText().equalsIgnoreCase(productName)) {
                List<WebElement> buttons = driver.findElements(addToCartBtns);
                buttons.get(i).click();
                return;
            }
        }
    }

    // Get cart count from badge
    public int getCartCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        } catch (Exception e) {
            return 0; // badge not visible means cart is empty
        }
    }

    // Click cart icon to go to cart page
    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class SearchPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By productNames  = By.className("inventory_item_name");
    By productPrices = By.className("inventory_item_price");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Get all product names
    public List<String> getAllProductNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productNames));
        List<WebElement> elements = driver.findElements(productNames);
        List<String> names = new java.util.ArrayList<>();
        for (WebElement e : elements) {
            names.add(e.getText());
        }
        return names;
    }

    // Get all product prices as doubles
    public List<Double> getAllProductPrices() {
        List<WebElement> elements = driver.findElements(productPrices);
        List<Double> prices = new java.util.ArrayList<>();
        for (WebElement e : elements) {
            // Price text is like "$7.99" — remove "$" and parse
            String priceText = e.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    // Verify products are sorted A to Z
    public boolean isSortedAtoZ() {
        List<String> names = getAllProductNames();
        for (int i = 0; i < names.size() - 1; i++) {
            if (names.get(i).compareToIgnoreCase(names.get(i + 1)) > 0) {
                return false; // found out of order
            }
        }
        return true;
    }

    // Verify products are sorted low to high price
    public boolean isSortedLowToHigh() {
        List<Double> prices = getAllProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    // Check total number of products displayed
    public int getProductCount() {
        return driver.findElements(productNames).size();
    }
}
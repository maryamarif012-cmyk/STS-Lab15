
package com.lab12.pages;

import java.util.List;
import java.util.ArrayList;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Product and cart locators
    private By addToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private By removeButton =
            By.id("remove-sauce-labs-backpack");

    private By cartIcon =
            By.className("shopping_cart_link");

    private By cartBadge =
            By.className("shopping_cart_badge");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );
    }

    // Add product to cart
    public void addProductToCart() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        addToCartButton
                )
        );

        button.click();
    }

    // Remove product from cart
    public void removeProductFromCart() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        removeButton
                )
        );

        button.click();
    }

    // Open shopping cart
    public void openCart() {

        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(
                        cartIcon
                )
        );

        cart.click();
    }

    // Get cart count
    public String getCartCount() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        cartBadge
                )
        ).getText();
    }

    // Check whether cart badge is displayed
    public boolean isCartBadgeDisplayed() {

        return !driver.findElements(cartBadge).isEmpty();
    }

    // TC-07: Sort products
    public void sortBy(String value) {

        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("product_sort_container")
                )
        );

        Select sortDropdown = new Select(dropdown);

        sortDropdown.selectByValue(value);
    }

    // Get product prices
    public List<Double> getPrices() {

        List<Double> prices = new ArrayList<>();

        List<WebElement> priceElements =
                driver.findElements(
                        By.className("inventory_item_price")
                );

        for (WebElement element : priceElements) {

            String priceText =
                    element.getText().replace("$", "");

            prices.add(Double.parseDouble(priceText));
        }

        return prices;
    }
}

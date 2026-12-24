
package com.lab12.tests;

import com.lab12.pages.LoginPage;
import com.lab12.pages.InventoryPage;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckoutTest extends BaseTest {

    // TC-05: Successful Checkout
    @Test
    public void testSuccessfulCheckout() {

        System.out.println("Starting TC-05: Successful Checkout");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        String username =
                System.getProperty("app.user", "standard_user");

        loginPage.login(username, "secret_sauce");

        // Create InventoryPage object
        InventoryPage inventoryPage = new InventoryPage(driver);

        // Add backpack to cart
        inventoryPage.addProductToCart();

        // Open shopping cart
        inventoryPage.openCart();

        // Click checkout
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("checkout")
                )
        ).click();

        // Enter customer information
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("first-name")
                )
        ).sendKeys("Maryam");

        driver.findElement(By.id("last-name")).sendKeys("Arif");
        driver.findElement(By.id("postal-code")).sendKeys("44000");

        // Continue checkout
        driver.findElement(By.id("continue")).click();

        // Wait for Finish button to become clickable
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("finish")
                )
        ).click();

        // Wait for confirmation
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='complete-header']")
                )
        ).getText();

        // Verify successful checkout
        assertEquals(
                "Thank you for your order!",
                actualMessage
        );

        System.out.println("TC-05: Successful Checkout PASSED!");
    }
}


package com.lab12.tests;

import com.lab12.pages.LoginPage;
import com.lab12.pages.InventoryPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CartTest extends BaseTest {

    // TC-03: Add product to shopping cart
    @Test
    @Tag("smoke")
    public void testAddProductToCart() {

        System.out.println("Starting TC-03: Add Product to Cart");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        String username =
                System.getProperty("app.user", "standard_user");

        loginPage.login(username, "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.addProductToCart();

        String actualCount = inventoryPage.getCartCount();

        assertEquals("1", actualCount,
                "Product was not added to cart!");

        System.out.println("TC-03: Add Product to Cart PASSED!");
    }

    // TC-04: Remove product from shopping cart
    @Test
    public void testRemoveProductFromCart() {

        System.out.println("Starting TC-04: Remove Product from Cart");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        String username =
                System.getProperty("app.user", "standard_user");

        loginPage.login(username, "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.addProductToCart();

        assertEquals("1", inventoryPage.getCartCount(),
                "Product was not added before removal!");

        inventoryPage.openCart();

        inventoryPage.removeProductFromCart();

        assertFalse(inventoryPage.isCartBadgeDisplayed(),
                "Cart badge should disappear after removing the product!");

        System.out.println("TC-04: Remove Product from Cart PASSED!");
    }
}

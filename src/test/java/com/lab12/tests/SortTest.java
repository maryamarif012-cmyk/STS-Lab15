
package com.lab12.tests;

import com.lab12.pages.LoginPage;
import com.lab12.pages.InventoryPage;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SortTest extends BaseTest {

    // TC-07: Sort products by price (Low to High)
    @Test
    public void testSortProductsLowToHigh() {

        System.out.println("Starting TC-07: Sort Products by Price Low to High");

        // Login to SauceDemo
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        String username =
                System.getProperty("app.user", "standard_user");

        loginPage.login(username, "secret_sauce");

        // Create InventoryPage object
        InventoryPage inventoryPage = new InventoryPage(driver);

        // Select Price (Low to High)
        inventoryPage.sortBy("lohi");

        // Get actual product prices
        List<Double> actualPrices = inventoryPage.getPrices();

        // Create expected sorted price list
        List<Double> expectedPrices = new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        // Verify sorting
        assertEquals(
                expectedPrices,
                actualPrices,
                "Products are not sorted by price from low to high!"
        );

        System.out.println("TC-07: Sort Products by Price Low to High PASSED!");
    }
}

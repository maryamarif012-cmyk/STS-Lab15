
package com.lab12.tests;

import com.lab12.pages.LoginPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    // TC-01: Valid Login
    @Test
    @Tag("smoke")
    public void testValidLogin() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        String username =
                System.getProperty("app.user", "standard_user");

        loginPage.login(username, "secret_sauce");

        String expectedUrl =
                "https://www.saucedemo.com/inventory.html";

        String actualUrl = driver.getCurrentUrl();

        assertEquals(expectedUrl, actualUrl,
                "URL does not match!");

        System.out.println("TC-01: Valid Login Passed!");
    }

    // TC-02: Invalid Login using multiple test data
    @ParameterizedTest
    @CsvSource({
        "wrong_user, secret_sauce",
        "standard_user, wrong_password",
        "'', secret_sauce",
        "standard_user, ''"
    })
    public void testInvalidLogin(String username, String password) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();

        assertTrue(error.contains("Epic sadface"),
                "Expected login error message was not displayed!");

        System.out.println("TC-02: Invalid Login Passed for username: "
                + username);
    }
}

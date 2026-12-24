
package com.lab12.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

public class BaseTest {

    protected WebDriver driver;

    // Open browser before each test
    @BeforeEach
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        if (Boolean.getBoolean("headless")) {
            options.addArguments(
                    "--headless=new",
                    "--window-size=1920,1080"
            );
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    // Close browser after each test
    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}

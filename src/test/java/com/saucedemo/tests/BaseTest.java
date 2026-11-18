package com.saucedemo.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;

public abstract class BaseTest {

    protected static final String STANDARD_USER = "standard_user";
    protected static final String PASSWORD = "secret_sauce";
    protected static final String BACKPACK = "Sauce Labs Backpack";
    protected static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeEach
    void setUp() {
        driver = DriverFactory.createDriver();
        loginPage = new LoginPage(driver).open(DriverFactory.BASE_URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected InventoryPage loginAsStandardUser() {
        return loginPage.login(STANDARD_USER, PASSWORD);
    }
}

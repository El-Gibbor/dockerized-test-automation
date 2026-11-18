package com.saucedemo.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;

@Tag("login")
@DisplayName("Login")
class LoginTest extends BaseTest {

    @Test
    @DisplayName("Valid credentials land on the inventory page")
    void validLoginLandsOnInventory() {
        InventoryPage inventory = loginAsStandardUser();

        assertTrue(inventory.currentUrl().contains("inventory.html"));
        assertEquals("Products", inventory.title());
        assertEquals(6, inventory.itemCount());
    }

    @ParameterizedTest(name = "user=''{0}'' password=''{1}''")
    @DisplayName("Invalid credentials show an error")
    @CsvSource({
            "standard_user, wrong_password, Username and password do not match",
            "unknown_user, secret_sauce, Username and password do not match",
            "'', secret_sauce, Username is required",
            "standard_user, '', Password is required",
            "locked_out_user, secret_sauce, 'Sorry, this user has been locked out'"
    })
    void invalidLoginShowsError(String username, String password, String expectedError) {
        loginPage.login(username, password);

        assertTrue(loginPage.errorMessage().contains(expectedError));
        assertFalse(loginPage.currentUrl().contains("inventory.html"));
    }

    @Test
    @DisplayName("Logout returns the user to the login page")
    void logoutReturnsToLogin() {
        LoginPage page = loginAsStandardUser().logout();

        assertTrue(page.isDisplayed());
        assertFalse(page.currentUrl().contains("inventory.html"));
    }
}

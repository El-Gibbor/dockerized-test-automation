package com.saucedemo.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.saucedemo.pages.CheckoutPage;

@Tag("checkout")
@DisplayName("Checkout")
class CheckoutTest extends BaseTest {

    private CheckoutPage checkout;

    @BeforeEach
    void goToCheckout() {
        checkout = loginAsStandardUser()
                .addToCart(BACKPACK)
                .addToCart(BIKE_LIGHT)
                .openCart()
                .checkout();
    }

    @Test
    @DisplayName("Completing checkout shows the order confirmation")
    void completeCheckout() {
        checkout.fillInformation("Jane", "Doe", "10001").finish();

        assertTrue(checkout.currentUrl().contains("checkout-complete.html"));
        assertEquals("Thank you for your order!", checkout.confirmationMessage());
    }

    @Test
    @DisplayName("Overview subtotal matches the sum of item prices")
    void overviewSubtotalMatchesItemPrices() {
        checkout.fillInformation("Jane", "Doe", "10001");

        assertTrue(checkout.currentUrl().contains("checkout-step-two.html"));
        assertEquals(checkout.itemsTotal(), checkout.subtotal(), 0.001);
    }

    @ParameterizedTest(name = "first=''{0}'' last=''{1}'' zip=''{2}''")
    @DisplayName("Missing information shows an error")
    @CsvSource({
            "'', Doe, 10001, First Name is required",
            "Jane, '', 10001, Last Name is required",
            "Jane, Doe, '', Postal Code is required"
    })
    void missingInformationShowsError(String firstName, String lastName, String postalCode, String expectedError) {
        checkout.fillInformation(firstName, lastName, postalCode);

        assertTrue(checkout.errorMessage().contains(expectedError));
        assertTrue(checkout.currentUrl().contains("checkout-step-one.html"));
    }
}

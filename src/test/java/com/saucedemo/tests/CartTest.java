package com.saucedemo.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;

@Tag("cart")
@DisplayName("Cart")
class CartTest extends BaseTest {

    private InventoryPage inventory;

    @BeforeEach
    void login() {
        inventory = loginAsStandardUser();
    }

    @Test
    @DisplayName("Adding an item updates the cart badge")
    void addSingleItemUpdatesBadge() {
        inventory.addToCart(BACKPACK);

        assertEquals(1, inventory.cartCount());
    }

    @Test
    @DisplayName("Added items appear in the cart")
    void addedItemsAppearInCart() {
        CartPage cart = inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT).openCart();

        assertEquals("Your Cart", cart.title());
        assertEquals(List.of(BACKPACK, BIKE_LIGHT), cart.itemNames());
    }

    @Test
    @DisplayName("Removing an item from the inventory page updates the badge")
    void removeItemFromInventory() {
        inventory.addToCart(BACKPACK).addToCart(BIKE_LIGHT).removeFromCart(BACKPACK);

        assertEquals(1, inventory.cartCount());
    }

    @Test
    @DisplayName("Removing an item from the cart page empties the cart")
    void removeItemFromCartPage() {
        CartPage cart = inventory.addToCart(BACKPACK).openCart().remove(BACKPACK);

        assertTrue(cart.itemNames().isEmpty());
        assertEquals(0, inventory.cartCount());
    }

    @Test
    @DisplayName("Cart keeps its items after continuing to shop")
    void cartPersistsAfterContinueShopping() {
        InventoryPage page = inventory.addToCart(BACKPACK).openCart().continueShopping();

        assertEquals("Products", page.title());
        assertEquals(1, page.cartCount());
    }
}

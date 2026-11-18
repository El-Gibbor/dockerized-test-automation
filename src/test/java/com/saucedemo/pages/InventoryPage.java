package com.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By ITEMS = By.className("inventory_item");
    private static final By CART_BADGE = By.className("shopping_cart_badge");
    private static final By CART_LINK = By.className("shopping_cart_link");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return textOf(TITLE);
    }

    public int itemCount() {
        return findAll(ITEMS).size();
    }

    public InventoryPage addToCart(String itemName) {
        click(By.id("add-to-cart-" + slug(itemName)));
        return this;
    }

    public InventoryPage removeFromCart(String itemName) {
        click(By.id("remove-" + slug(itemName)));
        return this;
    }

    public int cartCount() {
        List<WebElement> badges = findAll(CART_BADGE);
        return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText());
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(MENU_BUTTON);
        click(LOGOUT_LINK);
        return new LoginPage(driver);
    }
}

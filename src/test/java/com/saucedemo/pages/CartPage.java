package com.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By ITEM_NAMES = By.className("inventory_item_name");
    private static final By CHECKOUT_BUTTON = By.id("checkout");
    private static final By CONTINUE_SHOPPING = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return textOf(TITLE);
    }

    public List<String> itemNames() {
        return findAll(ITEM_NAMES).stream().map(WebElement::getText).toList();
    }

    public CartPage remove(String itemName) {
        click(By.id("remove-" + slug(itemName)));
        return this;
    }

    public InventoryPage continueShopping() {
        click(CONTINUE_SHOPPING);
        return new InventoryPage(driver);
    }

    public CheckoutPage checkout() {
        click(CHECKOUT_BUTTON);
        return new CheckoutPage(driver);
    }
}

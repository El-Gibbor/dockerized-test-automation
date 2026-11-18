package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE_BUTTON = By.id("continue");
    private static final By FINISH_BUTTON = By.id("finish");
    private static final By ERROR = By.cssSelector("[data-test='error']");
    private static final By ITEM_PRICES = By.className("inventory_item_price");
    private static final By SUBTOTAL = By.className("summary_subtotal_label");
    private static final By COMPLETE_HEADER = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillInformation(String firstName, String lastName, String postalCode) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(POSTAL_CODE, postalCode);
        click(CONTINUE_BUTTON);
        return this;
    }

    public String errorMessage() {
        return textOf(ERROR);
    }

    public double itemsTotal() {
        return findAll(ITEM_PRICES).stream()
                .mapToDouble(price -> Double.parseDouble(price.getText().replace("$", "")))
                .sum();
    }

    public double subtotal() {
        return Double.parseDouble(textOf(SUBTOTAL).split("\\$")[1]);
    }

    public CheckoutPage finish() {
        click(FINISH_BUTTON);
        return this;
    }

    public String confirmationMessage() {
        return textOf(COMPLETE_HEADER);
    }
}

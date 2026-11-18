package com.saucedemo.config;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    public static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "https://www.saucedemo.com/");
    private static final boolean HEADLESS = Boolean.parseBoolean(System.getenv().getOrDefault("HEADLESS", "true"));

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        if (HEADLESS) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080", "--incognito");
        // Stops Chrome's password breach popup from blocking the page after login
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));
        return new ChromeDriver(options);
    }
}

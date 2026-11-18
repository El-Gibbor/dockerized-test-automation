package com.saucedemo.config;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    public static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "https://www.saucedemo.com/");
    private static final boolean HEADLESS = Boolean.parseBoolean(System.getenv().getOrDefault("HEADLESS", "true"));
    public static final int WAIT_SECONDS = Integer.parseInt(System.getenv().getOrDefault("WAIT_SECONDS", "15"));
    private static final String CHROME_BINARY = System.getenv("CHROME_BINARY");

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        if (CHROME_BINARY != null && !CHROME_BINARY.isBlank()) {
            options.setBinary(CHROME_BINARY);
        }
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

package com.myntra.utils;

import com.myntra.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * Thread-safe WebDriver factory using Firefox/GeckoDriver.
 * Call {@link #getDriver()} to obtain (or lazily create) a driver instance.
 * Call {@link #quitDriver()} in the test tear-down to dispose of it.
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver getDriver() {
        if (driverHolder.get() == null) {
            WebDriverManager.firefoxdriver().setup();

            FirefoxOptions options = new FirefoxOptions();
            options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
            // Uncomment the next line to run headless (no visible window):
            // options.addArguments("--headless");

            WebDriver driver = new FirefoxDriver(options);
            driver.manage().window().maximize();
            // Use only explicit waits (WebDriverWait) — mixing implicit + explicit waits
            // causes unreliable behaviour in GeckoDriver.
            driverHolder.set(driver);
        }
        return driverHolder.get();
    }

    public static void quitDriver() {
        WebDriver driver = driverHolder.get();
        if (driver != null) {
            driver.quit();
            driverHolder.remove();
        }
    }
}

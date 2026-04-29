package com.myntra.pages;

import com.myntra.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the Login page (/login).
 *
 * Selectors confirmed against the live site:
 *   - Email input  : placeholder="Email Address"
 *   - Password input: placeholder="Password"
 *   - Login button : text content = "LOGIN"
 */
public class LoginPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    private final By emailInput    = By.xpath("//input[@placeholder='Email Address']");
    private final By passwordInput = By.xpath("//input[@placeholder='Password']");
    private final By loginButton   = By.xpath("//button[normalize-space()='LOGIN']");
    private final By loginHeading  = By.xpath("//h1[normalize-space()='Login']");

    // ── Constructor ──────────────────────────────────────────────────────────
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ── Assertions ────────────────────────────────────────────────────────────

    public boolean isLoginPageDisplayed() {
        return isElementPresent(loginHeading);
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Fills in credentials and clicks LOGIN.
     * Waits for the redirect away from /login before returning.
     */
    public HomePage login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
        // After successful login the app redirects to the home page
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        wait.until(ExpectedConditions.urlToBe(Config.BASE_URL + "/"));
        return new HomePage(driver);
    }
}

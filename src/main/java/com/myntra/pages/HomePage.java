package com.myntra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the Myntra home page (http://BASE_URL/).
 */
public class HomePage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    // Profile button: SVG icon + <span>Profile</span> (no <img> tag)
    private final By profileButton =
            By.xpath("//button[.//span[normalize-space()='Profile']]");

    // When not logged in, clicking Profile shows a dropdown with this link
    private final By loginSignUpLink =
            By.xpath("//a[@href='/login']");

    private final By searchBox =
            By.xpath("//input[@placeholder='Search for products, brands and more']");

    // ── Constructor ──────────────────────────────────────────────────────────
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Clicks the PROFILE button in the top navigation bar.
     * When the user is not logged in, clicking Profile opens a dropdown
     * containing a "LOGIN / SIGNUP" link — this method clicks that link
     * and waits for the /login page to load.
     */
    public LoginPage clickProfile() {
        click(profileButton);
        // Wait for the dropdown's "LOGIN / SIGNUP" link to become clickable
        wait.until(ExpectedConditions.elementToBeClickable(loginSignUpLink));
        click(loginSignUpLink);
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

    /**
     * Types the search term in the global search box and submits with ENTER.
     * Waits until the URL reflects the search query before returning.
     */
    public SearchResultsPage searchProduct(String searchTerm) {
        WebElement searchInput = waitForClickable(searchBox);
        searchInput.clear();
        searchInput.sendKeys(searchTerm);
        searchInput.sendKeys(Keys.RETURN);
        wait.until(ExpectedConditions.urlContains("/products"));
        return new SearchResultsPage(driver);
    }
}

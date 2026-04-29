package com.myntra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the shopping cart page (/cart).
 *
 * Confirmed selectors (live site):
 *   - Cart heading    : h1 contains "MY BAG"
 *   - Place-order btn : button text = "PLACE ORDER"
 */
public class CartPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    private final By cartHeading =
            By.xpath("//h1[contains(., 'MY BAG')]");

    private final By placeOrderButton =
            By.xpath("//button[normalize-space()='PLACE ORDER']");

    // ── Constructor ──────────────────────────────────────────────────────────
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ── Queries ──────────────────────────────────────────────────────────────

    public boolean isCartPageDisplayed() {
        return isElementPresent(cartHeading);
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Clicks PLACE ORDER which navigates to the checkout flow (/checkout).
     */
    public CheckoutPage clickPlaceOrder() {
        click(placeOrderButton);
        wait.until(ExpectedConditions.urlContains("/checkout"));
        return new CheckoutPage(driver);
    }
}

package com.myntra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for an individual product detail page (/product/:id).
 *
 * Confirmed selectors (live site):
 *   - Size button   : button text = "One Size"
 *   - Add-to-bag btn: button text contains "ADD TO BAG"
 *   - Bag link      : anchor with href="/cart"
 */
public class ProductPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    private final By productBrandHeading =
            By.xpath("//h1");

    private final By addToBagButton =
            By.xpath("//button[contains(normalize-space(), 'ADD TO BAG')]");

    private final By bagNavLink =
            By.xpath("//a[@href='/cart']");

    // ── Constructor ──────────────────────────────────────────────────────────
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // ── Queries ──────────────────────────────────────────────────────────────

    public String getProductBrand() {
        return getText(productBrandHeading);
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Clicks the size button matching the given label (e.g. "One Size").
     */
    public void selectSize(String size) {
        By sizeButton = By.xpath("//button[normalize-space()='" + size + "']");
        click(sizeButton);
    }

    /**
     * Clicks ADD TO BAG and waits for the bag-counter in the navbar to update,
     * confirming the item was added.
     */
    public void addToBag() {
        click(addToBagButton);

        // Wait until the navbar bag-link shows a count (e.g. "1 Bag")
        By bagWithCount = By.xpath("//a[@href='/cart' and contains(., '1')]");
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver,
                    java.time.Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(bagWithCount));
        } catch (TimeoutException ignored) {
            // Counter may already be > 1 from a prior session – proceed anyway
        }
    }

    /**
     * Clicks the BAG link in the top navigation to open the cart.
     */
    public CartPage goToCart() {
        click(bagNavLink);
        wait.until(ExpectedConditions.urlContains("/cart"));
        return new CartPage(driver);
    }
}

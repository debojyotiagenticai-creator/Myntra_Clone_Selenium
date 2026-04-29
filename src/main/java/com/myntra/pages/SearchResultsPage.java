package com.myntra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the product search-results page (/products?search=...).
 */
public class SearchResultsPage extends BasePage {

    // ── Constructor ──────────────────────────────────────────────────────────
    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    // ── Actions ──────────────────────────────────────────────────────────────

    /**
     * Finds the product card that matches the given brand and product name
     * and clicks its link.  Both the brand name and the product name must
     * appear somewhere within the anchor element's text content.
     *
     * @param brandName   e.g. "Diesel"
     * @param productName e.g. "Multi-Dial Fashion Watch"
     */
    public ProductPage clickProduct(String brandName, String productName) {
        By productLink = By.xpath(
            "//a[contains(., '" + brandName + "') and contains(., '" + productName + "')]"
        );
        wait.until(ExpectedConditions.presenceOfElementLocated(productLink));
        click(productLink);
        wait.until(ExpectedConditions.urlContains("/product/"));
        return new ProductPage(driver);
    }
}

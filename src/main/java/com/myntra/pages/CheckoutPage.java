package com.myntra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the three-step checkout flow (all on /checkout).
 *
 * ┌─────────────────────────────────────────────────────────────────┐
 * │  Step 1 – Delivery Address  →  "CONTINUE TO PAYMENT"           │
 * │  Step 2 – Payment Method    →  COD selected, "REVIEW ORDER"    │
 * │  Step 3 – Order Summary     →  "PAY ₹XXXX"                    │
 * └─────────────────────────────────────────────────────────────────┘
 *
 * Confirmed selectors (live site via browser inspection):
 *   - Address fields : placeholder attributes
 *   - COD option     : first radio input (Cash on Delivery is option 1)
 *   - Pay button     : starts with "PAY ₹"
 *   - Success heading: contains "Order Placed Successfully"
 */
public class CheckoutPage extends BasePage {

    // ── Step 1 – Address ─────────────────────────────────────────────────────
    private final By fullNameInput =
            By.xpath("//input[@placeholder='Full Name']");

    private final By phoneInput =
            By.xpath("//input[@placeholder='Phone Number']");

    private final By addressField =
            By.xpath("//*[@placeholder='Address (Street, Locality)']");  // textarea or input

    private final By cityInput =
            By.xpath("//input[@placeholder='City']");

    private final By stateInput =
            By.xpath("//input[@placeholder='State']");

    private final By pincodeInput =
            By.xpath("//input[@placeholder='Pincode']");

    private final By continueToPaymentBtn =
            By.xpath("//button[normalize-space()='CONTINUE TO PAYMENT']");

    // ── Step 2 – Payment ─────────────────────────────────────────────────────
    // Cash on Delivery is always the first radio option
    private final By codRadioButton =
            By.xpath("(//input[@type='radio'])[1]");

    private final By reviewOrderBtn =
            By.xpath("//button[normalize-space()='REVIEW ORDER']");

    // ── Step 3 – Confirm ─────────────────────────────────────────────────────
    private final By payButton =
            By.xpath("//button[starts-with(normalize-space(), 'PAY ₹')]");

    // ── Order Success ─────────────────────────────────────────────────────────
    private final By orderSuccessHeading =
            By.xpath("//h1[contains(normalize-space(), 'Order Placed Successfully')]");

    // ── Constructor ──────────────────────────────────────────────────────────
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ── Step 1 ────────────────────────────────────────────────────────────────

    /**
     * Fills all delivery-address fields.
     * Pre-filled values (Full Name / Phone) are cleared first.
     */
    public void fillDeliveryAddress(String name, String phone,
                                    String address, String city,
                                    String state, String pincode) {
        type(fullNameInput, name);
        type(phoneInput, phone);
        type(addressField, address);
        type(cityInput, city);
        type(stateInput, state);
        type(pincodeInput, pincode);
    }

    /** Submits the address step and waits for the Payment step to appear. */
    public void continueToPayment() {
        click(continueToPaymentBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(reviewOrderBtn));
    }

    // ── Step 2 ────────────────────────────────────────────────────────────────

    /**
     * Selects Cash on Delivery if it is not already selected.
     * (COD is the default selection on page load.)
     */
    public void selectCashOnDelivery() {
        WebElement cod = waitForVisible(codRadioButton);
        if (!cod.isSelected()) {
            cod.click();
        }
    }

    /** Clicks REVIEW ORDER and waits for the Confirm step to appear. */
    public void reviewOrder() {
        click(reviewOrderBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(payButton));
    }

    // ── Step 3 ────────────────────────────────────────────────────────────────

    /** Clicks the PAY button and waits for the order-success confirmation. */
    public void placeOrder() {
        click(payButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessHeading));
    }

    // ── Assertions ────────────────────────────────────────────────────────────

    public boolean isOrderPlacedSuccessfully() {
        return isElementPresent(orderSuccessHeading);
    }

    public String getOrderSuccessMessage() {
        return getText(orderSuccessHeading);
    }
}

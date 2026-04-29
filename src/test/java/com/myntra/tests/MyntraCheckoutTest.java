package com.myntra.tests;

import com.myntra.config.Config;
import com.myntra.pages.*;
import com.myntra.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * End-to-end TestNG test for the Myntra Clone application.
 *
 * <pre>
 * Flow:
 *   1. Open home page
 *   2. Click PROFILE → navigates to login page
 *   3. Login as user@myntra.com / user123
 *   4. Search for "Diesel" in the search bar
 *   5. Click "Diesel – Multi-Dial Fashion Watch" in results
 *   6. Select size "One Size"
 *   7. Click ADD TO BAG
 *   8. Navigate to Cart (BAG link in nav)
 *   9. Click PLACE ORDER → checkout page
 *  10. Fill delivery address
 *  11. Continue to Payment → Cash on Delivery (already selected)
 *  12. Click REVIEW ORDER → order summary
 *  13. Click PAY → "Order Placed Successfully!"
 * </pre>
 */
public class MyntraCheckoutTest {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get(Config.BASE_URL);
        // Wait for the React app to finish mounting – the Profile button in
        // the navbar is our indicator that the SPA has fully rendered.
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//button[.//span[normalize-space()='Profile']]")));
    }

    @Test(description = "Login, add Diesel Multi-Dial Fashion Watch to cart, and checkout with COD")
    public void testCheckoutWithCOD() {

        // ── Step 1 & 2: Click Profile and verify login page ──────────────────
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.clickProfile();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed after clicking Profile");

        // ── Step 3: Login ─────────────────────────────────────────────────────
        homePage = loginPage.login(Config.USER_EMAIL, Config.USER_PASSWORD);

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/")
                        || driver.getCurrentUrl().equals(Config.BASE_URL + "/"),
                "After login the browser should be on the home page");

        // ── Step 4: Search for the product ───────────────────────────────────
        SearchResultsPage searchResultsPage =
                homePage.searchProduct(Config.PRODUCT_SEARCH_TERM);

        // ── Step 5: Click the specific product ───────────────────────────────
        ProductPage productPage =
                searchResultsPage.clickProduct(Config.PRODUCT_BRAND, Config.PRODUCT_NAME);

        Assert.assertEquals(productPage.getProductBrand(), Config.PRODUCT_BRAND,
                "Product brand on detail page should be 'Diesel'");

        // ── Step 6 & 7: Select size and add to bag ───────────────────────────
        productPage.selectSize(Config.PRODUCT_SIZE);
        productPage.addToBag();

        // ── Step 8: Go to cart ───────────────────────────────────────────────
        CartPage cartPage = productPage.goToCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(),
                "Shopping cart page should be displayed");

        // ── Step 9: Proceed to checkout ──────────────────────────────────────
        CheckoutPage checkoutPage = cartPage.clickPlaceOrder();

        // ── Step 10: Fill delivery address ───────────────────────────────────
        checkoutPage.fillDeliveryAddress(
                Config.DELIVERY_NAME,
                Config.DELIVERY_PHONE,
                Config.DELIVERY_ADDRESS,
                Config.DELIVERY_CITY,
                Config.DELIVERY_STATE,
                Config.DELIVERY_PINCODE
        );
        checkoutPage.continueToPayment();

        // ── Step 11: Select Cash on Delivery ─────────────────────────────────
        checkoutPage.selectCashOnDelivery();

        // ── Step 12: Review order ─────────────────────────────────────────────
        checkoutPage.reviewOrder();

        // ── Step 13: Place order and assert success ───────────────────────────
        checkoutPage.placeOrder();

        Assert.assertTrue(checkoutPage.isOrderPlacedSuccessfully(),
                "Order confirmation heading should appear");
        Assert.assertTrue(
                checkoutPage.getOrderSuccessMessage().contains("Order Placed Successfully"),
                "Success message should contain 'Order Placed Successfully'");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

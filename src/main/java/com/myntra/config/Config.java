package com.myntra.config;

/**
 * Central configuration for test URLs, credentials, and test data.
 * Modify these values to run against a different environment.
 */
public class Config {

    // ── Application ─────────────────────────────────────────────────────────
    public static final String BASE_URL            = "http://20.41.235.188";

    // ── Credentials ─────────────────────────────────────────────────────────
    public static final String USER_EMAIL          = "user@myntra.com";
    public static final String USER_PASSWORD       = "user123";

    // ── Product to purchase ──────────────────────────────────────────────────
    public static final String PRODUCT_SEARCH_TERM = "Diesel";
    public static final String PRODUCT_BRAND       = "Diesel";
    public static final String PRODUCT_NAME        = "Multi-Dial Fashion Watch";
    public static final String PRODUCT_SIZE        = "One Size";

    // ── Delivery address ────────────────────────────────────────────────────
    public static final String DELIVERY_NAME       = "Automation User";
    public static final String DELIVERY_PHONE      = "9876543210";
    public static final String DELIVERY_ADDRESS    = "123, Test Street, Test Locality";
    public static final String DELIVERY_CITY       = "Mumbai";
    public static final String DELIVERY_STATE      = "Maharashtra";
    public static final String DELIVERY_PINCODE    = "400001";

    // ── Timeouts (seconds) ──────────────────────────────────────────────────
    public static final int IMPLICIT_WAIT    = 10;
    public static final int EXPLICIT_WAIT    = 20;
    public static final int PAGE_LOAD_TIMEOUT = 30;
}

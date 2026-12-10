package com.zigwheels.factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * Thread-safe WebDriver lifecycle manager using ThreadLocal for parallel TestNG execution.
 */
public final class DriverFactory {

    private static final Logger LOGGER = LogManager.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<String> BROWSER_THREAD_LOCAL = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void initDriver(String browser, boolean headless) {
        if (DRIVER_THREAD_LOCAL.get() != null) {
            quitDriver();
        }
        WebDriver driver = WebDriverFactory.createDriver(browser, headless);
        DRIVER_THREAD_LOCAL.set(driver);
        BROWSER_THREAD_LOCAL.set(browser);
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized for the current thread.");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER_THREAD_LOCAL.get() != null;
    }

    public static String getBrowserName() {
        String browser = BROWSER_THREAD_LOCAL.get();
        return browser != null ? browser : "chrome";
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver != null) {
            try {
                driver.quit();
                LOGGER.info("WebDriver session closed cleanly.");
            } catch (Exception e) {
                LOGGER.warn("Error while quitting WebDriver: {}", e.getMessage());
            } finally {
                DRIVER_THREAD_LOCAL.remove();
                BROWSER_THREAD_LOCAL.remove();
            }
        }
    }
}

package com.zigwheels.base;

import com.zigwheels.config.ConfigurationReader;
import com.zigwheels.factory.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * Base Test class managing per-test WebDriver setup and teardown for independent execution.
 */
public abstract class BaseTest {

    protected final Logger logger = LogManager.getLogger(getClass());

    @Parameters({"browser", "headless"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("") String browserParam, @Optional("") String headlessParam) {
        String browser = (browserParam != null && !browserParam.isBlank())
                ? browserParam
                : ConfigurationReader.getOrDefault("browser", "chrome");

        boolean headless = (headlessParam != null && !headlessParam.isBlank())
                ? Boolean.parseBoolean(headlessParam)
                : ConfigurationReader.getBoolean("headless", true);

        DriverFactory.initDriver(browser, headless);

        String baseUrl = ConfigurationReader.getOrDefault("baseUrl", "https://www.zigwheels.com/");
        logger.info("Navigating to baseUrl={} on browser={} (headless={})", baseUrl, browser, headless);
        getDriver().get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }
}

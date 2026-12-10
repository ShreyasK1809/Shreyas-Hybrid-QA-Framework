package com.zigwheels.factory;

import com.zigwheels.config.ConfigurationReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import java.io.File;
import java.time.Duration;

/**
 * Factory responsible for creating browser-specific WebDriver instances
 * for Google Chrome, Mozilla Firefox, and Microsoft Edge.
 */
public final class WebDriverFactory {

    private static final Logger LOGGER = LogManager.getLogger(WebDriverFactory.class);

    private WebDriverFactory() {
    }

    public static WebDriver createDriver(String browserName, boolean headless) {
        String browser = (browserName == null || browserName.isBlank())
                ? ConfigurationReader.getOrDefault("browser", "chrome")
                : browserName.trim();
        boolean acceptInsecureCerts = ConfigurationReader.getBoolean("acceptInsecureCerts", false);

        LOGGER.info("Initializing WebDriver -> browser={}, headless={}, acceptInsecureCerts={}",
                browser, headless, acceptInsecureCerts);

        WebDriver driver = switch (browser.toLowerCase()) {
            case "chrome", "chromium" -> createChromeDriver(headless, acceptInsecureCerts);
            case "firefox" -> createFirefoxDriver(headless, acceptInsecureCerts);
            case "edge" -> createEdgeDriver(headless, acceptInsecureCerts);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: '" + browser + "'. Supported values: chrome, firefox, edge.");
        };

        int pageLoadTimeout = ConfigurationReader.getInt("pageLoadTimeoutSeconds", 45);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO); // Explicit waits only
        if (!headless) {
            driver.manage().window().maximize();
        }
        return driver;
    }

    private static WebDriver createChromeDriver(boolean headless, boolean acceptInsecureCerts) {
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(acceptInsecureCerts);
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("user-agent=Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");

        if (acceptInsecureCerts) {
            options.addArguments("--ignore-certificate-errors");
        }
        if (headless) {
            options.addArguments("--headless=new");
        }

        // Support local system Chrome/Chromium binary if present on Linux CI/sandbox
        File systemChrome = new File("/usr/bin/google-chrome");
        if (systemChrome.exists() && systemChrome.canExecute()) {
            options.setBinary(systemChrome);
        }

        // Prefer local system chromedriver if installed to avoid version mismatch
        File systemDriver = new File("/usr/bin/chromedriver");
        if (systemDriver.exists() && systemDriver.canExecute()) {
            ChromeDriverService service = new ChromeDriverService.Builder()
                    .usingDriverExecutable(systemDriver)
                    .usingAnyFreePort()
                    .build();
            return new ChromeDriver(service, options);
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless, boolean acceptInsecureCerts) {
        FirefoxOptions options = new FirefoxOptions();
        options.setAcceptInsecureCerts(acceptInsecureCerts);
        FirefoxProfile profile = new FirefoxProfile();
        profile.setPreference("dom.webnotifications.enabled", false);
        profile.setPreference("dom.push.enabled", false);
        options.setProfile(profile);
        options.addArguments("--width=1920", "--height=1080");
        if (headless) {
            options.addArguments("-headless");
        }
        return new FirefoxDriver(options);
    }

    private static WebDriver createEdgeDriver(boolean headless, boolean acceptInsecureCerts) {
        EdgeOptions options = new EdgeOptions();
        options.setAcceptInsecureCerts(acceptInsecureCerts);
        options.addArguments("--disable-notifications");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        if (acceptInsecureCerts) {
            options.addArguments("--ignore-certificate-errors");
        }
        if (headless) {
            options.addArguments("--headless=new");
        }
        return new EdgeDriver(options);
    }
}

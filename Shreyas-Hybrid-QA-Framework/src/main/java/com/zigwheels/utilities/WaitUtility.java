package com.zigwheels.utilities;

import com.zigwheels.config.ConfigurationReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Reusable explicit wait helper built on WebDriverWait (zero Thread.sleep usage).
 */
public class WaitUtility {

    private final WebDriver driver;
    private final int defaultTimeoutSeconds;

    public WaitUtility(WebDriver driver) {
        this.driver = driver;
        this.defaultTimeoutSeconds = ConfigurationReader.getInt("explicitWaitSeconds", 15);
    }

    private WebDriverWait getWait(int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement waitForVisible(By locator) {
        return waitForVisible(locator, defaultTimeoutSeconds);
    }

    public WebElement waitForVisible(By locator, int timeoutSeconds) {
        return getWait(timeoutSeconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return waitForClickable(locator, defaultTimeoutSeconds);
    }

    public WebElement waitForClickable(By locator, int timeoutSeconds) {
        return getWait(timeoutSeconds).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForPresence(By locator) {
        return getWait(defaultTimeoutSeconds).until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public List<WebElement> waitForAllVisible(By locator) {
        return getWait(defaultTimeoutSeconds).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public boolean waitForUrlContains(String fraction) {
        return waitForUrlContains(fraction, defaultTimeoutSeconds);
    }

    public boolean waitForUrlContains(String fraction, int timeoutSeconds) {
        try {
            return getWait(timeoutSeconds).until(ExpectedConditions.urlContains(fraction));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean waitForTitleContains(String titleFragment) {
        try {
            return getWait(defaultTimeoutSeconds).until(ExpectedConditions.titleContains(titleFragment));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean waitForInvisibility(By locator, int timeoutSeconds) {
        try {
            return getWait(timeoutSeconds).until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForPageLoadComplete() {
        getWait(defaultTimeoutSeconds).until(webDriver ->
                "complete".equals(((JavascriptExecutor) webDriver).executeScript("return document.readyState")));
    }

    public boolean isElementVisible(By locator, int timeoutSeconds) {
        try {
            waitForVisible(locator, timeoutSeconds);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}

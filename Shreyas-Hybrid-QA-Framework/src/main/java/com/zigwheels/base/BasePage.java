package com.zigwheels.base;

import com.zigwheels.utilities.JavaScriptUtility;
import com.zigwheels.utilities.WaitUtility;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base Page Object providing reusable, resilient browser interaction methods.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtility wait;
    protected final JavaScriptUtility js;
    protected final Logger logger = LogManager.getLogger(getClass());

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtility(driver);
        this.js = new JavaScriptUtility(driver);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void waitForPageReady() {
        wait.waitForPageLoadComplete();
    }

    protected void click(By locator) {
        WebElement element = wait.waitForClickable(locator);
        try {
            js.scrollIntoView(element);
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            logger.warn("Standard click intercepted/stale for {}, falling back to JS click", locator);
            WebElement fresh = wait.waitForPresence(locator);
            js.clickElement(fresh);
        }
    }

    protected WebElement findFirstVisibleElement(By locator, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    for (WebElement el : d.findElements(locator)) {
                        try {
                            if (el.isDisplayed()) {
                                return el;
                            }
                        } catch (StaleElementReferenceException ignored) {
                            // Continue scanning remaining matches
                        }
                    }
                    return null;
                });
    }

    protected boolean isAnyDisplayed(By locator, int timeoutSeconds) {
        try {
            return findFirstVisibleElement(locator, timeoutSeconds) != null;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void clickFirstVisible(By locator) {
        WebElement element = findFirstVisibleElement(locator, 15);
        try {
            js.scrollIntoView(element);
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            logger.warn("Standard click intercepted/stale for visible {}, falling back to JS click", locator);
            WebElement fresh = findFirstVisibleElement(locator, 10);
            js.clickElement(fresh);
        }
    }

    protected void typeIntoFirstVisible(By locator, String text) {
        WebElement element = findFirstVisibleElement(locator, 15);
        js.scrollIntoView(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            js.clickElement(element);
        }
        element.clear();
        element.sendKeys(text);
    }

    protected void type(By locator, String text) {
        WebElement element = wait.waitForVisible(locator);
        js.scrollIntoView(element);
        element.click();
        element.clear();
        element.sendKeys(text);
    }

    protected void pressEnter(By locator) {
        WebElement element = findFirstVisibleElement(locator, 10);
        element.sendKeys(Keys.ENTER);
    }

    protected void hover(By locator) {
        WebElement element = wait.waitForVisible(locator);
        new Actions(driver).moveToElement(element).perform();
    }

    protected String getText(By locator) {
        return findFirstVisibleElement(locator, 15).getText().trim();
    }

    protected boolean isDisplayed(By locator, int timeoutSeconds) {
        return wait.isElementVisible(locator, timeoutSeconds);
    }

    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    protected void dismissOverlayIfPresent(By closeButtonLocator, int timeoutSeconds) {
        if (isAnyDisplayed(closeButtonLocator, timeoutSeconds)) {
            try {
                clickFirstVisible(closeButtonLocator);
                logger.info("Dismissed overlay using locator {}", closeButtonLocator);
            } catch (Exception e) {
                logger.debug("Overlay close skipped: {}", e.getMessage());
            }
        }
    }
}

package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for ZigWheels Login/Register OAuth Modal (non-destructive verification only).
 */
public class LoginModalPage extends BasePage {

    private final By modalContainer = By.cssSelector("#myModal, .modal.in, .modal.show, [role='dialog'], [class*='modal' i][style*='block'], [class*='backdrop' i], [class*='overlay' i]");
    private final By modalHeading = By.xpath("//*[self::div or self::h2 or self::h3 or self::h4 or self::span or self::p][contains(normalize-space(),'Login/Register') or contains(normalize-space(),'Login to') or normalize-space()='Login']");
    private final By googleButton = By.xpath("//*[self::div or self::span or self::button or self::a][contains(normalize-space(),'Google')]");
    private final By facebookButton = By.xpath("//*[self::div or self::span or self::button or self::a][contains(normalize-space(),'Facebook')]");
    private final By appleButton = By.xpath("//*[self::div or self::span or self::button or self::a][contains(normalize-space(),'Apple')]");
    private final By closeButton = By.cssSelector("#report_submit_close_login, .zw-cmn-close, button[aria-label='Close'], span.close, [class*='close' i]");

    public LoginModalPage(WebDriver driver) {
        super(driver);
    }

    public boolean isModalVisible() {
        if (isAnyDisplayed(modalHeading, 6) || isAnyDisplayed(googleButton, 4)) {
            return true;
        }
        // Check if login modal rendered inside an iframe
        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
        for (WebElement frame : iframes) {
            try {
                if (frame.isDisplayed()) {
                    driver.switchTo().frame(frame);
                    boolean found = isAnyDisplayed(modalHeading, 2) || isAnyDisplayed(googleButton, 2);
                    driver.switchTo().defaultContent();
                    if (found) {
                        return true;
                    }
                }
            } catch (Exception ignored) {
                driver.switchTo().defaultContent();
            }
        }
        return isAnyDisplayed(modalContainer, 4);
    }

    public boolean isGoogleOptionVisible() {
        if (isAnyDisplayed(googleButton, 5)) {
            return true;
        }
        return checkInsideIframes(googleButton);
    }

    public boolean isFacebookOptionVisible() {
        if (isAnyDisplayed(facebookButton, 4)) {
            return true;
        }
        return checkInsideIframes(facebookButton);
    }

    public boolean isAppleOptionVisible() {
        if (isAnyDisplayed(appleButton, 4)) {
            return true;
        }
        return checkInsideIframes(appleButton);
    }

    private boolean checkInsideIframes(By locator) {
        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
        for (WebElement frame : iframes) {
            try {
                if (frame.isDisplayed()) {
                    driver.switchTo().frame(frame);
                    boolean found = isAnyDisplayed(locator, 2);
                    driver.switchTo().defaultContent();
                    if (found) {
                        return true;
                    }
                }
            } catch (Exception ignored) {
                driver.switchTo().defaultContent();
            }
        }
        return false;
    }

    public void closeModal() {
        dismissOverlayIfPresent(closeButton, 4);
        try {
            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
        } catch (Exception ignored) {
            // Modal already dismissed
        }
    }
}

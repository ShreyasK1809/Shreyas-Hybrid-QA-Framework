package com.zigwheels.utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Reusable JavaScript execution helper for scrolling, fallback clicks, and image verification.
 */
public class JavaScriptUtility {

    private final JavascriptExecutor jsExecutor;

    public JavaScriptUtility(WebDriver driver) {
        this.jsExecutor = (JavascriptExecutor) driver;
    }

    public void scrollIntoView(WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
    }

    public void scrollBy(int xPixels, int yPixels) {
        jsExecutor.executeScript("window.scrollBy(arguments[0], arguments[1]);", xPixels, yPixels);
    }

    public void scrollToTop() {
        jsExecutor.executeScript("window.scrollTo(0, 0);");
    }

    public void clickElement(WebElement element) {
        jsExecutor.executeScript("arguments[0].click();", element);
    }

    public String getReadyState() {
        Object result = jsExecutor.executeScript("return document.readyState");
        return result != null ? result.toString() : "";
    }

    /**
     * Checks whether an <img> element actually loaded in the browser DOM.
     */
    public boolean isImageLoaded(WebElement imgElement) {
        Object result = jsExecutor.executeScript(
                "return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0;",
                imgElement);
        return Boolean.TRUE.equals(result);
    }
}

package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for a ZigWheels Vehicle Detail Page (e.g., /tata-cars/punch/).
 */
public class VehicleDetailPage extends BasePage {

    private final By vehicleHeading = By.cssSelector("h1");
    private final By priceIndicator = By.xpath("//*[self::span or self::div or self::p or self::b or self::strong or self::h2 or self::h3][contains(normalize-space(),'Rs.') or contains(normalize-space(),'₹') or contains(normalize-space(),'Lakh')]");
    private final By specsTab = By.xpath("//a[normalize-space()='Specs' or contains(@href,'specifications')]");
    private final By variantsTab = By.xpath("//a[contains(normalize-space(),'Variants') or contains(normalize-space(),'Price')]");
    private final By coloursTab = By.xpath("//a[contains(normalize-space(),'Colours') or contains(normalize-space(),'Colors')]");
    private final By imagesTab = By.xpath("//a[contains(normalize-space(),'Images') or contains(@href,'pictures')]");
    private final By reviewsTab = By.xpath("//a[contains(normalize-space(),'Reviews')]");
    private final By emiWidget = By.xpath("//*[self::span or self::div or self::p or self::a][contains(translate(normalize-space(),'emi','EMI'),'EMI')]");
    private final By primaryImages = By.cssSelector("main img, .zw-cmn-img img, img[src*='zigcdn'], img[src*='zigwheels']");

    public VehicleDetailPage(WebDriver driver) {
        super(driver);
    }

    public void openVehicleUrl(String relativePath) {
        String normalized = relativePath.startsWith("/") ? relativePath : "/" + relativePath;
        driver.get("https://www.zigwheels.com" + normalized);
        waitForPageReady();
    }

    public String getVehicleHeading() {
        return getText(vehicleHeading);
    }

    public boolean isPriceDisplayed() {
        return isAnyDisplayed(priceIndicator, 10);
    }

    public boolean areCoreTabsVisible() {
        return isAnyDisplayed(specsTab, 5)
                || isAnyDisplayed(variantsTab, 5)
                || isAnyDisplayed(imagesTab, 5);
    }

    public boolean isEmiInfoVisible() {
        return isAnyDisplayed(emiWidget, 5);
    }

    public void openSpecsTab() {
        clickFirstVisible(specsTab);
        waitForPageReady();
    }

    public boolean isHeroImageLoaded() {
        List<WebElement> imgs = findElements(primaryImages);
        for (WebElement img : imgs) {
            if (img.isDisplayed() && js.isImageLoaded(img)) {
                return true;
            }
        }
        return false;
    }

    public boolean isColoursOrReviewsVisible() {
        return isAnyDisplayed(coloursTab, 5) || isAnyDisplayed(reviewsTab, 5);
    }
}

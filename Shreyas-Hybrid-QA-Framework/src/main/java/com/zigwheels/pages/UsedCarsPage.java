package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for ZigWheels Used Cars page (https://www.zigwheels.com/used-car).
 * Handles the automatic City Selector modal and sidebar filters safely.
 */
public class UsedCarsPage extends BasePage {

    private final By pageHeading = By.cssSelector("h1");
    private final By cityModalInput = By.cssSelector("input[placeholder*='City'], input[id*='city']");
    private final By cityModalClose = By.cssSelector(".close, button[aria-label='Close'], span.zw-cmn-close");
    private final By usedCarListings = By.cssSelector(".zw-sr-searchTarget, [class*='usedCar'], [data-track-label='used-car'], .pl-30, .gsc_col-sm-12");
    private final By sortByDropdown = By.cssSelector("select#thatsSortBy, select[name*='sort'], select");
    private final By clearAllButton = By.xpath("//*[self::a or self::span or self::button][contains(normalize-space(),'Clear All')]");

    public UsedCarsPage(WebDriver driver) {
        super(driver);
    }

    public void openCityUsedCars(String cityName) {
        driver.get("https://www.zigwheels.com/used-car/" + cityName);
        waitForPageReady();
    }

    public void selectPopularCityInModal(String cityName) {
        By cityOption = By.xpath("//*[self::a or self::li or self::span][normalize-space()='" + cityName + "']");
        if (isDisplayed(cityOption, 5)) {
            click(cityOption);
            waitForPageReady();
        }
    }

    public void dismissCityModalIfPresent() {
        dismissOverlayIfPresent(cityModalClose, 4);
    }

    public boolean isCitySearchInputVisible() {
        return isDisplayed(cityModalInput, 5);
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }

    public boolean isSortDropdownPresent() {
        return isDisplayed(sortByDropdown, 5);
    }

    public List<String> getPopularModelNames() {
        List<String> models = new ArrayList<>();
        for (WebElement el : findElements(By.cssSelector("ul.zw-sr-secStep li label, .gsc_thin_scroll li label"))) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                models.add(text);
            }
        }
        return models;
    }

    public int getListingBlockCount() {
        return findElements(usedCarListings).size();
    }

    public boolean isClearAllVisible() {
        return isDisplayed(clearAllButton, 4);
    }
}

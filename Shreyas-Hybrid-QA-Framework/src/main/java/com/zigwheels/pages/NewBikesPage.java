package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for ZigWheels New Bikes, Upcoming Bikes, and Electric Bikes pages.
 */
public class NewBikesPage extends BasePage {

    private final By pageHeading = By.cssSelector("h1");
    private final By bikeCards = By.cssSelector("li.modelItem, [data-track-label='model'], a[href*='-bikes/']");
    private final By priceElements = By.xpath("//*[self::span or self::div or self::p or self::b][contains(text(),'Rs.') or contains(text(),'₹') or contains(text(),'Lakh')]");
    private final By popularTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Popular']");
    private final By upcomingTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Upcoming']");

    public NewBikesPage(WebDriver driver) {
        super(driver);
    }

    public void openUpcomingBrandBikes(String brandSlug) {
        driver.get("https://www.zigwheels.com/upcoming-" + brandSlug.toLowerCase() + "-bikes");
        waitForPageReady();
    }

    public void openElectricBikes() {
        driver.get("https://www.zigwheels.com/newbikes/electric-bikes");
        waitForPageReady();
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }

    public int getBikeCardCount() {
        return findElements(bikeCards).size();
    }

    public List<String> getSamplePriceTexts(int limit) {
        List<String> prices = new ArrayList<>();
        for (WebElement el : findElements(priceElements)) {
            if (prices.size() >= limit) {
                break;
            }
            if (el.isDisplayed()) {
                String txt = el.getText().trim();
                if (!txt.isEmpty() && (txt.contains("Rs.") || txt.contains("₹") || txt.contains("Lakh"))) {
                    prices.add(txt);
                }
            }
        }
        return prices;
    }

    public boolean areTabsVisible() {
        return isAnyDisplayed(popularTab, 6) || isAnyDisplayed(upcomingTab, 6);
    }
}

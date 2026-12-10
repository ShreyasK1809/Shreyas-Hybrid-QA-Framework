package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for ZigWheels Scooters page (https://www.zigwheels.com/scooters).
 */
public class ScootersPage extends BasePage {

    private final By pageHeading = By.cssSelector("h1");
    private final By scooterCards = By.cssSelector("li.modelItem, a[href*='scooter'], a[href*='activa'], a[href*='jupiter']");
    private final By popularTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Popular']");
    private final By upcomingTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Upcoming']");

    public ScootersPage(WebDriver driver) {
        super(driver);
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }

    public int getScooterCardCount() {
        return findElements(scooterCards).size();
    }

    public boolean areTabsVisible() {
        return isAnyDisplayed(popularTab, 6) || isAnyDisplayed(upcomingTab, 6);
    }
}

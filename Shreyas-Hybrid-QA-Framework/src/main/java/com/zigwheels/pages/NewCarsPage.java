package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for ZigWheels New Cars page (https://www.zigwheels.com/newcars).
 */
public class NewCarsPage extends BasePage {

    private final By pageHeading = By.cssSelector("h1");
    private final By vehicleCards = By.cssSelector("a[href*='-cars/'], .modelItem, li[data-model-id]");
    private final By popularTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Popular']");
    private final By latestTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Latest']");
    private final By upcomingTab = By.xpath("//*[self::li or self::a or self::button or self::span][normalize-space()='Upcoming']");
    private final By bodyImages = By.cssSelector("main img, .modelItem img, section img, img[src*='zigcdn']");

    public NewCarsPage(WebDriver driver) {
        super(driver);
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }

    public int getDisplayedCarCardCount() {
        return findElements(vehicleCards).size();
    }

    public boolean areListingTabsPresent() {
        return isAnyDisplayed(popularTab, 6)
                || isAnyDisplayed(latestTab, 6)
                || isAnyDisplayed(upcomingTab, 6);
    }

    public void clickUpcomingTab() {
        clickFirstVisible(upcomingTab);
    }

    public void clickLatestTab() {
        clickFirstVisible(latestTab);
    }

    public boolean hasLoadedImages(int sampleLimit) {
        List<WebElement> imgs = findElements(bodyImages);
        int checked = 0;
        int loaded = 0;
        for (WebElement img : imgs) {
            if (checked >= sampleLimit) {
                break;
            }
            if (img.isDisplayed()) {
                checked++;
                if (js.isImageLoaded(img)) {
                    loaded++;
                }
            }
        }
        return checked > 0 && loaded > 0;
    }
}

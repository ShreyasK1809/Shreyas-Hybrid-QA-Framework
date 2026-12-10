package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for ZigWheels Bike Comparison (/bikes/comparison & /bike-comparison/...).
 */
public class CompareBikesPage extends BasePage {

    private final By pageHeading = By.cssSelector("h1");
    private final By compareSubmitButton = By.xpath("//*[self::button or self::a or self::input][contains(normalize-space(),'Compare Bikes') or @value='Compare Bikes']");
    private final By hideCommonFeaturesCheckbox = By.xpath("//*[contains(normalize-space(),'Hide Common Features')]");
    private final By popularComparisonLinks = By.cssSelector("a[href*='bike-comparison/']");
    private final By validationErrorMessage = By.xpath("//*[contains(text(),'Please Select') or contains(text(),'Select Model')]");

    public CompareBikesPage(WebDriver driver) {
        super(driver);
    }

    public void openCompareBikesPage() {
        driver.get("https://www.zigwheels.com/bikes/comparison");
        waitForPageReady();
    }

    public void openComparisonResult(String comparisonSlug) {
        driver.get("https://www.zigwheels.com/bike-comparison/" + comparisonSlug);
        waitForPageReady();
    }

    public String getHeadingText() {
        return getText(pageHeading);
    }

    public boolean isCompareButtonVisible() {
        return isDisplayed(compareSubmitButton, 8);
    }

    public void clickCompareButton() {
        click(compareSubmitButton);
    }

    public boolean isValidationMessageDisplayed() {
        return isDisplayed(validationErrorMessage, 5);
    }

    public int getPopularComparisonCount() {
        return findElements(popularComparisonLinks).size();
    }

    public boolean isHideCommonFeaturesVisible() {
        return isDisplayed(hideCommonFeaturesCheckbox, 8);
    }

    public void toggleHideCommonFeatures() {
        click(hideCommonFeaturesCheckbox);
    }
}

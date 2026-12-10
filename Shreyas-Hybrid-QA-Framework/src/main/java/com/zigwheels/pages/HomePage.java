package com.zigwheels.pages;

import com.zigwheels.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for ZigWheels Homepage (https://www.zigwheels.com/).
 */
public class HomePage extends BasePage {

    private final By brandLogo = By.cssSelector("a[title*='ZigWheels' i], a.zw-cmn-logo, header a[href='/'], img[alt*='ZigWheels' i]");
    private final By navNewCars = By.xpath("//*[self::a or self::span or self::button or self::li][translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='NEW CARS']");
    private final By navNewBikes = By.xpath("//*[self::a or self::span or self::button or self::li][translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='NEW BIKES']");
    private final By navScooters = By.xpath("//*[self::a or self::span or self::button or self::li][translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SCOOTERS']");
    private final By navNewsReviews = By.xpath("//*[self::a or self::span or self::button or self::li][contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'NEWS')]");
    private final By navMore = By.xpath("//*[self::a or self::span or self::button or self::li][translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='MORE']");

    private final By globalSearchInput = By.cssSelector("input[placeholder*='Search car or bike' i], input[placeholder*='Search' i], #headerSearch, input[type='search']");
    private final By searchSuggestions = By.cssSelector("ul.ui-autocomplete li, .search-list li, [class*='suggest'] li, [class*='autocomplete'] li, [class*='search'] ul li a, [class*='dropdown'] li");
    private final By loginIcon = By.cssSelector("#des_lIcon, #forum_login_title_lg, #forum_login_div_lg");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLogoDisplayed() {
        return isAnyDisplayed(brandLogo, 10);
    }

    public void clickLogo() {
        clickFirstVisible(brandLogo);
        waitForPageReady();
    }

    public boolean arePrimaryNavMenusVisible() {
        return isAnyDisplayed(navNewCars, 10)
                && isAnyDisplayed(navNewBikes, 10)
                && isAnyDisplayed(navScooters, 10);
    }

    public boolean isNewsReviewsVisible() {
        return isAnyDisplayed(navNewsReviews, 5);
    }

    public boolean isMoreMenuVisible() {
        return isAnyDisplayed(navMore, 5);
    }

    public NewCarsPage navigateToNewCars() {
        if (isAnyDisplayed(navNewCars, 8)) {
            clickFirstVisible(navNewCars);
        }
        if (!driver.getCurrentUrl().toLowerCase().endsWith("/newcars")) {
            driver.get("https://www.zigwheels.com/newcars");
            waitForPageReady();
        }
        return new NewCarsPage(driver);
    }

    public NewBikesPage navigateToNewBikes() {
        if (isAnyDisplayed(navNewBikes, 8)) {
            clickFirstVisible(navNewBikes);
        }
        if (!driver.getCurrentUrl().toLowerCase().endsWith("/newbikes")) {
            driver.get("https://www.zigwheels.com/newbikes");
            waitForPageReady();
        }
        return new NewBikesPage(driver);
    }

    public ScootersPage navigateToScooters() {
        if (isAnyDisplayed(navScooters, 8)) {
            clickFirstVisible(navScooters);
        }
        if (!driver.getCurrentUrl().toLowerCase().endsWith("/scooters")) {
            driver.get("https://www.zigwheels.com/scooters");
            waitForPageReady();
        }
        return new ScootersPage(driver);
    }

    public UsedCarsPage navigateToUsedCars() {
        driver.get("https://www.zigwheels.com/used-car");
        waitForPageReady();
        return new UsedCarsPage(driver);
    }

    public CompareBikesPage navigateToCompareBikes() {
        driver.get("https://www.zigwheels.com/bikes/comparison");
        waitForPageReady();
        return new CompareBikesPage(driver);
    }

    public void enterSearchQuery(String keyword) {
        typeIntoFirstVisible(globalSearchInput, keyword);
    }

    public void submitSearch(String keyword) {
        typeIntoFirstVisible(globalSearchInput, keyword);
        pressEnter(globalSearchInput);
    }

    public List<String> getSearchSuggestionTexts() {
        List<String> texts = new ArrayList<>();
        try {
            findFirstVisibleElement(searchSuggestions, 8);
            for (WebElement item : findElements(searchSuggestions)) {
                if (item.isDisplayed()) {
                    String text = item.getText().trim();
                    if (!text.isEmpty() && !texts.contains(text)) {
                        texts.add(text);
                    }
                }
            }
        } catch (Exception e) {
            logger.info("No visible search suggestions returned: {}", e.getMessage());
        }
        return texts;
    }

    /**
     * Explicitly waits until async autocomplete suggestions refresh to contain the expected token.
     */
    public List<String> waitForSearchSuggestionsMatching(String expectedToken) {
        String tokenLower = expectedToken.toLowerCase();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .ignoring(StaleElementReferenceException.class)
                    .until(d -> d.findElements(searchSuggestions).stream()
                            .anyMatch(el -> {
                                try {
                                    return el.isDisplayed() && el.getText().toLowerCase().contains(tokenLower);
                                } catch (StaleElementReferenceException e) {
                                    return false;
                                }
                            }));
        } catch (TimeoutException e) {
            logger.info("Timed out waiting for search suggestion matching '{}'", expectedToken);
        }
        return getSearchSuggestionTexts();
    }

    public void clickSearchSuggestionMatching(String expectedToken) {
        String tokenLower = expectedToken.toLowerCase();
        WebElement match = new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    for (WebElement el : d.findElements(searchSuggestions)) {
                        try {
                            if (el.isDisplayed() && el.getText().toLowerCase().contains(tokenLower)) {
                                return el;
                            }
                        } catch (StaleElementReferenceException ignored) {
                            // Continue scanning
                        }
                    }
                    return null;
                });
        try {
            match.click();
        } catch (Exception e) {
            js.clickElement(match);
        }
        waitForPageReady();
    }

    public void clickFirstSearchSuggestion() {
        WebElement first = findFirstVisibleElement(searchSuggestions, 8);
        try {
            first.click();
        } catch (Exception e) {
            js.clickElement(first);
        }
        waitForPageReady();
    }

    public LoginModalPage openLoginModal() {
        WebElement icon = findFirstVisibleElement(loginIcon, 10);
        logger.info("Clicking login icon: tag={}, id={}",
                icon.getTagName(), icon.getDomAttribute("id"));
        try {
            icon.click();
        } catch (Exception e) {
            js.clickElement(icon);
        }
        return new LoginModalPage(driver);
    }
}

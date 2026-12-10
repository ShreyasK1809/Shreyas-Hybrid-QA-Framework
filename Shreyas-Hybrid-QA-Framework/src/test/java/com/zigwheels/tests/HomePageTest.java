package com.zigwheels.tests;

import com.zigwheels.base.BaseTest;
import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.NewCarsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated UI & Navigation tests for the ZigWheels Homepage.
 */
public class HomePageTest extends BaseTest {

    @Test(
            groups = {"smoke", "regression", "ui"},
            description = "Verify ZigWheels homepage loads with expected title, logo, and primary navigation menus"
    )
    public void verifyHomepageTitleLogoAndPrimaryNavigation() {
        HomePage homePage = new HomePage(getDriver());

        String title = homePage.getPageTitle();
        logger.info("Homepage title observed: {}", title);

        Assert.assertTrue(
                title.toLowerCase().contains("zigwheels"),
                "Expected homepage title to contain 'ZigWheels', but found: " + title
        );
        Assert.assertTrue(homePage.isLogoDisplayed(), "ZigWheels brand logo should be visible on the homepage.");
        Assert.assertTrue(
                homePage.arePrimaryNavMenusVisible(),
                "Primary navigation menus (New Cars, New Bikes, Scooters) should be visible."
        );
    }

    @Test(
            groups = {"regression", "navigation", "e2e"},
            description = "Verify user can navigate from homepage to New Cars and return to homepage via the brand logo"
    )
    public void verifyNavigationFromHomepageToNewCarsAndBackToLogo() {
        HomePage homePage = new HomePage(getDriver());

        NewCarsPage newCarsPage = homePage.navigateToNewCars();
        String newCarsUrl = newCarsPage.getCurrentUrl().toLowerCase();
        logger.info("Navigated to New Cars URL: {}", newCarsUrl);
        Assert.assertTrue(
                newCarsUrl.contains("newcars") || newCarsUrl.contains("new-cars"),
                "Expected URL to point to New Cars section, but got: " + newCarsUrl
        );

        homePage.clickLogo();
        String returnedUrl = homePage.getCurrentUrl().toLowerCase();
        logger.info("Returned URL after clicking logo: {}", returnedUrl);
        Assert.assertTrue(
                returnedUrl.contains("zigwheels.com"),
                "Clicking the brand logo should return to ZigWheels homepage, got: " + returnedUrl
        );
    }
}

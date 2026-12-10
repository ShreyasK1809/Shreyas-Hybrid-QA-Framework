package com.zigwheels.tests;

import com.zigwheels.base.BaseTest;
import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.NewBikesPage;
import com.zigwheels.pages.NewCarsPage;
import com.zigwheels.pages.ScootersPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Automated tests for New Cars, New Bikes (including Electric & Upcoming), and Scooters modules.
 */
public class NewVehiclesTest extends BaseTest {

    @Test(
            groups = {"smoke", "regression", "newcars"},
            description = "Verify New Cars page displays heading, listing tabs, car cards, and loaded vehicle images"
    )
    public void verifyNewCarsPageListingTabsAndImages() {
        HomePage homePage = new HomePage(getDriver());
        NewCarsPage newCarsPage = homePage.navigateToNewCars();

        String heading = newCarsPage.getHeadingText();
        int cardCount = newCarsPage.getDisplayedCarCardCount();
        logger.info("New Cars heading='{}', cardCount={}", heading, cardCount);

        Assert.assertFalse(heading.isBlank(), "New Cars page heading should not be blank.");
        Assert.assertTrue(newCarsPage.areListingTabsPresent(), "New Cars listing tabs (Popular/Latest/Upcoming) should be present.");
        Assert.assertTrue(cardCount > 0, "Expected at least one car listing card on New Cars page, got: " + cardCount);
        Assert.assertTrue(newCarsPage.hasLoadedImages(5), "Expected visible car images to finish loading with non-zero width.");
    }

    @Test(
            groups = {"smoke", "regression", "newbikes"},
            description = "Verify New Bikes page displays heading, bike cards, and valid price information"
    )
    public void verifyNewBikesPageCardsAndPriceDisplay() {
        HomePage homePage = new HomePage(getDriver());
        NewBikesPage newBikesPage = homePage.navigateToNewBikes();

        String heading = newBikesPage.getHeadingText();
        int bikeCount = newBikesPage.getBikeCardCount();
        List<String> prices = newBikesPage.getSamplePriceTexts(5);
        logger.info("New Bikes heading='{}', bikeCount={}, samplePrices={}", heading, bikeCount, prices);

        Assert.assertFalse(heading.isBlank(), "New Bikes page heading should not be blank.");
        Assert.assertTrue(newBikesPage.areTabsVisible(), "New Bikes listing tabs should be visible.");
        Assert.assertTrue(bikeCount > 0, "Expected at least one bike card on New Bikes page.");
        Assert.assertFalse(prices.isEmpty(), "Expected price text elements (Rs.) to be displayed on New Bikes page.");
    }

    @Test(
            groups = {"regression", "newbikes", "navigation"},
            description = "Verify Electric Bikes and Upcoming Royal Enfield Bikes pages load with relevant headings"
    )
    public void verifyElectricBikesAndUpcomingRoyalEnfieldNavigation() {
        NewBikesPage newBikesPage = new NewBikesPage(getDriver());

        newBikesPage.openElectricBikes();
        String evUrl = newBikesPage.getCurrentUrl().toLowerCase();
        String evHeading = newBikesPage.getHeadingText().toLowerCase();
        logger.info("Electric Bikes URL='{}', heading='{}'", evUrl, evHeading);
        Assert.assertTrue(
                evUrl.contains("electric-bikes") && evHeading.contains("electric"),
                "Expected Electric Bikes page, got URL=" + evUrl + ", heading=" + evHeading
        );

        newBikesPage.openUpcomingBrandBikes("royal-enfield");
        String upcomingUrl = newBikesPage.getCurrentUrl().toLowerCase();
        String upcomingHeading = newBikesPage.getHeadingText().toLowerCase();
        logger.info("Upcoming Royal Enfield URL='{}', heading='{}'", upcomingUrl, upcomingHeading);
        Assert.assertTrue(
                upcomingUrl.contains("royal-enfield") && upcomingHeading.contains("royal enfield"),
                "Expected Upcoming Royal Enfield page, got URL=" + upcomingUrl + ", heading=" + upcomingHeading
        );
    }

    @Test(
            groups = {"regression", "scooters"},
            description = "Verify Scooters module loads heading, listing tabs, and scooter cards"
    )
    public void verifyScootersPageCardsAndTabs() {
        HomePage homePage = new HomePage(getDriver());
        ScootersPage scootersPage = homePage.navigateToScooters();

        String heading = scootersPage.getHeadingText();
        int count = scootersPage.getScooterCardCount();
        logger.info("Scooters heading='{}', scooterCount={}", heading, count);

        Assert.assertFalse(heading.isBlank(), "Scooters page heading should not be blank.");
        Assert.assertTrue(scootersPage.areTabsVisible(), "Scooters listing tabs should be visible.");
        Assert.assertTrue(count > 0, "Expected at least one scooter card on Scooters page.");
    }
}

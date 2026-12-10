package com.zigwheels.tests;

import com.zigwheels.base.BaseTest;
import com.zigwheels.dataproviders.ZigWheelsDataProviders;
import com.zigwheels.pages.HomePage;
import com.zigwheels.pages.UsedCarsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Automated functional and data-driven tests for the Used Cars module (non-OTP flows only).
 */
public class UsedCarsTest extends BaseTest {

    @Test(
            dataProvider = "usedCarCitiesData",
            dataProviderClass = ZigWheelsDataProviders.class,
            groups = {"regression", "usedcars", "datadriven"},
            description = "Verify Used Cars city pages load listings and city-specific headings for Excel-driven cities"
    )
    public void verifyUsedCarsCityPageDataDriven(String cityName, String expectedUrlToken) {
        UsedCarsPage usedCarsPage = new UsedCarsPage(getDriver());
        usedCarsPage.openCityUsedCars(cityName);

        String url = usedCarsPage.getCurrentUrl().toLowerCase();
        String heading = usedCarsPage.getHeadingText();
        int listingCount = usedCarsPage.getListingBlockCount();
        logger.info("Used Cars city='{}' | URL='{}' | heading='{}' | listings={}", cityName, url, heading, listingCount);

        Assert.assertTrue(
                url.contains(expectedUrlToken.toLowerCase()),
                "Expected URL to contain '" + expectedUrlToken + "', got: " + url
        );
        Assert.assertFalse(heading.isBlank(), "Used Cars heading should not be blank for city: " + cityName);
        Assert.assertTrue(listingCount > 0, "Expected used car listings to be displayed for city: " + cityName);
    }

    @Test(
            groups = {"smoke", "regression", "usedcars", "e2e"},
            description = "Verify Used Cars navigation, city selection, sort control, and popular model extraction"
    )
    public void verifyUsedCarsCityModalAndListingsFlow() {
        HomePage homePage = new HomePage(getDriver());
        UsedCarsPage usedCarsPage = homePage.navigateToUsedCars();

        usedCarsPage.selectPopularCityInModal("Pune");
        String url = usedCarsPage.getCurrentUrl().toLowerCase();
        int listingCount = usedCarsPage.getListingBlockCount();
        List<String> popularModels = usedCarsPage.getPopularModelNames();

        logger.info("Used Cars Pune E2E | URL='{}' | listings={} | popularModelsCount={}",
                url, listingCount, popularModels.size());

        Assert.assertTrue(url.contains("used-car"), "Expected to remain in Used Cars section, got: " + url);
        Assert.assertTrue(listingCount > 0, "Expected used car listings after selecting Pune.");
        Assert.assertTrue(
                usedCarsPage.isSortDropdownPresent() || !popularModels.isEmpty(),
                "Expected Sort dropdown or Popular Models sidebar filter on Used Cars page."
        );
    }
}

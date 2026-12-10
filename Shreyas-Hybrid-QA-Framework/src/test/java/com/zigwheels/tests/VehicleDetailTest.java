package com.zigwheels.tests;

import com.zigwheels.base.BaseTest;
import com.zigwheels.dataproviders.ZigWheelsDataProviders;
import com.zigwheels.pages.VehicleDetailPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated tests for Vehicle Detail pages (Cars, Bikes, Scooters) including specs, pricing, and media.
 */
public class VehicleDetailTest extends BaseTest {

    @Test(
            dataProvider = "vehicleDetailsData",
            dataProviderClass = ZigWheelsDataProviders.class,
            groups = {"regression", "vehicledetail", "datadriven"},
            description = "Verify vehicle detail pages display heading, pricing, core tabs, and hero media across vehicle types"
    )
    public void verifyVehicleDetailCoreElementsDataDriven(String relativePath, String expectedHeadingToken, String vehicleType) {
        VehicleDetailPage detailPage = new VehicleDetailPage(getDriver());
        detailPage.openVehicleUrl(relativePath);

        String heading = detailPage.getVehicleHeading();
        boolean priceVisible = detailPage.isPriceDisplayed();
        boolean coreTabsVisible = detailPage.areCoreTabsVisible();
        boolean heroLoaded = detailPage.isHeroImageLoaded();

        logger.info("VehicleDetail [{}] path='{}' | heading='{}' | price={} | tabs={} | heroImg={}",
                vehicleType, relativePath, heading, priceVisible, coreTabsVisible, heroLoaded);

        Assert.assertTrue(
                heading.toLowerCase().contains(expectedHeadingToken.toLowerCase()),
                "Expected heading to contain '" + expectedHeadingToken + "', got: " + heading
        );
        Assert.assertTrue(priceVisible, "Price information should be displayed on " + relativePath);
        Assert.assertTrue(coreTabsVisible, "Core sticky tabs (Overview/Specs/Images) should be visible on " + relativePath);
        Assert.assertTrue(heroLoaded, "Hero image should load cleanly on " + relativePath);
    }

    @Test(
            groups = {"smoke", "regression", "vehicledetail", "e2e"},
            description = "Verify Tata Punch detail page EMI visibility, Colours/Reviews presence, and Specs tab navigation"
    )
    public void verifyVehicleDetailSpecsTabAndMediaNavigation() {
        VehicleDetailPage detailPage = new VehicleDetailPage(getDriver());
        detailPage.openVehicleUrl("/tata-cars/punch/");

        Assert.assertTrue(detailPage.isPriceDisplayed(), "Tata Punch price should be visible.");
        Assert.assertTrue(detailPage.isColoursOrReviewsVisible(), "Colours or Reviews section should be visible on Tata Punch page.");

        detailPage.openSpecsTab();
        String urlAfterSpecs = detailPage.getCurrentUrl().toLowerCase();
        String pageTitle = detailPage.getPageTitle().toLowerCase();
        logger.info("After clicking Specs tab: URL='{}' | title='{}'", urlAfterSpecs, pageTitle);

        Assert.assertTrue(
                urlAfterSpecs.contains("specification") || urlAfterSpecs.contains("specs") || pageTitle.contains("specification"),
                "Clicking Specs tab should navigate to Specifications view, got URL=" + urlAfterSpecs
        );
    }
}

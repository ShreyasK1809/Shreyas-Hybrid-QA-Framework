package com.zigwheels.tests;

import com.zigwheels.base.BaseTest;
import com.zigwheels.dataproviders.ZigWheelsDataProviders;
import com.zigwheels.pages.CompareBikesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated tests for Bike Comparison and Car Comparison modules, including negative validation.
 */
public class CompareVehiclesTest extends BaseTest {

    @Test(
            groups = {"regression", "compare", "negative"},
            description = "Verify Compare Bikes page loads and handles clicking Compare without selecting bikes"
    )
    public void verifyCompareBikesPageAndEmptySubmitValidation() {
        CompareBikesPage comparePage = new CompareBikesPage(getDriver());
        comparePage.openCompareBikesPage();

        String heading = comparePage.getHeadingText();
        int popularCount = comparePage.getPopularComparisonCount();
        logger.info("Compare Bikes heading='{}' | popularComparisons={}", heading, popularCount);

        Assert.assertFalse(heading.isBlank(), "Compare Bikes heading should not be blank.");
        Assert.assertTrue(comparePage.isCompareButtonVisible(), "Compare CTA button should be visible.");

        String urlBefore = comparePage.getCurrentUrl();
        comparePage.clickCompareButton();
        String urlAfter = comparePage.getCurrentUrl();

        Assert.assertTrue(
                comparePage.isValidationMessageDisplayed() || urlAfter.equals(urlBefore),
                "Submitting empty comparison should display validation or stay on compare selection page."
        );
    }

    @Test(
            dataProvider = "bikeComparisonsData",
            dataProviderClass = ZigWheelsDataProviders.class,
            groups = {"smoke", "regression", "compare", "datadriven"},
            description = "Verify bike comparison result page renders heading and supports Hide Common Features toggle"
    )
    public void verifyCompareBikesResultAndHideCommonFeaturesToggle(String comparisonSlug, String expectedHeadingToken) {
        CompareBikesPage comparePage = new CompareBikesPage(getDriver());
        comparePage.openComparisonResult(comparisonSlug);

        String heading = comparePage.getHeadingText();
        boolean hideCommonVisible = comparePage.isHideCommonFeaturesVisible();
        logger.info("Comparison result heading='{}' | hideCommonVisible={}", heading, hideCommonVisible);

        Assert.assertTrue(
                heading.toLowerCase().contains(expectedHeadingToken.toLowerCase()),
                "Expected comparison heading to contain '" + expectedHeadingToken + "', got: " + heading
        );

        if (hideCommonVisible) {
            comparePage.toggleHideCommonFeatures();
            Assert.assertTrue(
                    comparePage.getCurrentUrl().toLowerCase().contains("comparison"),
                    "Toggling Hide Common Features should keep user on the comparison page."
            );
        }
    }

    @Test(
            groups = {"regression", "compare"},
            description = "Verify Compare Cars page is directly accessible and loads valid heading"
    )
    public void verifyCompareCarsPageAccessibility() {
        getDriver().get("https://www.zigwheels.com/compare-cars");
        String currentUrl = getDriver().getCurrentUrl().toLowerCase();
        String title = getDriver().getTitle().toLowerCase();
        logger.info("Compare Cars URL='{}' | title='{}'", currentUrl, title);

        Assert.assertTrue(
                currentUrl.contains("compare-cars") || title.contains("compare"),
                "Expected Compare Cars page to load cleanly, got URL=" + currentUrl + ", title=" + title
        );
    }
}

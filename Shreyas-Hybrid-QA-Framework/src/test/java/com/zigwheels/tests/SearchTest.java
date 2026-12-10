package com.zigwheels.tests;

import com.zigwheels.base.BaseTest;
import com.zigwheels.dataproviders.ZigWheelsDataProviders;
import com.zigwheels.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Automated functional, data-driven, and negative tests for ZigWheels Global Search.
 */
public class SearchTest extends BaseTest {

    @Test(
            dataProvider = "searchKeywordsData",
            dataProviderClass = ZigWheelsDataProviders.class,
            groups = {"regression", "search", "datadriven"},
            description = "Verify global search auto-suggestions return relevant matches for Excel-driven keywords"
    )
    public void verifyGlobalSearchSuggestionsDataDriven(String keyword, String expectedMatchToken, String category) {
        HomePage homePage = new HomePage(getDriver());
        logger.info("Testing search auto-suggestions for keyword='{}' (category={})", keyword, category);

        homePage.enterSearchQuery(keyword);
        List<String> suggestions = homePage.waitForSearchSuggestionsMatching(expectedMatchToken);
        logger.info("Observed {} search suggestions for '{}': {}", suggestions.size(), keyword, suggestions);

        Assert.assertFalse(
                suggestions.isEmpty(),
                "Expected at least one auto-suggestion for keyword: " + keyword
        );

        boolean matched = suggestions.stream()
                .anyMatch(s -> s.toLowerCase().contains(expectedMatchToken.toLowerCase()));
        Assert.assertTrue(
                matched,
                "Expected at least one suggestion containing '" + expectedMatchToken + "' for keyword '" + keyword
                        + "', but got: " + suggestions
        );
    }

    @Test(
            groups = {"smoke", "regression", "search", "e2e"},
            description = "Verify selecting a global search suggestion navigates to the corresponding vehicle/brand page"
    )
    public void verifyGlobalSearchEndToEndNavigationToResult() {
        HomePage homePage = new HomePage(getDriver());
        homePage.enterSearchQuery("Tata Punch");

        List<String> suggestions = homePage.waitForSearchSuggestionsMatching("Punch");
        Assert.assertFalse(suggestions.isEmpty(), "Search suggestions should populate for 'Tata Punch'.");

        homePage.clickSearchSuggestionMatching("Punch");
        String currentUrl = homePage.getCurrentUrl().toLowerCase();
        String title = homePage.getPageTitle().toLowerCase();
        logger.info("Search navigation landed on URL={} | title={}", currentUrl, title);

        Assert.assertTrue(
                currentUrl.contains("punch") || title.contains("punch") || currentUrl.contains("tata"),
                "Expected navigation to Tata Punch or Tata page, but landed on URL=" + currentUrl + ", title=" + title
        );
    }

    @Test(
            groups = {"regression", "negative", "search"},
            description = "Negative test: verify submitting a nonsense search string does not crash the application"
    )
    public void verifyNegativeSearchWithInvalidGibberishKeyword() {
        HomePage homePage = new HomePage(getDriver());
        String invalidKeyword = "zxqvw998877notavehicle";

        homePage.enterSearchQuery(invalidKeyword);
        List<String> suggestions = homePage.getSearchSuggestionTexts();
        logger.info("Suggestions for invalid keyword '{}': {}", invalidKeyword, suggestions);

        boolean falseMatch = suggestions.stream()
                .anyMatch(s -> s.toLowerCase().contains(invalidKeyword));
        Assert.assertFalse(
                falseMatch,
                "Invalid gibberish keyword should not match a real vehicle suggestion."
        );

        Assert.assertTrue(
                homePage.getPageTitle().toLowerCase().contains("zigwheels"),
                "Application should remain stable on ZigWheels after invalid search input."
        );
    }
}

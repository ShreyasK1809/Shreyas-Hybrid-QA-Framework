package com.zigwheels.dataproviders;

import com.zigwheels.config.ConfigurationReader;
import com.zigwheels.utilities.ExcelUtility;
import org.testng.annotations.DataProvider;

/**
 * Centralized TestNG DataProviders backed by Apache POI ExcelUtility.
 */
public class ZigWheelsDataProviders {

    private static String getTestDataPath() {
        return ConfigurationReader.getOrDefault(
                "testDataPath",
                "src/test/resources/testdata/ZigWheelsTestData.xlsx"
        );
    }

    @DataProvider(name = "searchKeywordsData")
    public static Object[][] searchKeywordsData() {
        return ExcelUtility.getSheetData(getTestDataPath(), "SearchKeywords");
    }

    @DataProvider(name = "vehicleDetailsData")
    public static Object[][] vehicleDetailsData() {
        return ExcelUtility.getSheetData(getTestDataPath(), "VehicleDetails");
    }

    @DataProvider(name = "usedCarCitiesData")
    public static Object[][] usedCarCitiesData() {
        return ExcelUtility.getSheetData(getTestDataPath(), "UsedCarCities");
    }

    @DataProvider(name = "bikeComparisonsData")
    public static Object[][] bikeComparisonsData() {
        return ExcelUtility.getSheetData(getTestDataPath(), "BikeComparisons");
    }
}

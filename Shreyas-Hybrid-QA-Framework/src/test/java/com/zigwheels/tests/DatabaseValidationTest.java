package com.zigwheels.tests;

import com.zigwheels.database.DatabaseUtility;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * JDBC Database validation tests against the authorized local mock database (zigwheels_qa_mock).
 * Skips cleanly when MySQL is not available in the current environment.
 */
public class DatabaseValidationTest {

    @BeforeClass(alwaysRun = true)
    public void verifyLocalMockDatabaseAvailable() {
        if (!DatabaseUtility.isDatabaseReachable()) {
            throw new SkipException(
                    "Local mock MySQL database (zigwheels_qa_mock) is not reachable in this environment. "
                            + "Run database-testing/01_schema_zigwheels_qa_mock.sql and 02_seed_data_zigwheels_qa_mock.sql locally to enable JDBC tests."
            );
        }
    }

    @Test(groups = {"database"}, description = "Verify seeded vehicles exist with no duplicate slugs")
    public void verifyVehicleCatalogIntegrity() throws SQLException {
        long totalVehicles = DatabaseUtility.queryForCount("SELECT COUNT(*) FROM vehicles");
        long duplicateSlugs = DatabaseUtility.queryForCount(
                "SELECT COUNT(*) FROM (SELECT slug FROM vehicles GROUP BY slug HAVING COUNT(*) > 1) t"
        );
        long invalidPrices = DatabaseUtility.queryForCount(
                "SELECT COUNT(*) FROM vehicles WHERE ex_showroom_price_inr <= 0"
        );

        Assert.assertTrue(totalVehicles > 0, "Expected seeded vehicle rows in vehicles table.");
        Assert.assertEquals(duplicateSlugs, 0L, "Duplicate vehicle slugs should not exist.");
        Assert.assertEquals(invalidPrices, 0L, "All vehicles must have positive ex-showroom prices.");
    }

    @Test(groups = {"database"}, description = "Verify active Used Car listings in Pune maintain referential integrity")
    public void verifyUsedCarListingsReferentialIntegrity() throws SQLException {
        long orphans = DatabaseUtility.queryForCount(
                "SELECT COUNT(*) FROM used_car_listings u LEFT JOIN vehicles v ON u.vehicle_id = v.vehicle_id WHERE v.vehicle_id IS NULL"
        );
        List<Map<String, Object>> puneListings = DatabaseUtility.executeQuery(
                "SELECT u.listing_id, v.brand, v.model_name, u.asking_price_inr "
                        + "FROM used_car_listings u JOIN vehicles v ON u.vehicle_id = v.vehicle_id "
                        + "WHERE u.city = ? AND u.listing_status = 'ACTIVE'",
                "Pune"
        );

        Assert.assertEquals(orphans, 0L, "Used car listings must not have orphan vehicle_id foreign keys.");
        Assert.assertFalse(puneListings.isEmpty(), "Expected at least one active Used Car listing in Pune.");
    }
}

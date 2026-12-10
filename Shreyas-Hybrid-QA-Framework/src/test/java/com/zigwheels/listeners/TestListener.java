package com.zigwheels.listeners;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.zigwheels.config.ConfigurationReader;
import com.zigwheels.factory.DriverFactory;
import com.zigwheels.utilities.ExtentReportManager;
import com.zigwheels.utilities.ScreenshotUtility;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener integrating Extent Reports, Log4j2, and automatic failure screenshots.
 */
public class TestListener implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("===== Starting Test Suite: {} =====", context.getName());
        ExtentReportManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        LOGGER.info("--> Starting Test: {}", testName);
        ExtentReportManager.createTest(testName, description);
        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().assignCategory(result.getMethod().getGroups());
            ExtentReportManager.getTest().info("Browser: " + DriverFactory.getBrowserName());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOGGER.info("[PASS] Test Passed: {}", testName);
        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().log(Status.PASS, "Test passed successfully.");
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOGGER.error("[FAIL] Test Failed: {} | Reason: {}", testName, result.getThrowable().getMessage());

        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());

            if (ConfigurationReader.getBoolean("screenshotOnFailure", true) && DriverFactory.hasDriver()) {
                String savedPath = ScreenshotUtility.captureScreenshot(DriverFactory.getDriver(), testName);
                String base64 = ScreenshotUtility.captureBase64Screenshot(DriverFactory.getDriver());
                if (!base64.isEmpty()) {
                    ExtentReportManager.getTest().fail(
                            "Failure Screenshot (saved to: " + savedPath + ")",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build()
                    );
                }
            }
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOGGER.warn("[SKIP] Test Skipped: {}", testName);
        if (ExtentReportManager.getTest() != null) {
            ExtentReportManager.getTest().log(Status.SKIP,
                    result.getThrowable() != null ? result.getThrowable().getMessage() : "Test skipped.");
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("===== Finished Test Suite: {} | Passed={} Failed={} Skipped={} =====",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentReportManager.flushReports();
        LOGGER.info("Extent Report generated at: {}", ExtentReportManager.getLatestReportPath());
    }
}

package com.zigwheels.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.zigwheels.config.ConfigurationReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Thread-safe Extent Reports 5 manager producing rich HTML execution reports.
 */
public final class ExtentReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST_THREAD_LOCAL = new ThreadLocal<>();
    private static String latestReportPath = "";

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String reportDirStr = ConfigurationReader.getOrDefault("reportDir", "reports");
            Path reportDir = Paths.get(reportDirStr);
            try {
                Files.createDirectories(reportDir);
            } catch (IOException e) {
                throw new IllegalStateException("Unable to create report directory: " + reportDir, e);
            }

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path reportFile = reportDir.resolve("ExtentReport_" + timestamp + ".html");
            latestReportPath = reportFile.toAbsolutePath().toString();

            ExtentSparkReporter spark = new ExtentSparkReporter(latestReportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("ZigWheels Hybrid QA Automation Report");
            spark.config().setReportName("ZigWheels Selenium TestNG Execution Report");
            spark.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "ZigWheels Hybrid QA Automation Framework");
            extent.setSystemInfo("Target URL", ConfigurationReader.getOrDefault("baseUrl", "https://www.zigwheels.com/"));
            extent.setSystemInfo("Browser", ConfigurationReader.getOrDefault("browser", "chrome"));
            extent.setSystemInfo("Headless", ConfigurationReader.getOrDefault("headless", "true"));
            extent.setSystemInfo("OS", System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ")");
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        }
        return extent;
    }

    public static void createTest(String testName, String description) {
        ExtentTest test = getInstance().createTest(testName, description == null ? "" : description);
        TEST_THREAD_LOCAL.set(test);
    }

    public static ExtentTest getTest() {
        return TEST_THREAD_LOCAL.get();
    }

    public static void removeTest() {
        TEST_THREAD_LOCAL.remove();
    }

    public static synchronized void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static String getLatestReportPath() {
        return latestReportPath;
    }
}

package com.zigwheels.utilities;

import com.zigwheels.config.ConfigurationReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures PNG screenshots on failure or on demand and supports Base64 embedding in Extent Reports.
 */
public final class ScreenshotUtility {

    private static final Logger LOGGER = LogManager.getLogger(ScreenshotUtility.class);
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtility() {
    }

    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            return "";
        }
        try {
            String dirName = ConfigurationReader.getOrDefault("screenshotDir", "screenshots");
            Path screenshotDir = Paths.get(dirName);
            Files.createDirectories(screenshotDir);

            String safeName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName = safeName + "_" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + ".png";
            Path destination = screenshotDir.resolve(fileName);

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(srcFile.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);

            LOGGER.info("Captured screenshot: {}", destination.toAbsolutePath());
            return destination.toAbsolutePath().toString();
        } catch (IOException | RuntimeException e) {
            LOGGER.error("Failed to capture screenshot for {}: {}", testName, e.getMessage());
            return "";
        }
    }

    public static String captureBase64Screenshot(WebDriver driver) {
        if (driver == null) {
            return "";
        }
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (RuntimeException e) {
            LOGGER.error("Failed to capture Base64 screenshot: {}", e.getMessage());
            return "";
        }
    }
}

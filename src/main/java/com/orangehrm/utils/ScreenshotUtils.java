package com.orangehrm.utils;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtils() { }


    public static String capture(String testName) {
        try {
            // Create screenshots directory if it doesn't exist
            String screenshotDir = ConfigReader.getInstance().getScreenshotPath();
            Path dir = Paths.get(screenshotDir);
            Files.createDirectories(dir);

            // Build timestamped filename
            String timestamp = LocalDateTime.now().format(FORMATTER);
            String fileName  = testName + "_" + timestamp + ".png";
            Path destPath    = dir.resolve(fileName);

            // Take screenshot
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            File srcFile = ts.getScreenshotAs(OutputType.FILE);
            Files.copy(srcFile.toPath(), destPath);

            log.info("Screenshot saved: {}", destPath.toAbsolutePath());
            return destPath.toAbsolutePath().toString();

        } catch (IOException e) {
            log.error("Failed to save screenshot: {}", e.getMessage());
            return "";
        }
    }
}

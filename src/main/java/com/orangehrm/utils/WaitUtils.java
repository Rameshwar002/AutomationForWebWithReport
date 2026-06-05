package com.orangehrm.utils;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);

    private WaitUtils() { }

    private static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(seconds)
        );
    }

    private static WebDriverWait getWait() {
        return getWait(ConfigReader.getInstance().getExplicitWait());
    }

    /** Waits until element is visible and returns it. */
    public static WebElement waitForVisible(By locator) {
        log.debug("Waiting for visibility: {}", locator);
        return getWait().until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until element is clickable and returns it. */
    public static WebElement waitForClickable(By locator) {
        log.debug("Waiting for clickable: {}", locator);
        return getWait().until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    /** Waits until element is clickable (from WebElement) and returns it. */
    public static WebElement waitForClickable(WebElement element) {
        return getWait().until(
                ExpectedConditions.elementToBeClickable(element));
    }

    /** Waits until element is present in DOM (not necessarily visible). */
    public static WebElement waitForPresence(By locator) {
        return getWait().until(
                ExpectedConditions.presenceOfElementLocated(locator));
    }

    /** Waits until the given text is present in element. */
    public static boolean waitForText(By locator, String text) {
        return getWait().until(
                ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /** Waits until URL contains the given fragment. */
    public static boolean waitForUrlContains(String urlFragment) {
        log.debug("Waiting for URL to contain: {}", urlFragment);
        return getWait().until(
                ExpectedConditions.urlContains(urlFragment));
    }

    /** Waits until element disappears from DOM. */
    public static boolean waitForInvisibility(By locator) {
        return getWait().until(
                ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /** Short wait for transient spinners / loaders. */
    public static void waitForSpinnerToDisappear(By spinnerLocator) {
        try {
            // First wait up to 3s for it to appear, then wait for it to go
            WebDriverWait shortWait = getWait(3);
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(spinnerLocator));
            getWait().until(ExpectedConditions.invisibilityOfElementLocated(spinnerLocator));
        } catch (Exception e) {
            // Spinner may not appear at all — that's fine
            log.debug("Spinner not found or already gone.");
        }
    }
}

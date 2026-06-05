package com.orangehrm.driver;

import com.orangehrm.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

/**
 * DriverManager — manages WebDriver lifecycle using ThreadLocal.
 * Each thread (parallel test) gets its own isolated WebDriver instance.
 */
public class DriverManager {

    private static final Logger log = LogManager.getLogger(DriverManager.class);

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    private DriverManager() { }

    public static void initDriver() {
        ConfigReader config = ConfigReader.getInstance();
        String browser   = config.getBrowser().toLowerCase();
        boolean headless = config.isHeadless();

        log.info("Initialising {} driver | headless={} | thread={}",
                browser, headless, Thread.currentThread().getId());

        WebDriver driver = switch (browser) {
            case "chrome"  -> createChromeDriver(headless);
            case "firefox" -> createFirefoxDriver(headless);
            case "edge"    -> createEdgeDriver(headless);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: '" + browser + "'. Use chrome/firefox/edge.");
        };

        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        driver.manage().window().maximize();

        tlDriver.set(driver);
        log.info("Driver initialised successfully.");
    }

    public static WebDriver getDriver() {
        WebDriver driver = tlDriver.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver not initialised for thread "
                    + Thread.currentThread().getId()
                    + ". Call DriverManager.initDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            log.info("Quitting driver for thread={}", Thread.currentThread().getId());
            driver.quit();
            tlDriver.remove();
        }
    }

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--no-sandbox", "--disable-dev-shm-usage",
                          "--disable-gpu", "--window-size=1920,1080");
        if (headless) opts.addArguments("--headless=new");
        return new ChromeDriver(opts);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions opts = new FirefoxOptions();
        if (headless) opts.addArguments("--headless");
        return new FirefoxDriver(opts);
    }

    private static WebDriver createEdgeDriver(boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions opts = new EdgeOptions();
        if (headless) opts.addArguments("--headless=new");
        return new EdgeDriver(opts);
    }
}

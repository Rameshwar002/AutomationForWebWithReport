package com.orangehrm.base;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverManager;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.lang.reflect.Method;

/**
 * BaseTest — parent for all test classes.
 *
 * Responsibilities:
 *  - Launch & quit browser around each @Test method (thread-safe via DriverManager)
 *  - Navigate to base URL
 *  - Provide helper to get a logged-in DashboardPage
 */
public class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);
    protected final ConfigReader config = ConfigReader.getInstance();

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        log.info("──────────────────────────────────────────");
        log.info("SETUP  ▶ Test: {}", method.getName());
        log.info("──────────────────────────────────────────");

        DriverManager.initDriver();
        DriverManager.getDriver().get(config.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(Method method) {
        log.info("──────────────────────────────────────────");
        log.info("TEARDOWN ◀ Test: {}", method.getName());
        log.info("──────────────────────────────────────────");
        DriverManager.quitDriver();
    }

    protected LoginPage getLoginPage() {
        return new LoginPage();
    }

    protected DashboardPage loginAsAdmin() {
        log.info("Logging in as admin (test pre-condition)");
        return new LoginPage().loginAs(
                config.getValidUsername(),
                config.getValidPassword()
        );
    }
}

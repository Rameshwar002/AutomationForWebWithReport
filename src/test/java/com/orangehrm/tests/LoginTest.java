package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.constants.AppConstants;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ExcelUtils;
import org.assertj.core.api.SoftAssertions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * LoginTest — covers all login scenarios for OrangeHRM.
 *
 * Test cases:
 *  TC_LGN_001  Valid login redirects to dashboard
 *  TC_LGN_002  Invalid credentials shows error message
 *  TC_LGN_003  Empty username shows required validation
 *  TC_LGN_004  Empty password shows required validation
 *  TC_LGN_005  Data-driven login with Excel test data
 *  TC_LGN_006  Login page UI elements are visible
 *  TC_LGN_007  Successful logout returns to login page
 */
public class LoginTest extends BaseTest {
    @Test(groups = {"smoke", "regression"},
          description = "Valid credentials should redirect to dashboard")
    public void TC_LGN_001_validLoginRedirectsToDashboard() {
        log.info("TC_LGN_001: Valid login test");

        LoginPage loginPage = getLoginPage();
        Assert.assertTrue(loginPage.isPageLoaded(),
                "Login page should be loaded before attempting login");

        DashboardPage dashboard = loginPage.loginAs(
                config.getValidUsername(),
                config.getValidPassword()
        );

        Assert.assertTrue(dashboard.isPageLoaded(),
                "Dashboard should be loaded after successful login");
        Assert.assertTrue(dashboard.getCurrentUrl()
                .contains(AppConstants.DASHBOARD_URL_PATH),
                "URL should contain dashboard path after login");

        log.info("TC_LGN_001 PASSED — redirected to: {}", dashboard.getCurrentUrl());
    }

    @Test(groups = {"smoke", "regression"},
          description = "Invalid credentials should display error message")
    public void TC_LGN_002_invalidCredentialsShowsError() {
        log.info("TC_LGN_002: Invalid credentials test");

        LoginPage loginPage = getLoginPage();
        loginPage.loginAs(
                config.getInvalidUsername(),
                config.getInvalidPassword()
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should appear for invalid credentials");
        Assert.assertEquals(loginPage.getErrorMessage(),
                AppConstants.INVALID_CREDS_MSG,
                "Error text should match expected message");

        log.info("TC_LGN_002 PASSED — error message: {}", loginPage.getErrorMessage());
    }

    @Test(groups = {"regression"},
          description = "Empty username field should show Required validation")
    public void TC_LGN_003_emptyUsernameShowsValidation() {
        log.info("TC_LGN_003: Empty username validation test");

        LoginPage loginPage = getLoginPage();
        // Leave username blank, only enter password
        loginPage.enterPassword("somepassword").clickLogin();

        String fieldError = loginPage.getUsernameFieldError();
        Assert.assertEquals(fieldError, AppConstants.REQUIRED_FIELD_MSG,
                "Username field should show 'Required' when empty");

        log.info("TC_LGN_003 PASSED — field error: {}", fieldError);
    }

    @Test(groups = {"regression"},
          description = "Empty password field should show Required validation")
    public void TC_LGN_004_emptyPasswordShowsValidation() {
        log.info("TC_LGN_004: Empty password validation test");

        LoginPage loginPage = getLoginPage();
        // Leave password blank, only enter username
        loginPage.enterUsername("Admin").clickLogin();

        String fieldError = loginPage.getPasswordFieldError();
        Assert.assertEquals(fieldError, AppConstants.REQUIRED_FIELD_MSG,
                "Password field should show 'Required' when empty");

        log.info("TC_LGN_004 PASSED — field error: {}", fieldError);
    }

    @DataProvider(name = "loginDataExcel")
    public Object[][] getLoginDataFromExcel() {
        return ExcelUtils.getTestData(
                AppConstants.EXCEL_DATA_PATH,
                AppConstants.LOGIN_SHEET
        );
        // Excel columns: username | password | expectedResult | expectedMessage
    }

    @Test(groups = {"regression"},
          dataProvider = "loginDataExcel",
          description = "Data-driven login test from Excel")
    public void TC_LGN_005_dataDrivenLogin(String username,
                                            String password,
                                            String expectedResult,
                                            String expectedMessage) {
        log.info("TC_LGN_005: Data-driven login — user={}, expected={}",
                username, expectedResult);

        LoginPage loginPage = getLoginPage();
        loginPage.loginAs(username, password);

        if ("PASS".equalsIgnoreCase(expectedResult)) {
            DashboardPage dashboard = new DashboardPage();
            Assert.assertTrue(dashboard.isPageLoaded(),
                    "Dashboard should load for valid credentials");
        } else {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should appear for invalid credentials");
            Assert.assertTrue(
                    loginPage.getErrorMessage().contains(expectedMessage),
                    "Error message should match: " + expectedMessage);
        }
    }

    @Test(groups = {"smoke"},
          description = "Login page UI elements should all be visible")
    public void TC_LGN_006_loginPageUIElements() {
        log.info("TC_LGN_006: Login page UI verification");

        LoginPage loginPage = getLoginPage();

        // Use SoftAssertions to collect all failures at once
        SoftAssertions soft = new SoftAssertions();
        soft.assertThat(loginPage.isPageLoaded())
                .as("Login page should be loaded")
                .isTrue();
        soft.assertThat(loginPage.isLogoDisplayed())
                .as("OrangeHRM logo should be visible")
                .isTrue();
        soft.assertThat(loginPage.isLoginButtonEnabled())
                .as("Login button should be enabled")
                .isTrue();
        soft.assertThat(loginPage.getPageTitle())
                .as("Page title should match")
                .isEqualTo(AppConstants.LOGIN_PAGE_TITLE);
        soft.assertAll();

        log.info("TC_LGN_006 PASSED — all UI elements verified");
    }

    @Test(groups = {"smoke", "regression"},
          description = "Logout from dashboard should return to login page")
    public void TC_LGN_007_logoutReturnsToLoginPage() {
        log.info("TC_LGN_007: Logout test");

        // Pre-condition: Login first
        DashboardPage dashboard = loginAsAdmin();
        Assert.assertTrue(dashboard.isPageLoaded(), "Should be on dashboard");

        // Action: Logout
        LoginPage loginPage = dashboard.logout();

        // Assert: Back on login page
        Assert.assertTrue(loginPage.isPageLoaded(),
                "Should be back on login page after logout");
        Assert.assertTrue(loginPage.getCurrentUrl()
                .contains(AppConstants.LOGIN_URL_PATH),
                "URL should contain login path after logout");

        log.info("TC_LGN_007 PASSED — logged out successfully");
    }
}

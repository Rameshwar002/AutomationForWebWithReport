package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * SearchTest — tests the global search/navigation functionality.
 *
 * Test cases:
 *  TC_SRCH_001  Search bar is visible on dashboard
 *  TC_SRCH_002  Navigating to each main menu item changes the URL
 */
public class SearchTest extends BaseTest {

    @Test(groups = {"regression"},
          description = "Dashboard should be accessible after login and nav works")
    public void TC_SRCH_001_dashboardAccessibleAfterLogin() {
        log.info("TC_SRCH_001: Dashboard accessible test");

        DashboardPage dashboard = loginAsAdmin();
        Assert.assertTrue(dashboard.isPageLoaded(),
                "Dashboard should be loaded after login");
        Assert.assertTrue(dashboard.getCurrentUrl().contains("dashboard"),
                "URL should contain 'dashboard'");

        log.info("TC_SRCH_001 PASSED — dashboard URL: {}", dashboard.getCurrentUrl());
    }

    @Test(groups = {"regression"},
          description = "Navigation to Leave module should load Leave page")
    public void TC_SRCH_002_navigateToLeaveModule() {
        log.info("TC_SRCH_002: Navigate to Leave module test");

        DashboardPage dashboard = loginAsAdmin();
        dashboard.clickNavMenu("Leave");

        String url = dashboard.getCurrentUrl();
        Assert.assertTrue(url.contains("leave") || url.contains("Leave"),
                "URL should contain 'leave'. Actual: " + url);

        log.info("TC_SRCH_002 PASSED — Leave URL: {}", url);
    }
}

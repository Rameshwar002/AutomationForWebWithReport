package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.constants.AppConstants;
import com.orangehrm.pages.DashboardPage;
import org.assertj.core.api.SoftAssertions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DashboardTest — validates dashboard page after successful login.
 *
 * Test cases:
 *  TC_DASH_001  Dashboard loads with correct header
 *  TC_DASH_002  All expected navigation menu items are present
 *  TC_DASH_003  Logged-in username is displayed in top bar
 *  TC_DASH_004  Dashboard widgets/cards are rendered
 *  TC_DASH_005  Navigate to Admin module from dashboard
 *  TC_DASH_006  Navigate to My Info module from dashboard
 */
public class DashboardTest extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "Dashboard should load with correct header after login")
    public void TC_DASH_001_dashboardLoadsWithCorrectHeader() {
        log.info("TC_DASH_001: Dashboard header verification");

        DashboardPage dashboard = loginAsAdmin();

        Assert.assertTrue(dashboard.isPageLoaded(),
                "Dashboard page should be fully loaded");
        Assert.assertTrue(dashboard.isDashboardHeaderVisible(),
                "Dashboard header should be visible");

        String header = dashboard.getPageHeader();
        Assert.assertEquals(header, "Dashboard",
                "Dashboard header text should be 'Dashboard'");

        log.info("TC_DASH_001 PASSED — header: {}", header);
    }

    @Test(groups = {"regression"},
          description = "All expected navigation menu items should be present")
    public void TC_DASH_002_allNavMenuItemsPresent() {
        log.info("TC_DASH_002: Navigation menu items verification");

        DashboardPage dashboard = loginAsAdmin();
        List<String> menuItems = dashboard.getNavMenuItems();

        log.info("Found {} menu items: {}", menuItems.size(), menuItems);

        SoftAssertions soft = new SoftAssertions();
        soft.assertThat(menuItems)
                .as("Navigation should contain Admin")
                .anyMatch(item -> item.contains(AppConstants.MENU_ADMIN));
        soft.assertThat(menuItems)
                .as("Navigation should contain Dashboard")
                .anyMatch(item -> item.contains(AppConstants.MENU_DASHBOARD));
        soft.assertThat(menuItems)
                .as("Navigation should contain My Info")
                .anyMatch(item -> item.contains(AppConstants.MENU_MY_INFO));
        soft.assertThat(menuItems)
                .as("Navigation should contain PIM")
                .anyMatch(item -> item.contains(AppConstants.MENU_PIM));
        soft.assertThat(menuItems)
                .as("Navigation should contain Leave")
                .anyMatch(item -> item.contains(AppConstants.MENU_LEAVE));
        soft.assertAll();

        log.info("TC_DASH_002 PASSED — all expected menu items found");
    }

    @Test(groups = {"smoke", "regression"},
          description = "Logged-in username should be visible in the top bar")
    public void TC_DASH_003_loggedInUsernameVisible() {
        log.info("TC_DASH_003: Username display verification");

        DashboardPage dashboard = loginAsAdmin();

        Assert.assertTrue(dashboard.isUserDropdownVisible(),
                "User dropdown should be visible");

        String displayedName = dashboard.getLoggedInUsername();
        Assert.assertFalse(displayedName.isBlank(),
                "Displayed username should not be blank");

        log.info("TC_DASH_003 PASSED — displayed user: {}", displayedName);
    }

    @Test(groups = {"regression"},
          description = "Dashboard should render at least one widget card")
    public void TC_DASH_004_dashboardWidgetsRendered() {
        log.info("TC_DASH_004: Dashboard widgets verification");

        DashboardPage dashboard = loginAsAdmin();
        int widgetCount = dashboard.getDashboardWidgetCount();

        log.info("Dashboard widget count: {}", widgetCount);
        Assert.assertTrue(widgetCount > 0,
                "Dashboard should have at least 1 widget. Found: " + widgetCount);

        log.info("TC_DASH_004 PASSED — {} widgets found", widgetCount);
    }

    @Test(groups = {"regression"},
          description = "Clicking Admin menu should navigate to Admin module")
    public void TC_DASH_005_navigateToAdminModule() {
        log.info("TC_DASH_005: Navigate to Admin module");

        DashboardPage dashboard = loginAsAdmin();
        dashboard.clickNavMenu(AppConstants.MENU_ADMIN);

        Assert.assertTrue(
                dashboard.getCurrentUrl().contains("viewSystemUsers")
                || dashboard.getCurrentUrl().contains("admin"),
                "URL should contain admin path. Actual: " + dashboard.getCurrentUrl()
        );

        log.info("TC_DASH_005 PASSED — navigated to: {}", dashboard.getCurrentUrl());
    }

    @Test(groups = {"regression"},
          description = "Clicking My Info menu should navigate to My Info page")
    public void TC_DASH_006_navigateToMyInfoModule() {
        log.info("TC_DASH_006: Navigate to My Info module");

        DashboardPage dashboard = loginAsAdmin();
        dashboard.clickNavMenu(AppConstants.MENU_MY_INFO);

        Assert.assertTrue(
                dashboard.getCurrentUrl().contains(AppConstants.MY_INFO_URL_PATH),
                "URL should contain My Info path. Actual: " + dashboard.getCurrentUrl()
        );

        log.info("TC_DASH_006 PASSED — navigated to: {}", dashboard.getCurrentUrl());
    }
}

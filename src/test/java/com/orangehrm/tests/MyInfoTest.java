package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.constants.AppConstants;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.MyInfoPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * MyInfoTest — validates the My Info (Employee Profile) page.
 *
 * Test cases:
 *  TC_INFO_001  My Info page loads with correct header
 *  TC_INFO_002  Employee first and last name fields are pre-populated
 *  TC_INFO_003  URL contains expected path after navigation
 */
public class MyInfoTest extends BaseTest {

    @Test(groups = {"regression"},
          description = "My Info page should load with correct header after navigation")
    public void TC_INFO_001_myInfoPageLoadsCorrectly() {
        log.info("TC_INFO_001: My Info page load verification");

        DashboardPage dashboard = loginAsAdmin();
        dashboard.clickNavMenu(AppConstants.MENU_MY_INFO);

        MyInfoPage myInfo = new MyInfoPage();
        Assert.assertTrue(myInfo.isPageLoaded(),
                "My Info page should be fully loaded");

        String header = myInfo.getPageHeader();
        log.info("TC_INFO_001 PASSED — page header: {}", header);
    }

    @Test(groups = {"regression"},
          description = "First name and last name should be pre-populated for admin")
    public void TC_INFO_002_nameFieldsPrePopulated() {
        log.info("TC_INFO_002: Name fields pre-populated verification");

        DashboardPage dashboard = loginAsAdmin();
        dashboard.clickNavMenu(AppConstants.MENU_MY_INFO);

        MyInfoPage myInfo = new MyInfoPage();
        Assert.assertTrue(myInfo.isPageLoaded());

        String firstName = myInfo.getFirstName();
        String lastName  = myInfo.getLastName();

        log.info("First Name: {}, Last Name: {}", firstName, lastName);

        Assert.assertFalse(firstName.isBlank(),
                "First name should not be blank for admin user");
        Assert.assertFalse(lastName.isBlank(),
                "Last name should not be blank for admin user");

        log.info("TC_INFO_002 PASSED — Name: {} {}", firstName, lastName);
    }

    @Test(groups = {"regression"},
          description = "My Info URL should contain the expected path")
    public void TC_INFO_003_myInfoUrlIsCorrect() {
        log.info("TC_INFO_003: My Info URL verification");

        DashboardPage dashboard = loginAsAdmin();
        dashboard.clickNavMenu(AppConstants.MENU_MY_INFO);

        MyInfoPage myInfo = new MyInfoPage();
        String currentUrl = myInfo.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains(AppConstants.MY_INFO_URL_PATH),
                "URL should contain '" + AppConstants.MY_INFO_URL_PATH
                + "'. Actual: " + currentUrl);

        log.info("TC_INFO_003 PASSED — URL: {}", currentUrl);
    }
}

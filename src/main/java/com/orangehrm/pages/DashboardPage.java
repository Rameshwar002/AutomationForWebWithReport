package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DashboardPage — Page Object for the main dashboard after login.
 *
 * URL: /web/index.php/dashboard/index
 */
public class DashboardPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(css = ".oxd-userdropdown-name")
    private WebElement userDropdownName;

    @FindBy(css = ".oxd-userdropdown-tab")
    private WebElement userDropdown;

    @FindBy(xpath = "//ul[@class='oxd-userdropdown-menu']//a[text()='Logout']")
    private WebElement logoutLink;


    private static final By NAV_MENU_ITEMS =
            By.cssSelector(".oxd-nav-item");


    private static final By DASHBOARD_WIDGETS =
            By.cssSelector(".oxd-grid-item");

    @FindBy(css = ".oxd-topbar-body-nav-search input")
    private WebElement searchBox;

    private static final By SPINNER =
            By.cssSelector(".oxd-loading-spinner");


    public LoginPage logout() {
        log.info("Logging out");
        click(userDropdown);
        WaitUtils.waitForClickable(logoutLink).click();
        return new LoginPage();
    }


    public DashboardPage clickNavMenu(String menuName) {
        log.info("Clicking nav menu: {}", menuName);
        By menuLocator = By.xpath(
                "//span[contains(@class,'oxd-main-menu-item--name')" +
                " and normalize-space()='" + menuName + "']");
        WaitUtils.waitForSpinnerToDisappear(SPINNER);
        click(menuLocator);
        return this;
    }


    public DashboardPage search(String query) {
        log.info("Searching for: {}", query);
        click(searchBox);
        type(searchBox, query);
        pressEnter(searchBox);
        return this;
    }


    public String getPageHeader() {
        WaitUtils.waitForSpinnerToDisappear(SPINNER);
        return getText(pageHeader);
    }

    public String getLoggedInUsername() {
        return getText(userDropdownName);
    }

    public List<String> getNavMenuItems() {
        List<WebElement> items = driver().findElements(NAV_MENU_ITEMS);
        return items.stream()
                .map(el -> el.getText().trim())
                .filter(t -> !t.isBlank())
                .collect(Collectors.toList());
    }

    public int getDashboardWidgetCount() {
        WaitUtils.waitForSpinnerToDisappear(SPINNER);
        return driver().findElements(DASHBOARD_WIDGETS).size();
    }

    public boolean isUserDropdownVisible() {
        return isDisplayed(By.cssSelector(".oxd-userdropdown-tab"));
    }

    public boolean isDashboardHeaderVisible() {
        return isDisplayed(By.cssSelector(".oxd-topbar-header-breadcrumb h6"));
    }

    @Override
    public boolean isPageLoaded() {
        try {
            WaitUtils.waitForUrlContains("dashboard");
            return userDropdown.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * MyInfoPage — Page Object for the "My Info" employee profile page.
 *
 * URL: /web/index.php/pim/viewMyDetails
 */
public class MyInfoPage extends BasePage {


    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "middleName")
    private WebElement middleNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    private static final By SUCCESS_TOAST =
            By.cssSelector(".oxd-toast-content--success");

    private static final By PERSONAL_DETAILS_TAB =
            By.xpath("//a[normalize-space()='Personal Details']");
    private static final By CONTACT_DETAILS_TAB =
            By.xpath("//a[normalize-space()='Contact Details']");
    private static final By EMERGENCY_CONTACTS_TAB =
            By.xpath("//a[normalize-space()='Emergency Contacts']");


    private static final By SPINNER =
            By.cssSelector(".oxd-loading-spinner");

    public MyInfoPage clickPersonalDetailsTab() {
        WaitUtils.waitForSpinnerToDisappear(SPINNER);
        click(PERSONAL_DETAILS_TAB);
        return this;
    }

    public MyInfoPage clickContactDetailsTab() {
        click(CONTACT_DETAILS_TAB);
        return this;
    }

    public MyInfoPage enterFirstName(String firstName) {
        type(firstNameInput, firstName);
        return this;
    }

    public MyInfoPage enterMiddleName(String middleName) {
        type(middleNameInput, middleName);
        return this;
    }

    public MyInfoPage enterLastName(String lastName) {
        type(lastNameInput, lastName);
        return this;
    }

    public MyInfoPage clickSave() {
        scrollToElement(saveButton);
        click(saveButton);
        return this;
    }


    public String getFirstName() {
        return firstNameInput.getAttribute("value");
    }

    public String getLastName() {
        return lastNameInput.getAttribute("value");
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public boolean isSuccessToastDisplayed() {
        try {
            WaitUtils.waitForVisible(SUCCESS_TOAST);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessToastMessage() {
        return WaitUtils.waitForVisible(SUCCESS_TOAST).getText().trim();
    }


    @Override
    public boolean isPageLoaded() {
        try {
            WaitUtils.waitForUrlContains("viewMyDetails");
            WaitUtils.waitForSpinnerToDisappear(SPINNER);
            return firstNameInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

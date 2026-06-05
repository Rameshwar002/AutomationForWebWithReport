package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage — Page Object for https://opensource-demo.orangehrmlive.com/
 *
 * URL: /web/index.php/auth/login
 */
public class LoginPage extends BasePage {


    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = ".oxd-alert-content-text")
    private WebElement errorMessage;

    @FindBy(css = ".oxd-text--h5")
    private WebElement loginTitle;

    @FindBy(css = ".orangehrm-login-branding img")
    private WebElement logo;

    private static final By USERNAME_ERROR =
            By.xpath("(//span[contains(@class,'oxd-input-field-error-message')])[1]");
    private static final By PASSWORD_ERROR =
            By.xpath("(//span[contains(@class,'oxd-input-field-error-message')])[2]");


    public DashboardPage loginAs(String username, String password) {
        log.info("Logging in as: {}", username);
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new DashboardPage();
    }

    public LoginPage enterUsername(String username) {
        log.debug("Entering username: {}", username);
        type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        log.debug("Entering password");
        type(passwordInput, password);
        return this;
    }

    public LoginPage clickLogin() {
        log.debug("Clicking login button");
        click(loginButton);
        return this;
    }

    public LoginPage clearUsername() {
        usernameInput.clear();
        return this;
    }

    public LoginPage clearPassword() {
        passwordInput.clear();
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public String getLoginTitle() {
        return getText(loginTitle);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(By.cssSelector(".oxd-alert-content-text"));
    }

    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }

    public boolean isLoginButtonEnabled() {
        return isEnabled(loginButton);
    }

    public String getUsernameFieldError() {
        return WaitUtils.waitForVisible(USERNAME_ERROR).getText().trim();
    }

    public String getPasswordFieldError() {
        return WaitUtils.waitForVisible(PASSWORD_ERROR).getText().trim();
    }


    @Override
    public boolean isPageLoaded() {
        try {
            return loginButton.isDisplayed()
                && usernameInput.isDisplayed()
                && passwordInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

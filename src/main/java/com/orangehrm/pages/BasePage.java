package com.orangehrm.pages;

import com.orangehrm.driver.DriverManager;
import com.orangehrm.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(getClass());

    protected BasePage() {
        // Initialise @FindBy annotated WebElements for the subclass
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    protected void click(By locator) {
        log.debug("Click: {}", locator);
        WaitUtils.waitForClickable(locator).click();
    }

    protected void click(WebElement element) {
        log.debug("Click element: {}", element);
        WaitUtils.waitForClickable(element).click();
    }

    protected void type(By locator, String text) {
        log.debug("Type '{}' into: {}", text, locator);
        WebElement el = WaitUtils.waitForVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected void type(WebElement element, String text) {
        log.debug("Type '{}' into element", text);
        WaitUtils.waitForClickable(element).clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return WaitUtils.waitForVisible(locator).getText().trim();
    }

    protected String getText(WebElement element) {
        return element.getText().trim();
    }

    protected String getAttribute(By locator, String attr) {
        return WaitUtils.waitForPresence(locator).getAttribute(attr);
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver().findElement(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isEnabled(WebElement element) {
        return element.isEnabled();
    }


    protected void selectByVisibleText(By locator, String text) {
        new Select(WaitUtils.waitForVisible(locator)).selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        new Select(WaitUtils.waitForVisible(locator)).selectByValue(value);
    }

    protected void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        driver().get(url);
    }

    public String getCurrentUrl() {
        return driver().getCurrentUrl();
    }

    public String getPageTitle() {
        return driver().getTitle();
    }

    protected void jsClick(WebElement element) {
        log.debug("JS click on element");
        ((JavascriptExecutor) driver())
                .executeScript("arguments[0].click();", element);
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver())
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    protected void scrollToTop() {
        ((JavascriptExecutor) driver())
                .executeScript("window.scrollTo(0, 0);");
    }


    protected void hover(WebElement element) {
        new Actions(driver()).moveToElement(element).perform();
    }

    protected void pressEnter(WebElement element) {
        element.sendKeys(Keys.ENTER);
    }

    protected void pressEscape() {
        driver().findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
    }

    public abstract boolean isPageLoaded();
}

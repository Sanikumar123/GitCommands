package pages;

import driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUntils;

public class BasePage {
//base page
//base page
    protected WebDriver driver;

    public BasePage() {
        this.driver =  DriverFactory.getDriver();
    }

    protected void click(WebElement element) {

        WaitUntils.waitForElementClickable(driver,element);
    }

    protected void type(WebElement element, String text) {

        WebElement webElement =
                WaitUntils.waitForElementVisible(driver,element);

        webElement.clear();
        webElement.sendKeys(text);
    }

    protected String getText(WebElement element) {

        return WaitUntils.waitForElementVisible(driver,element)
                .getText();
    }

    protected boolean isDisplayed(WebElement element) {

        return WaitUntils.waitForElementVisible(driver, element)
                .isDisplayed();
    }
}
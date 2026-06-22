package tests;

import base.BaseTest;
import driver.DriverFactory;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginTest extends BaseTest {

    private static final Logger logger =
            LogManager.getLogger(LoginTest.class);

    @Test
    public void verifyLoginPageTitle() {

        String title =  DriverFactory.getDriver().getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.length() >0, "Title should not be empty");
        logger.info("Title is not empty");
    }

    @Test
    public void verifyLogoDisplayed() {

        boolean isDisplayed =  DriverFactory.getDriver().findElement(By.xpath("//img[@alt='Poco Electro']")).isDisplayed();

        Assert.assertTrue(isDisplayed, "Logo should be displayed");
        logger.info("Logo displayed");
    }

}

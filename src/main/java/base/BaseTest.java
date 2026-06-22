package base;

import driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseTest {

    private static final Logger logger =
            LogManager.getLogger(BaseTest.class);



    @BeforeMethod
    public void setup()
    {
        String browser =  ConfigReader.getProperty("browser");
       String url =  ConfigReader.getProperty("url");
       DriverFactory.initDriver(browser);
       logger.info("Browser launched");
        DriverFactory.getDriver().get(url);
        logger.info("URL opened");
    }

    @AfterMethod
    public void quit()
    {
        DriverFactory.quitDriver();
        logger.info("Session closed");
    }



}

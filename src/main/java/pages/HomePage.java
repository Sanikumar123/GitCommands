package pages;

import driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUntils;

public class HomePage extends BasePage {

    private WebDriver driver;

    public HomePage()
    {
        super();
        this.driver= DriverFactory.getDriver();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//span[normalize-space()='Home']")
    WebElement homeLink;

    //reusable methods
    public void validateHomeLink()
    {
        isDisplayed(homeLink);

    }


}

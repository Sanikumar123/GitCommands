package pages;

import driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    private WebDriver driver;

    public LoginPage()
    {
        super();
        this.driver= DriverFactory.getDriver();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//img[@alt='Poco Electro']")
    WebElement logo;
    @FindBy(xpath="//input[@id='input-email']")
    WebElement username;
    @FindBy(xpath="//input[@id='input-password']")
    WebElement password;
    @FindBy(xpath="//*[@value='Login']")
    WebElement login_btn;


    //reusable methods
    public void login(String user,String pass)
    {

        type(username,user);
        type(password,pass);
        click(login_btn);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

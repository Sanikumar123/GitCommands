package pages;

import driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage extends BasePage {

    private WebDriver driver;
    WebDriverWait wait;

    public RegisterPage()
    {
        super();
        this.driver =  DriverFactory.getDriver();
        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath="//a[contains(text(),'Register')]")
    WebElement registerLink;

    @FindBy(xpath="//input[@id='input-firstname']")
    WebElement firstName;

    @FindBy(xpath="//input[@id='input-lastname']")
    WebElement lastName;

    @FindBy(xpath="//input[@id='input-email']")
    WebElement email;

    @FindBy(xpath="//input[@id='input-telephone']")
    WebElement mobile;

    @FindBy(xpath="//input[@id='input-password']")
    WebElement password;

    @FindBy(xpath="//input[@id='input-confirm']")
    WebElement confirmPassword;

    // reusable methods
    public void register(String fname, String last,
                         String mail, String tel,
                         String pass, String confirmpass)
    {


        click(registerLink);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        type(firstName,fname);
        type(lastName,last);
        type(email,mail);
        type(mobile,tel);
        type(password,pass);
        type(confirmPassword,confirmpass);
    }
}
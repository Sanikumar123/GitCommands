package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;

public class HomeTest extends BaseTest {
    LoginPage login;
    HomePage home;

    @Test()
    public void validateHomepageTitle()
    {
        login = new LoginPage();
        login.login(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));
        home = new HomePage();
        home.validateHomeLink();

    }
}

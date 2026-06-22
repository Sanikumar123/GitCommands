package tests;

import base.BaseTest;
import dataproviders.RegisterDataProvider;
import org.testng.annotations.Test;
import pages.RegisterPage;

import java.util.HashMap;

public class RegisterTest extends BaseTest {

    RegisterPage register = new RegisterPage();
    @Test(dataProvider = "register", dataProviderClass = RegisterDataProvider.class)
    public void registerUser(HashMap<String,String> map)
    {
        RegisterPage register = new RegisterPage();
        register.register(map.get("first"),map.get("last"),
                map.get("mail"),map.get("mobile"),
                map.get("password"), map.get("confirm")
        );
    }
}

package dataproviders;

import org.testng.annotations.DataProvider;
import utils.ExcelUtils;

public class RegisterDataProvider {

    @DataProvider(name="register")
    public Object[][] getData()
    {

        Object[][] data = ExcelUtils.getTestData(System.getProperty("user.dir")+"/src/main/resources/testdata/register.xlsx","Login");
        return data;
    }
}

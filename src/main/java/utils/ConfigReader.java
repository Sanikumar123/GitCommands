package utils;

import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;
    private static FileInputStream fin;

    static {
        try {

            String env = System.getProperty("env");
            if(env==null)
            {
                env="qa";
            }
            fin = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config/"+env+".properties");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        prop = new Properties();
        try {
            prop.load(fin);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(String key)
    {
       return  prop.getProperty(key);
    }

}

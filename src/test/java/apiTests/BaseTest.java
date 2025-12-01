package apiTests;

import io.restassured.RestAssured;
import java.io.FileInputStream;
import java.util.Properties;

public class BaseTest {

    public BaseTest() {
        loadConfig();
    }

    private void loadConfig() {
        try {
            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
            String baseUrl = prop.getProperty("base.url");
            RestAssured.baseURI = baseUrl;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.xml.sax.SAXException;
import utilities.Utilities;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {


    protected WebDriver driver;

    @BeforeClass
    public void setup() throws ParserConfigurationException, IOException, SAXException {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);


        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        String url = Utilities.getData("URL");
        driver.get(url);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }


    @AfterClass
    public void tearDown() {
        driver.quit();
    }


}








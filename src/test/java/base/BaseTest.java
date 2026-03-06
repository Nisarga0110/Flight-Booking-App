package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://Google.com");
        System.out.println("Title:"+ driver.getTitle());
        driver.manage().window().maximize();
        driver.get("https://blazedemo.com/");
        System.out.println("Title:"+ driver.getTitle());
    }

    @AfterMethod
    public void teardown() {

        driver.quit();
    }
}

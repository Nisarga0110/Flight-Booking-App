package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlightsPage {

    WebDriver driver;

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    By chooseFlight = By.xpath("/html/body/div[2]/table/tbody/tr[2]/td[1]/input");

    public void selectFlight() throws InterruptedException {
        driver.findElement(chooseFlight).click();
        Thread.sleep(1000);
    }
}

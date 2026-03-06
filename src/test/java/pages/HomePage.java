package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By fromCity = By.name("fromPort");
    By toCity = By.name("toPort");
    By findFlights = By.cssSelector("input[type='submit']");

    public void selectCities() throws InterruptedException {

        Select from = new Select(driver.findElement(fromCity));
        from.selectByVisibleText("Boston");
        Thread.sleep(500);

        Select to = new Select(driver.findElement(toCity));
        to.selectByIndex(2);
        Thread.sleep(500);
    }

    public void clickFindFlights() {
        driver.findElement(findFlights).click();
    }
}

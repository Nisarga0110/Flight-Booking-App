package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterPassengerDetails() throws InterruptedException {

        driver.findElement(By.id("inputName")).sendKeys("Nisarga");
        Thread.sleep(1000);
        driver.findElement(By.id("address")).sendKeys("Snpet 5th cross");
        Thread.sleep(1000);
        driver.findElement(By.id("city")).sendKeys("Ballari");
        Thread.sleep(1000);
        driver.findElement(By.id("state")).sendKeys("Karnataka");
        Thread.sleep(1000);
        driver.findElement(By.id("zipCode")).sendKeys("583101");
        Thread.sleep(1000);
        
        WebElement cardType = driver.findElement(By.id("cardType"));
        Select CT = new Select(cardType);
        CT.selectByVisibleText("Visa");
        Thread.sleep(1000);
        
        
        driver.findElement(By.id("creditCardNumber")).sendKeys("7894561231023596");
        Thread.sleep(1000);
        
        driver.findElement(By.id("creditCardMonth")).clear();
        driver.findElement(By.id("creditCardMonth")).sendKeys("10");
        Thread.sleep(1000);
        
        driver.findElement(By.id("creditCardYear")).clear();
        driver.findElement(By.id("creditCardYear")).sendKeys("2028");
        Thread.sleep(1000);
        
        driver.findElement(By.id("nameOnCard")).sendKeys("Nisarga achar");
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }
}

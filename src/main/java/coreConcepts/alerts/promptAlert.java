package coreConcepts.alerts;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class promptAlert {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement promptAlert = driver.findElement(By.xpath("//button[@id='promptBtn']"));

        JavascriptExecutor js = ((JavascriptExecutor)driver);
        js.executeScript("arguments[0].scrollIntoView(true);",promptAlert);

        promptAlert.click();
        Alert alt = driver.switchTo().alert();

        System.out.println(alt.getText());
        alt.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        alt.sendKeys(Keys.chord(Keys.DELETE));
        Thread.sleep(2000);
        alt.sendKeys("Mandakini Kale");
        Thread.sleep(5000);
        alt.accept();

        Thread.sleep(1000);
        driver.quit();
    }
}

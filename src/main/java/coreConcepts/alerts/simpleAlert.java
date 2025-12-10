package coreConcepts.alerts;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class simpleAlert {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement simpleAlert = driver.findElement(By.xpath("//button[@id='alertBtn']"));

        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true);",simpleAlert);
        simpleAlert.click();

        Alert alt = driver.switchTo().alert();

        System.out.println(alt.getText());
        driver.quit();
    }
}

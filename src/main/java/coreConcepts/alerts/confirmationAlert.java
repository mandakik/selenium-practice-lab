package coreConcepts.alerts;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class confirmationAlert {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement confirmationAltBtn = driver.findElement(By.xpath("//button[@id='confirmBtn']"));

        JavascriptExecutor js = ((JavascriptExecutor)driver);
        js.executeScript("arguments[0].scrollIntoView(true)", confirmationAltBtn);

        Thread.sleep(1000);
        confirmationAltBtn.click();

            Alert alt = driver.switchTo().alert();
        System.out.println(alt.getText());

        alt.dismiss();
        //alt.accept(); //to accept
        Thread.sleep(2000);

        driver.quit();
    }
}

package coreConcepts.Elements;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class textBox {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://demoqa.com/text-box");

        WebElement fullName = driver.findElement(By.xpath("//input[@id='userName']"));
        fullName.sendKeys("Mandakini");

        driver.findElement(By.id("userEmail")).sendKeys("abc@gmail.com");
        driver.findElement(By.id("currentAddress")).sendKeys("hduiakjsxndbjdsk /n iuhdiwqohdnsjkdcbgfueisjndsbchsjgdhuqijks" +
                "dbehjsbdewujkcnmejdsmnc" +
                "hdewikjdnksm,ksmn");


        WebElement submitBtn = driver.findElement(By.xpath("//button[contains(text(),'Submit')]"));

        JavascriptExecutor js = ((JavascriptExecutor)driver);
        js.executeScript("arguments[0].scrollIntoView(true);",submitBtn);

        submitBtn.click();

        Thread.sleep(2000);

        driver.quit();

    }
}

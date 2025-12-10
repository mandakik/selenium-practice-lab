package coreConcepts.Elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class checkbox {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://demoqa.com/checkbox");

        WebElement expandBtn = driver.findElement(By.xpath("//button[@class='rct-collapse rct-collapse-btn']"));
        expandBtn.click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='tree-node-desktop']")).click();
        Thread.sleep(2000);
    }
}

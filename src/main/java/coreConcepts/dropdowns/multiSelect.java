package coreConcepts.dropdowns;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class multiSelect {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://demoqa.com/select-menu");

        WebElement dropDownEle = driver.findElement(By.xpath("//input[@id='react-select-4-input']"));

        JavascriptExecutor js =((JavascriptExecutor)driver);
        js.executeScript("arguments[0].scrollIntoView(true);",dropDownEle);

        dropDownEle.sendKeys("Green");
        dropDownEle.sendKeys(Keys.ENTER);
        dropDownEle.sendKeys("Black");
        dropDownEle.sendKeys(Keys.ENTER);
        dropDownEle.sendKeys("Red");
        dropDownEle.sendKeys(Keys.ENTER);

        Thread.sleep(2000);

        driver.quit();
    }
}

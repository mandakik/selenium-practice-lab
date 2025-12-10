package coreConcepts.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class regularMultiSelect {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://demoqa.com/select-menu");

        WebElement dropDownEle = driver.findElement(By.xpath("//select[@name='cars']"));

        JavascriptExecutor js = ((JavascriptExecutor)driver);
        js.executeScript("arguments[0].scrollIntoView(true);",dropDownEle);
        Select dropDown = new Select(dropDownEle);
        dropDown.selectByValue("volvo");
        dropDown.selectByIndex(2);
        dropDown.selectByVisibleText("Audi");

        Thread.sleep(2000);
        driver.quit();
    }
}

package coreConcepts.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class bootstrapDropdowns {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        driver.get("https://demoqa.com/select-menu");
WebElement selectOptionDrop = driver.findElement(By.xpath("//input[@id='react-select-2-input']"));

selectOptionDrop.sendKeys("Group 1, option 1");
selectOptionDrop.sendKeys(Keys.ENTER);

    WebElement selectOneDropdown = driver.findElement(By.xpath("//input[@id='react-select-3-input']"));
    selectOneDropdown.sendKeys("Mrs.");
    selectOneDropdown.sendKeys(Keys.ENTER);

    driver.quit();
    }
}

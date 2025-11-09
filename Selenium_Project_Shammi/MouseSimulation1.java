package SeleniumPackage;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseSimulation1 {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/electronics-big-bang-diwali-sale-store");

        // Corrected XPath for Electronics
        WebElement electro = driver.findElement(By.xpath("//*[text()='Electronics']"));

        // Mouse Simulation using Actions class
        Actions act = new Actions(driver);

        // Mouse Hover to Electronics
        Thread.sleep(3000);
        act.moveToElement(electro).build().perform();

        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='Realme']")).click();

        // Keyboard Operations
        Thread.sleep(3000);
        WebElement men = driver.findElement(By.xpath("//*[text()='Men']"));
        act.sendKeys(men, Keys.ENTER).build().perform();
        System.out.println("Men Option Clicked");

        // Right Click on Web Page
        Thread.sleep(3000);
        act.contextClick(electro).build().perform();

        driver.quit();
    }
}

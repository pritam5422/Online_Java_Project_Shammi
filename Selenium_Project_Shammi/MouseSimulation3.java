package SeleniumPackage;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseSimulation3 {
    public static void main(String[] args) throws Exception {

        // Set the property of Chrome browser and pass chromedriver path
        System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

        driver.get("https://jqueryui.com/draggable/");

        // Switch to frame
        driver.switchTo().frame(0);

        // Draggable Web Element
        WebElement drag = driver.findElement(By.id("draggable"));

        // Drag the element using Actions class
        Thread.sleep(3000);
        Actions act = new Actions(driver);
        act.dragAndDropBy(drag, 150, 80).build().perform();

        Thread.sleep(2000);
        driver.quit(); // Always close browser at the end
    }
}

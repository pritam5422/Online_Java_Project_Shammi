package SeleniumPackage;

import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopupHandling {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
                "E:\\Pritam\\Professional\\Application\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

        driver.get("https://demoqa.com/browser-windows");
        Thread.sleep(2000);

        // Step 1 - Tab Handling
        driver.findElement(By.id("tabButton")).click();

        Set<String> allWindowsId = driver.getWindowHandles();
        System.out.println("All Windows ID: " + allWindowsId);

        String parentWindow = driver.getWindowHandle();
        System.out.println("Parent Window ID: " + parentWindow);

        for (String windowId : allWindowsId) {
            driver.switchTo().window(windowId);

            if (windowId.equalsIgnoreCase(parentWindow)) {
                System.out.println("Parent Tab Title: " + driver.getTitle());
            } else {
                System.out.println("Child Tab URL: " + driver.getCurrentUrl());
                Thread.sleep(2000);
                driver.close(); // only close child tab
            }
        }

        // Switch back to parent window
        driver.switchTo().window(parentWindow);

        // Step 2 - Window Handling
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("document.getElementById('windowButton').click()");

        Set<String> allWindowsId2 = driver.getWindowHandles();
        System.out.println("All Windows ID (after windowButton): " + allWindowsId2);

        for (String window : allWindowsId2) {
            driver.switchTo().window(window);
            System.out.println("Window ID: " + window);
            System.out.println("Title: " + driver.getTitle());
            System.out.println("URL: " + driver.getCurrentUrl());
        }

        Thread.sleep(2000);
        driver.quit();
        System.out.println("Windows and Tabs handled successfully.");
    }
}

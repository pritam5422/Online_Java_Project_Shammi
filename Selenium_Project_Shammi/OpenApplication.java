package SeleniumPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class OpenApplication {

    public static void main(String[] args) throws InterruptedException {
        // Set the path to your ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");

        // Initialize the ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Open a website (optional)
        driver.get("https://www.google.com");

        // Optional: Print title of the opened page
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Page Url: " + driver.getCurrentUrl());
        Thread.sleep(2000);
        driver.manage().window().maximize();

        Thread.sleep(2000);
        driver.navigate().to("https://www.facebook.com");
        
        Thread.sleep(2000);
        driver.navigate().refresh();
        
        Thread.sleep(2000);
        driver.navigate().back();
        
        Thread.sleep(2000);
        driver.navigate().forward();
        // Close the browser
        Thread.sleep(2000);
        driver.quit();
    }
}

package SeleniumPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert1 {
	public static void main(String[ ] args) throws Exception {
		
			System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");

			WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts(). implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://demoqa.com/alerts");
		// Accept Alert - Using JavascriptExecutor
		Thread.sleep(3000);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("document.getElementById('confirmButton').click()");
		Thread. sleep(3000);
		String actualText = driver.switchTo().alert().getText();
		String expText = "Do you confirm action?";
		if (actualText. equalsIgnoreCase(expText) ) {
		System.out.println("Alert Text Verified");
		}
		driver.switchTo().alert().accept();
		System.out.println("Alert Accepted");
		// Dismiss Alert - Using JavascriptExecutor
		Thread.sleep(3000);
		jse.executeScript("document.getElementById('confirmButton' ).click()");
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		System.out. println("Alert Dismissed") ;
		driver.close();
		


	}

}

package SeleniumPackage;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUpDown {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.navigate().to("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//// JavascriptExecutor
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		
		// Scroll down using Javascript
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0, 500)");

		// Scroll up using Javascript
		Thread.sleep(3000);
		jse.executeScript("window.scrollBy(0,-500)");

	}
}

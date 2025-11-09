package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "E:\\\\Pritam\\\\Professional\\\\Application\\\\chromedriver.exe");
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("//https://www.smartcomputerindia.com/bmtsc/superadminloginpage.aspx");
		driver.manage().window().maximize();
		
		
		Thread.sleep(2000);
	driver.findElement(By.xpath("//*[@input='x']")).click();;

		
	}

}

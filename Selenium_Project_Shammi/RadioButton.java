package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");

		// Initialize the ChromeDriver
		WebDriver driver = new ChromeDriver();

		// Open a website (optional)
		driver.get("https://www.facebook.com");

		// Optional: Print title of the opened page
		System.out.println("Page Title: " + driver.getTitle());
		System.out.println("Page Url: " + driver.getCurrentUrl());
		Thread.sleep(2000);
		driver.manage().window().maximize();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();

		Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@value='1']")).click();// Female

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='2']")).click();// Male
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@value='-1']")).click();// Custom
		// 2nd Way - Appropriate way
		List<WebElement> radios = driver.findElements(By.xpath("//label[@class='_58mt']"));
		System.out.println("Total Radio Buttons :- " + radios.size());
		String expResult = "Male";
		for (int i = 0; i < radios.size(); i++) {

			if (radios.get(i).getText().equalsIgnoreCase(expResult)) {
				radios.get(i).click();

				System.out.println(expResult + " clicked");
			}
		}
		Thread.sleep(4500);
		driver.close();

	}

}

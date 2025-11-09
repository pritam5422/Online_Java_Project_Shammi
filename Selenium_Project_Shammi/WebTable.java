package SeleniumPackage;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class WebTable {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Pritam\\Professional\\Application\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers");
		Thread.sleep(2000);
		driver.manage().window().maximize();

		// Create a list of all companies
		List<WebElement> allCompanies = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]/a"));
		System.out.println("Total Companies : " + allCompanies.size());

		// Create a list of all companies current price
		List<WebElement> allCurrentPrice = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[4]"));
		System.out.println("Total Companies Current price : " + allCurrentPrice.size());

		String expResult = "South India Pape";
		for (int i = 0; i < allCompanies.size(); i++) {
			if (allCompanies.get(i).getText().equalsIgnoreCase(expResult)) {
				System.out.println(allCompanies.get(i).getText() + " == " + allCurrentPrice.get(i).getText());

				WebElement elementToClick = allCompanies.get(i);
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);
				Thread.sleep(1000);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", elementToClick);

				System.out.println(driver.getTitle());
				break;
			}
		}
		driver.quit();
	}
}

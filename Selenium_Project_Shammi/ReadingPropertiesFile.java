package SeleniumPackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		// Specify the location of config properties file.
		File src1 = new File(
				"C:\\Users\\siddesh\\eclipse-workspace\\Online_Java_Training\\Repository\\config.properties");
		FileInputStream fis1 = new FileInputStream(src1);
		// Create properties class object to read properties file
		Properties pro1 = new Properties();
		pro1.load(fis1);

		// Specify the location of locator properties file.
		File src2 = new File(
				"C:\\Users\\siddesh\\eclipse-workspace\\Online_Java_Training\\Repository\\locators.properties");
		FileInputStream fis2 = new FileInputStream(src2);
		// Create properties class object to read properties file
		Properties pro2 = new Properties();
		pro2.load(fis2);

		// Specify the location of testdate properties file.
		File src3 = new File(
				"C:\\Users\\siddesh\\eclipse-workspace\\Online_Java_Training\\Repository\\testdata.properties");
		FileInputStream fis3 = new FileInputStream(src3);
		// Create properties class object to read properties file
		Properties pro3 = new Properties();
		pro3.load(fis3);
		
		//Setting the property of chrome browserand passing chrome driver path
		System.setProperty(pro1.getProperty("driverProperty"), pro1.getProperty("driverPath"));
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get(pro1.getProperty("URL_1"));
		
	}

}

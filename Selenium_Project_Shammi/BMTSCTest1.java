package SeleniumPackage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BMTSCTest1 {
	
public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver", "E:\\\\Pritam\\\\Professional\\\\Application\\\\chromedriver.exe");

WebDriver driver = new ChromeDriver();

driver.get("http://www.google.com");

Thread.sleep(2000);
driver.manage().window().maximize();

Thread.sleep(2000);
driver.get("http://www.facebook.com");

Thread.sleep(2000);
driver.navigate().back();

Thread.sleep(2000);
driver.navigate().forward();

Thread.sleep(2000);
driver.navigate().forward();

Thread.sleep(2000);
driver.navigate().refresh();

Thread.sleep(2000);
System.out.println("Page Url " + driver.getCurrentUrl());

Thread.sleep(2000);
System.out.println("Page Title " + driver.getTitle());

Thread.sleep(2000);
driver.findElement(By.xpath("//a[text()='Create new account']")).click();

Thread.sleep(2000);
driver.findElement(By.xpath("//a[text()='Sign Up']")).click();

Thread.sleep(2000);
driver.navigate().back();

Thread.sleep(2000);
driver.findElement(By.xpath("//input[@value='1']")).click();

Thread.sleep(2000);
driver.findElement(By.xpath("//input[@value='2']")).click();

Thread.sleep(2000);
driver.findElement(By.xpath("//input[@value='-1']")).click();





driver.get("https://www.smartcomputerindia.com/bmtsc/superadminloginpage.aspx");
driver.manage().window().maximize();

Thread.sleep(2000);
// Locate the input element by its id
WebElement usernameField = driver.findElement(By.id("txtusername"));
usernameField.sendKeys("h11");

WebElement passwordField = driver.findElement(By.id("txtpassword"));

passwordField.sendKeys("h11");

WebElement button = driver.findElement(By.id("btnlogin"));
button.click();

Thread.sleep(2000);

WebElement changerole = driver.findElement(By.linkText("Change Role"));
changerole.click();

Thread.sleep(2000);

driver.navigate().back();

Thread.sleep(2000);
Thread.sleep(2000);
driver.findElement(By.xpath("//a[text()='Change Role']")).click();

Thread.sleep(2000);

WebElement Panel = driver.findElement(By.id("btnadmin"));
Panel.click();

Thread.sleep(2000);

WebElement Payment = driver.findElement(By.linkText("Payment Details"));
Payment.click();

Thread.sleep(2000);

driver.navigate().back();

Thread.sleep(2000);

driver.navigate().back();

WebElement Logout = driver.findElement(By.linkText("Logout"));
Logout.click();

Thread.sleep(2000);
Alert alert = driver.switchTo().alert();

//To click "OK" (equivalent to Yes)
alert.dismiss();

Thread.sleep(2000);

WebElement Logout1 = driver.findElement(By.linkText("Logout"));
Logout1.click();

driver.close();

}

}

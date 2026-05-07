package sit707_week2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;



/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * 
 * Details in Selenium documentation https://www.selenium.dev/documentation/webdriver/elements/locators/
 * 
 * @author Aneeta Boni
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void officeworks_registration_page(String url) {
		// Step 1: Locate chrome driver folder in the local drive.
		// System.setProperty("webdriver.chrome.driver", "/home/mahabib/java_lib/chromedriver-linux64/chromedriver");
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		
		System.out.println("Driver info: " + driver);
		
		sleep(2);
	
		// Load a webpage in chromium browser.
		driver.get(url);
		
		/*
		 * How to identify a HTML input field -
		 * Step 1: Inspect the webpage, 
		 * Step 2: locate the input field, 
		 * Step 3: Find out how to identify it, by id/name/...
		 */
		
		// Find first input field which is firstname
		WebElement element = driver.findElement(By.id("firstname"));
		System.out.println("Found element: " + element);
		// Send first name
		element.sendKeys("Aneeta");
		
		/*
		 * Find following input fields and populate with values
		 */
		// Write code
		driver.findElement(By.id("lastname")).sendKeys("Boni");
		driver.findElement(By.id("phoneNumber")).sendKeys("0412345678");
		driver.findElement(By.id("email")).sendKeys("aneeta.test123@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123");
		driver.findElement(By.id("confirmPassword")).sendKeys("123");

		
		
		/*
		 * Identify button 'Create account' and click to submit using Selenium API.
		 */
		// Write code
		driver.findElement(By.xpath("//button[contains(.,'Create account')]")).click();
		sleep(3);

		/*
		 * Take screenshot using selenium API.
		 */
		// Write code
		File srcfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(srcfile, new File("officeworks_registration.png"));
			System.out.println("Screenshot saved successfully.");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		// Sleep a while
		sleep(2);
		
		// close chrome driver
		driver.close();	
	}
	public static void alternate_registration_page(String url) {
		// Step 1: Locate chrome driver folder in the local drive.
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver-win64\\chromedriver.exe");
		
		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser for alternate site.");
		WebDriver driver = new ChromeDriver();
		
		System.out.println("Driver info: " + driver);
		
		sleep(2);
	
		// Load a webpage in chromium browser.
		driver.get(url);
		
		driver.findElement(By.id("firstName")).sendKeys("Aneeta");
		driver.findElement(By.id("lastName")).sendKeys("Boni");
		driver.findElement(By.id("userEmail")).sendKeys("aneeta.test@gmail.com");
		driver.findElement(By.xpath("//label[@for='gender-radio-2']")).click(); 
		driver.findElement(By.id("userNumber")).sendKeys("0412345678");

		WebElement submitButton = driver.findElement(By.id("submit"));
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
		sleep(2);
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
		sleep(3);

		File srcfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(srcfile, new File("alternate_registration.png"));
			System.out.println("Alternative Screenshot saved successfully.");
		} catch (IOException e) {
			e.printStackTrace();
		}
		sleep(2);
		driver.close();	
	}
}

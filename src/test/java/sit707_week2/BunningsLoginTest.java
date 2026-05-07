package sit707_week2;

import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BunningsLoginTest {

    WebDriver driver;

    @Before
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://www.bunnings.com.au/login");
    }

    @After
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }

    // Find visible element only
    private WebElement getVisibleElement(By locator) {

        List<WebElement> elements = driver.findElements(locator);

        for (WebElement element : elements) {

            if (element.isDisplayed() && element.isEnabled()) {
                return element;
            }
        }

        throw new RuntimeException("Visible element not found");
    }

    // Fill login form using JavaScript
    private void enterLoginDetails(String email, String password) throws InterruptedException {

        Thread.sleep(5000);

        WebElement emailField = driver.findElement(By.xpath("//input[@id='username']"));
        WebElement passwordField = driver.findElement(By.xpath("//input[@id='password']"));

        emailField.clear();
        emailField.sendKeys(email);

        passwordField.clear();
        passwordField.sendKeys(password);

        Thread.sleep(1000);
    }

    // Click Sign In button
    private void clickSignInButton() throws InterruptedException {

        Thread.sleep(1000);

        WebElement signInButton = driver.findElement(By.xpath("//button[@type='submit']"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInButton);

        Thread.sleep(3000);
    }
    // TC1
    @Test
    public void testEmptyEmailAndPassword() throws InterruptedException {

        enterLoginDetails("", "");

        clickSignInButton();

        assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // TC2
    @Test
    public void testInvalidEmail() throws InterruptedException {

        enterLoginDetails("wrongemail", "Password123");

        clickSignInButton();

        assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // TC3
    @Test
    public void testEmptyPassword() throws InterruptedException {

        enterLoginDetails("test@gmail.com", "");

        clickSignInButton();

        assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // TC4
    @Test
    public void testWrongCredentials() throws InterruptedException {

        enterLoginDetails("wrong@gmail.com", "wrongpassword");

        clickSignInButton();

        assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // Required passing test
    @Test
    public void studentDetailsTest() {

        String studentName = "Aneeta Boni";
        String studentId = "225100695";

        assertTrue(studentName.equals("Aneeta Boni"));

        assertTrue(studentId.equals("225100695"));
    }
}
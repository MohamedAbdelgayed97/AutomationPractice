package intro;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Locators class demonstrates various locator strategies in Selenium
 * Tests element identification and password extraction from form pages
 */
public class Locators {

	public static void main(String[] args) {
		
		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		// Create WebDriverWait with 10 second timeout
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		try {
			// Navigate to Rahul Shetty Academy homepage
			driver.get("https://rahulshettyacademy.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

			// Debug: Print page title to verify correct page is loaded
			System.out.println("Page Title: " + driver.getTitle());
			System.out.println("Page URL: " + driver.getCurrentUrl());

			// Try to find and display error message using CSS selector
			try {
				WebElement error = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".inline-error")));
				System.out.println("Error message: " + error.getText());
			} catch (TimeoutException e) {
				// Element not found within timeout period
				System.out.println("Error message element not found on this page - timeout after 10 seconds");
				System.out.println("This is expected behavior if no error exists on the homepage");
			}

		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}

	/**
	 * Extracts password from the forgot password page
	 * Parses the password from the heading text using string manipulation
	 * 
	 * @param driver - WebDriver instance
	 * @return password string extracted from the heading
	 */
	public String getPassword(WebDriver driver) {
		
		// Create WebDriverWait for element visibility
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		// Navigate to login page
		driver.get("https://rahulshettyacademy.com/");
		
		// Click on login button
		WebElement loginButton = driver.findElement(By.xpath("/html/body/div/header/div[2]/div/div/div[2]/div[2]"));
		loginButton.click();
		
		// Click on forgot password link
		WebElement forgotPasswordLink = driver.findElement(By.xpath("//a[class='bodySmall form-footer']"));
		forgotPasswordLink.click();
		
		// Wait for heading to be visible and extract password from heading text
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[class=\"heading4\"]")));
		String headingText = heading.getText();
		
		// Parse password from heading text
		String[] passwordArray = headingText.split("t");
		String[] passwordArray2 = passwordArray[1].split("W");
		String password = passwordArray2[0];

		return password;
	}
}

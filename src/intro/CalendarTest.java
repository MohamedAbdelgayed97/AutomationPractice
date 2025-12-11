package intro;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * CalendarTest class demonstrates date selection from a calendar widget
 * Tests the date picker functionality for booking applications
 */
public class CalendarTest {

	public static void main(String[] args) throws InterruptedException {
		
		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		try {
			// Define expected date values
			String monthNumber = "6";
			String date = "15";
			String year = "2027";
			String[] expectedList = { monthNumber, date, year };

			// Navigate to Rahul Shetty Academy practice page
			driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

			// Click on date picker input field
			driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();

			// Navigate to year selection view
			driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
			driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();

			// Select year
			driver.findElement(By.xpath("//button[text()='" + year + "']")).click();

			// Select month
			driver.findElements(By.cssSelector(".react-calendar__year-view__months__month"))
					.get(Integer.parseInt(monthNumber) - 1).click();

			// Select date
			driver.findElement(By.xpath("//abbr[text()='" + date + "']")).click();

			// Verify selected date matches expected values
			List<WebElement> dateInputs = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));

			System.out.println("--- Verifying selected date ---");
			//to loop through the values of the date on the div 15/6/2027 to 
			for (int i = 0; i < dateInputs.size(); i++) {
				String actualValue = dateInputs.get(i).getAttribute("value");
				System.out.println("Expected: " + expectedList[i] + ", Actual: " + actualValue);
				Assert.assertEquals(actualValue, expectedList[i]);
			}
			
			System.out.println("Date selection test passed!");
			
		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}

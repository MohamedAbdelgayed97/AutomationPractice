package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

/**
 * RelativeLoc class demonstrates Selenium relative locator functionality
 * Tests finding elements based on their position relative to other elements
 */
public class RelativeLoc {

	public static void main(String[] args) {

		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();

		try {
			// Navigate to Angular practice page
			driver.get("https://rahulshettyacademy.com/angularpractice/");

			// Find label above the name input box
			WebElement nameEditBox = driver.findElement(By.cssSelector("[name='name']"));
			String labelAbove = driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText();
			System.out.println("Label above name field: " + labelAbove);

			// Find input field below date of birth label
			WebElement dateofBirthLabel = driver.findElement(By.cssSelector("[for='dateofBirth']"));
			driver.findElement(with(By.tagName("input")).below(dateofBirthLabel)).click();

			// Find input field to the left of ice cream label
			WebElement iceCreamLabel = driver
					.findElement(By.xpath("//label[text()='Check me out if you Love IceCreams!']"));
			driver.findElement(with(By.tagName("input")).toLeftOf(iceCreamLabel)).click();

			// Find label to the right of radio button
			WebElement radioButton = driver.findElement(By.id("inlineRadio1"));
			String labelToRight = driver.findElement(with(By.tagName("label")).toRightOf(radioButton)).getText();
			System.out.println("Label to the right of radio button: " + labelToRight);

		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}

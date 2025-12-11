package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ActionDemo class demonstrates Selenium Actions API usage
 * including mouse hover and drag-and-drop operations
 */
public class ActionDemo {

	public static void main(String[] args) {
		
		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver to control the browser
		WebDriver driver = new ChromeDriver();
		
		try {
			// Navigate to Amazon Egypt website
			driver.get("https://www.amazon.eg/");
			
			// Create Actions object to perform advanced mouse and keyboard interactions
			Actions actions = new Actions(driver);
			
			// Hover over the language/region selector element
			WebElement languageSelector = driver.findElement(
				By.cssSelector("span[class='icp-nav-link-inner'] span[class='nav-line-2']")
			);
			actions.moveToElement(languageSelector).build().perform();
			
			// Note: For drag-and-drop operations, define source and target elements:
			// WebElement source = driver.findElement(By.cssSelector("..."));
			// WebElement target = driver.findElement(By.cssSelector("..."));
			// actions.dragAndDrop(source, target).build().perform();
			
			// Note: To interact with elements inside an iframe, use:
			// driver.switchTo().frame("frameNameOrId");
			// This allows you to access and verify content within the iframe
			
		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}

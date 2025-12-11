package intro;

import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import com.google.common.base.Function;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * FluentWaitt class demonstrates FluentWait functionality with custom polling
 * Tests dynamic element loading with configurable wait times and polling intervals
 */
public class FluentWaitt {

	public static void main(String[] args) {
		
		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		try {
			// Navigate to dynamic loading page
			driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
			
			// Click button to start loading process
			driver.findElement(By.cssSelector("div[id='start'] button")).click();

			// Configure FluentWait with custom polling
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
					.withTimeout(Duration.ofSeconds(30))        // Maximum wait time
					.pollingEvery(Duration.ofSeconds(3))        // Check every 3 seconds
					.ignoring(NoSuchElementException.class);    // Ignore element not found errors

			// Wait for the element to appear and be displayed
			WebElement loadingComplete = wait.until(new Function<WebDriver, WebElement>() {
				public WebElement apply(WebDriver driver) {
					WebElement element = driver.findElement(By.cssSelector("div[id='finish'] h4"));
					if (element.isDisplayed()) {
						return element;
					} else {
						return null;
					}
				}
			});

			// Verify element is displayed and print result
			System.out.println("Element displayed: " + loadingComplete.isDisplayed());
			System.out.println("Text: " + loadingComplete.getText());

		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}
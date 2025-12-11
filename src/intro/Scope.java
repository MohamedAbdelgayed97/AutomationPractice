package intro;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Scope class demonstrates web element scope limitation and multi-window handling
 * Tests link counting in different sections and opening links in new tabs
 */
public class Scope {

	public static void main(String[] args) throws InterruptedException {
		
		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();

		try {
			// Navigate to QA Click Academy practice page
			driver.get("http://qaclickacademy.com/practice.php");

			// Count total links on the page
			int totalLinks = driver.findElements(By.tagName("a")).size();
			System.out.println("Total links on page: " + totalLinks);

			// Limit scope to footer section and count links
			WebElement footer = driver.findElement(By.id("gf-BIG"));
			int footerLinks = footer.findElements(By.tagName("a")).size();
			System.out.println("Total links in footer: " + footerLinks);

			// Further limit scope to first column in footer
			WebElement firstColumn = footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
			int columnLinks = firstColumn.findElements(By.tagName("a")).size();
			System.out.println("Total links in first column: " + columnLinks);

			// Click on each link in the column and open in new tab
			for (int i = 1; i < columnLinks; i++) {
				// Use Ctrl+Enter to open link in new tab instead of new window
				String openNewTab = Keys.chord(Keys.CONTROL, Keys.ENTER);
				firstColumn.findElements(By.tagName("a")).get(i).sendKeys(openNewTab);
				Thread.sleep(5000);
			}

			// Get all window handles and switch between them
			Set<String> allWindows = driver.getWindowHandles();
			Iterator<String> it = allWindows.iterator();

			// Print title of each opened window
			System.out.println("--- Titles of all opened windows ---");
			while (it.hasNext()) {
				driver.switchTo().window(it.next());
				System.out.println(driver.getTitle());
			}

		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}

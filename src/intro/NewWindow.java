package intro;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * NewWindow class demonstrates window and tab switching functionality
 * Tests navigation between multiple windows and data transfer between them
 */
public class NewWindow {

	public static void main(String[] args) throws IOException {

		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();

		try {
			// Navigate to the parent window URL
			driver.get("https://rahulshettyacademy.com/angularpractice/");

			// Open a new window and switch to it
			driver.switchTo().newWindow(WindowType.WINDOW);

			// Get all window handles (identifiers for open windows/tabs)
			Set<String> handles = driver.getWindowHandles();
			Iterator<String> it = handles.iterator();

			// Store parent window ID (first opened window)
			String parentWindowId = it.next();
			
			// Store child window ID (newly opened window)
			String childWindow = it.next();

			// Switch to the child window
			driver.switchTo().window(childWindow);
			
			// Navigate to Rahul Shetty Academy courses page
			driver.get("https://rahulshettyacademy.com/");

			// Find and extract the course name from the second course link
			String courseName = driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']"))
				.get(1).getText();
			
			System.out.println("Course Name: " + courseName);

			// Switch back to the parent window
			driver.switchTo().window(parentWindowId);

			// Find the name input field on the parent window
			WebElement name = driver.findElement(By.cssSelector("[name='name']"));

			// Enter the course name into the input field
			name.sendKeys(courseName);

			// Capture screenshot of the name input element
			File file = name.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(file, new File("logo.png"));
			System.out.println("Screenshot saved as logo.png");

			// Get and print the height and width of the name input element
			System.out.println("Input field height: " + name.getRect().getDimension().getHeight());
			System.out.println("Input field width: " + name.getRect().getDimension().getWidth());

		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}


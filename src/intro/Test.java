package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.JavascriptExecutor;
import java.util.concurrent.TimeUnit;

public class Test {
	public static void main(String[] args) {

		// Initialize WebDriver (ChromE)
        WebDriverManager.chromedriver().browserVersion("133.0.6943.54").setup();  // ضبط الإصدار يدويًا
		WebDriver driver = new ChromeDriver();

		// Set implicit wait

		try {
			// Step 1: Navigate to https://example.com
			driver.get("https://example.com");

			// Step 2: Verify the page title is "Example Domain"
			String expectedTitle = "Example Domain";
			String actualTitle = driver.getTitle();
			if (actualTitle.equals(expectedTitle)) {
				System.out.println("Page title verified.");
			} else {
				System.out.println("Page title is incorrect: " + actualTitle);
			}

			// Step 3: Click on the "More information..." link
			driver.findElement(By.cssSelector("a[href='https://www.iana.org/domains/example']")).click();

			// Step 4: Verify the browser is redirected to the IANA website
			String expectedUrl = "https://www.iana.org/help/example-domains";
			String actualUrl = driver.getCurrentUrl();
			if (actualUrl.equals(expectedUrl)) {
				System.out.println("Successfully navigated to IANA website.");
			} else {
				System.out.println("Navigation failed. Current URL: " + actualUrl);
			}

			// Step 5: Navigate to https://www.iana.org/about
			driver.navigate().to("https://www.iana.org/about");

			// Step 6: Scroll down and navigate to the "TERMS OF SERVICE" page
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

			// Click on "TERMS OF SERVICE" link
			driver.findElement(By.linkText("TERMS OF SERVICE")).click();

			// Verifying the URL after clicking "TERMS OF SERVICE"
			String expectedTermsUrl = "https://www.iana.org/help/tos";
			if (driver.getCurrentUrl().equals(expectedTermsUrl)) {
				System.out.println("Successfully navigated to Terms of Service page.");
			} else {
				System.out
						.println("Failed to navigate to Terms of Service page. Current URL: " + driver.getCurrentUrl());
			}

		} finally {
			// Close the browser
			driver.quit();
		}
	}
}

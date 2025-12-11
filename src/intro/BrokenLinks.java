package intro;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * BrokenLinks class verifies that all hyperlinks on a webpage are functional
 * by checking HTTP response codes
 */
public class BrokenLinks {

	/**
	 * Main method - initiates the broken links verification process
	 */
	public static void main(String[] args) throws IOException {
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		try {
			// Navigate to the target website
			driver.get("http://www.goodreads.com");
			
			// Find all anchor elements (hyperlinks) on the page
			List<WebElement> links = driver.findElements(By.tagName("a"));
			System.out.println("Total links found: " + links.size());
			
			// Iterate through each link and verify its response code
			for (WebElement link : links) {
				if (link.getAttribute("href") != null && 
					!link.getAttribute("href").isEmpty()) {
					
					// Check the HTTP response code for each link
					verifyLinkStatus(link.getAttribute("href"));
				}
			}
			
		} finally {
			// Close the browser
			driver.quit();
		}
	}

	/**
	 * Verifies the HTTP response code of a given URL
	 * Prints the link and its response code (200 = OK, others may indicate errors)
	 * 
	 * @param urlString - The URL to verify
	 */
	private static void verifyLinkStatus(String urlString) {
		try {
			// Create URL object from string
			URL url = new URL(urlString);
			
			// Open HTTP connection to the URL
			HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
			
			// Set connection timeout to 3 seconds
			httpURLConnection.setConnectTimeout(3000);
			
			// Get the HTTP response code
			int responseCode = httpURLConnection.getResponseCode();
			
			// Print the URL and its response code
			System.out.println(urlString + " --> " + responseCode);
			
		} catch (Exception e) {
			// Handle connection errors
			System.out.println("Error checking URL: " + urlString + " --> " + e.getMessage());
		}
	}
}

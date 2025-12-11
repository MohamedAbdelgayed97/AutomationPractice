package intro;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.apache.commons.io.FileUtils;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * SSLCheck class demonstrates SSL certificate handling and proxy configuration
 * Tests navigation to websites with expired SSL certificates
 */
public class SSLCheck {

	public static void main(String[] args) throws IOException {

		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();

		// Configure Chrome options for SSL and proxy handling
		ChromeOptions options = new ChromeOptions();

		// Configure proxy settings
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("ipaddress:4444");//fake proxy real life infra will give it to you
		options.setCapability("proxy", proxy);

		// Configure download directory preferences 
        //عموما لو عاوز احدد مكان التحميل بيكون بستخدام الكود ده من مكتبة ChromeOptions
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.default_directory", "/directory/path");
		options.setExperimentalOption("prefs", prefs);

		// Accept insecure (expired) SSL certificates for testing
		options.setAcceptInsecureCerts(true);

		// Initialize WebDriver with configured options
		WebDriver driver = new ChromeDriver(options);

		try {
			// Manage windows and cookies
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();

			// Navigate to a website with expired SSL certificate
			driver.get("https://expired.badssl.com/");

			// Capture screenshot of the page
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("D:\\screenshot.png"));
			System.out.println("Screenshot saved successfully");

			// Print the page title
			System.out.println("Page Title: " + driver.getTitle());

		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}
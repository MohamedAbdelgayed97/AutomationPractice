package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

/**
 * e2e class performs end-to-end testing of a web application
 * Tests complete user workflows from navigation to transaction completion
 */
public class e2e {

	public static void main(String[] args) throws InterruptedException {
		
		// Initialize ChromeDriver
		System.setProperty("webdriver.chrome.driver", "C://work//chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		try {
			// Navigate to the application under test
			driver.get("http://spicejet.com"); //URL in the browser
			
			// Select trip type
			driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
			
			// Enter origin station
			driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
			driver.findElement(By.xpath("//a[@value='DEL']")).click();
			Thread.sleep(2000);
			
			// Enter destination station
			driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
			driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight.ui-state-active")).click();
			
			// Verify and handle disabled elements
			if(driver.findElement(By.id("Div1")).getAttribute("style").contains("0.5")) {
				System.out.println("its disabled");
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}
			
			// Select senior citizen discount
			driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
			
			// Manage passenger information
			driver.findElement(By.id("divpaxinfo")).click();
			Thread.sleep(2000L);
			for(int i=1;i<5;i++) {
				driver.findElement(By.id("hrefIncAdt")).click();
			}
			driver.findElement(By.id("btnclosepaxoption")).click();
			Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");
			System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
			
			// Search for flights
			driver.findElement(By.cssSelector("input[value='Search']")).click();
			
			// TODO: Implement further e2e test steps
			// 1. Login to the application
			// 2. Navigate through the application features
			// 3. Perform transactions or operations
			// 4. Verify expected outcomes
			
		} finally {
			// Close the browser and end the session
			driver.quit();
		}
	}
}
package intro;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * dropdownLists class demonstrates dropdown selection functionality
 * Tests currency selection and flight origin/destination selection
 */
public class dropdownLists {
	
	public static void main(String[] args) {
		
		// Automatically download and set up ChromeDriver matching current Chrome browser version
		WebDriverManager.chromedriver().setup();
		
		// Initialize ChromeDriver
		WebDriver driver = new ChromeDriver();
		
		try {
			// Navigate to dropdown practice website
			driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
			driver.manage().window().maximize();
			
			// Select currency from dropdown by index
			WebElement currencyDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
			Select dropdown = new Select(currencyDropdown);
			dropdown.selectByIndex(1);
			
			// Select origin (departure) station
			WebElement originStation = driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT"));
			originStation.click();
			
			// Select MAA (Chennai) as origin
			WebElement originValue = driver.findElement(By.xpath("//a[@value='MAA']"));
			originValue.click();
			
			// Select destination (arrival) station
			WebElement destinationStation = driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='BLR']"));
			destinationStation.click();
			
		} finally {
			// Close the browser and end the WebDriver session
			driver.quit();
		}
	}
}

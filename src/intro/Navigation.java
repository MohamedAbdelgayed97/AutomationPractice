package intro;

import static org.testng.Assert.assertEquals;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//initiation of chromeDriver
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		// Set implicit wait
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        
        //Step 1:Navigate to https://example.com
        driver.get("https://example.com");
        
        //Step 2:Verify the page title is "Example Domain".
        String expectedTitle = "Example Domain";
        String actualTitle = driver.getTitle();
        assertEquals(expectedTitle, actualTitle);
        System.out.println("Page Title verified");

        
        // Step 3: Click on the "More information..." link 
        driver.findElement(By.cssSelector("a[href=\"https://www.iana.org/domains/example\"]")).click();
        
        // Step 4: Verify the browser is redirected to the IANA website
        String expectedUrl = "https://www.iana.org/help/example-domains";
        String actualUrl= driver.getCurrentUrl();
        assertEquals(actualUrl, expectedUrl);
        System.out.println("Page URL verified");
        
        //5.	Navigate to https://www.iana.org/about
        driver.navigate().to("https://www.iana.org/about");
        
        
        //6.	Scroll down and navigate to the “TERMS OF SERVICE” page.
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        
        driver.findElement(By.cssSelector("a[href=\'https://www.icann.org/privacy/tos\']")).click();
        	

     // Close the browser
        driver.quit();
        

	}

}

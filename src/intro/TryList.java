package intro;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TryList {

    public static void main(String[] args) throws InterruptedException {

        // Initialize WebDriver
		WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

        // List of products to search for
        String[] itemsNeeded = { "Tomato","Cauliflower","Cucumber"};
        List<String> itemsToBeInList = Arrays.asList(itemsNeeded);

        // Locate all product elements
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

        // Loop through products to find and add items
        int j = 0;
        for (int i = 0; i < products.size(); i++) {
        	//use size with arrayList
            // Get product name and trim any extra spaces
            String[] productName = products.get(i).getText().split("-");
            String productNameFormated= productName[0].trim();

            // Check if product is in the itemsNeeded list
            if (itemsToBeInList.contains(productNameFormated)) {
                j++;
                driver.findElements(By.xpath("(//div[@class='product-action'])")).get(i).click();
                Thread.sleep(1000); // Optional: Wait for UI updates
                if (j==itemsNeeded.length) {
                	//use length with array
                	break;
                }

            }
        }
        
        driver.findElement(By.cssSelector("img[alt='Cart'")).click();
        driver.findElement(By.xpath("//button[normalize-space()='PROCEED TO CHECKOUT']")).click();
        WebDriverWait w = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Enter promo code']")));
        

        // Close the driver
        //driver.quit();
    }
}

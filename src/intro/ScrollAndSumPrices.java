package intro;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class ScrollAndSumPrices {

    public static void main(String[] args) {

        // Set up WebDriver

    	WebDriver driver = new ChromeDriver();

        try {
            // Navigate to the website
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");

            // Maximize the browser window
            driver.manage().window().maximize();

            // Locate the table element
            WebElement table = driver.findElement(By.id("product"));

            // Scroll to the table using JavaScriptExecutor
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", table);

            // Wait for the table to be visible (optional, depending on loading behavior)
            Thread.sleep(1000);

            // Get all rows of the table body
            List<WebElement> rows = table.findElements(By.xpath(".//tbody/tr"));

            // Initialize a variable to store the sum of prices
            int totalSum = 0;

            // Iterate over the rows, starting from the second row (to skip the header)
            for (int i = 1; i < rows.size(); i++) {
                // Get the price cell of the current row
                WebElement priceCell = rows.get(i).findElement(By.xpath("./td[3]"));

                // Parse the price as an integer and add it to the total sum
                int price = Integer.parseInt(priceCell.getText());
                totalSum += price;
            }

            // Print the total sum
            System.out.println("Total sum of prices: " + totalSum);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}

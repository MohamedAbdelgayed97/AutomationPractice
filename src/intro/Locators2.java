package intro;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		// Initialize the WebDriver
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

		// Use getpassword method and store the result
		Locators2 locators = new Locators2();
		String password = locators.getpassword(driver);
		System.out.println("Retrieved password: " + password);

		// Use the retrieved password (e.g., for login)
		// WebElement Pass = driver.findElement(By.id("password"));
		// Pass.sendKeys(password);

		// WebElement error = driver.findElement(By.cssSelector(".inline-error"));
		// System.out.println(error.getText());

		// Close the driver after execution
		// driver.quit();
	}

	public String getpassword(WebDriver driver) throws InterruptedException {
		// Navigate to the website
		driver.get("https://rahulshettyacademy.com/");

		// Find and click on the login button
		WebElement LoginButton = driver.findElement(By.xpath("/html/body/div/header/div[2]/div/div/div[2]/div[2]"));
		LoginButton.click();

		// Find and click on the "Forgot Password" link
		WebElement ForgetPass = driver.findElement(By.xpath("//a[@class='bodySmall form-footer']"));
		ForgetPass.click();
		Thread.sleep(2000);

		// Get the password text
		String label = driver.findElement(By.xpath("/html/body/main/div/h3")).getText();
		String[] PasswordArray = label.split("t");
		String Pass = PasswordArray[1].split("W")[0];

		return Pass;
	}
}

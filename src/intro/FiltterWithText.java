package intro;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FiltterWithText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//go to the url
		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/greenkart/#/offers");
		
		//get the element and click and send keys
		driver.findElement(By.id(""));
		
		//get the displayed table and get the first column name 
		//and i should get 1 results
		List<WebElement> vegies = driver.findElements(By.xpath("//tr/td[1]"));
		
		// get the result in list area if there is more that one rice type it may fail but now 
		//i should get 1 result
		List<WebElement> listOfVegies = vegies.stream().filter(s->s.getText().contains("Rice")).collect(Collectors.toList());
		 // the 2 lists should be identical in size and get one result 
		//assert upon that
		//assert the vegies with listOfVegies
		
		
	}

}

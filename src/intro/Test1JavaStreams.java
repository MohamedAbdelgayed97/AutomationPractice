package intro;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test1JavaStreams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//go to the page 
        WebDriver driver = new ChromeDriver();

		//click on the sort button
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		
		//get the talble items into original list
		List<WebElement>elemnets=driver.findElements(By.xpath("//tr/td[1]"));
		
		//capture the text from the web elements into new list 
		List<String> Originallist = elemnets.stream().map(s->s.getText()).collect(Collectors.toList());

		//sort on the original list
		
		List<String> sortedlist = Originallist.stream().sorted().collect(Collectors.toList());
		
		//check if they are sorted 
		Assert.assertTrue(Originallist.equals(sortedlist));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		stramMap();

		List<Integer> integers = Arrays.asList(1, 2, 3, 2, 4, 3, 3, 5, 1, 2);
		int numberOfDuplicates = 2;
		List<Integer> duplicates = findDuplicates(integers, numberOfDuplicates);
		System.out.println("Numbers with " + numberOfDuplicates + " duplicates: " + duplicates);

	}

	@Test
	public static void stramMap() {
		// print names which last char is a with UPPERCASE
		Stream.of("alaa", "walaa", "ali").filter(s -> s.endsWith("a")).map(s -> s.toUpperCase())
				.forEach(s -> System.out.println(s));

		List<String> ls = Stream.of("alaa", "walaa", "ali").filter(s -> s.endsWith("a")).map(s -> s.toUpperCase())
				.collect(Collectors.toList());
		System.out.println(ls.get(0));

		List<Integer> num = Arrays.asList(3, 2, 2, 3, 5, 67, 2);
		// print unique numbers
		// sort
		List<Integer> theOne = num.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(theOne.get(3));

		// Reverse
		String text = "Hello, World!";

		// Reverse the text using StringBuilder
		String reversed = new StringBuilder(text).reverse().toString();

		System.out.println("Original Text: " + text);
		System.out.println("Reversed Text: " + reversed);

		
		
	}// find duplicates
	public static List<Integer> findDuplicates(List<Integer> integers, int numberOfDuplicates) {
		return integers.stream()
				.filter(num -> Collections.frequency(integers, num) == numberOfDuplicates) // Check frequency directly
				.distinct() // Remove duplicates in the result		
				.collect(Collectors.toList()); // Collect as a list
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

package intro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.*;

public class Intodaction {

	public static void main(String[] args) {

		stramMap();
	}

	public static void stramMap() {
		ArrayList<String> names1 = new ArrayList<String>();
		names1.add("adlee");
		names1.add("wafaa");
		names1.add("foaad");
	//print names which last char is a with toUpperCase
		Stream.of("alaa","walaa","ali").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));

		//print names which start with a and sorted with toUpperCase
		
		List<String> names = Arrays.asList("alaa","walaa","aya","aba");
		names.stream().filter(s->s.startsWith("a")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	
		Stream<String> newstreem =Stream.concat(names.stream(), names1.stream());
		newstreem.sorted().map(s->s.toUpperCase()).forEach(s->System.out.println("new stream is "+s));
	}
}

package Selenium_Package;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locaters_Name {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		//Find Element by name
		WebElement header = driver.findElement(By.name("Header"));
		System.out.println("Page Title: "+header.getText());
			
		//Find Element by className
		WebElement class_name = driver.findElement(By.className("title"));
		System.out.println("Title: "+class_name.getText());
		
		//Find Element by id
		WebElement textAreaFiled = driver.findElement(By.id("ta1"));
		textAreaFiled.sendKeys("Welcome to codedisha!!");
		
		//Find element by TagName
		List<WebElement> textAreas = driver.findElements(By.tagName("textarea"));

		for (WebElement textArea : textAreas) {
			textArea.clear();
		}

		List<WebElement> hyperLinks = driver.findElements(By.tagName("a"));

		System.out.println("Number of hyper links = " + hyperLinks.size());
		
		//Find element by LinkText
		driver.findElement(By.linkText("http://www.Selenium143.blogspot.com")).click();
		
		//Find Element By partiallinktext
		WebElement pageOneLink = driver.findElement(By.partialLinkText("Page "));
		pageOneLink.click();

	
	}

}

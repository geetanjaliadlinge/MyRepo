package Selenium_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators2 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
//		//Find Element by name
//		WebElement header = driver.findElement(By.name("Header"));
//		System.out.println("Page Title: "+header.getText());
		
		//Find Element by class name
		driver.findElement(By.className("searchboxContainer")).click();
		
		//class_name.;

				
		//Find Element by id
		boolean textAreaFiled = driver.findElement(By.id("logo")).isDisplayed();
		
				
	}
}

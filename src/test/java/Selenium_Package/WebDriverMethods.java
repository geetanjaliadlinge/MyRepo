package Selenium_Package;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		WebElement search = driver.findElement(By.xpath("//input[@class='lNPl8b']"));
		System.out.println("SearchBox: "+search.getAttribute("title"));
		search.sendKeys("Mobiles");
		search.submit();
		
		List<WebElement> hyperLinks = driver.findElements(By.xpath("//a"));
		System.out.println("Number of links on the page = " +hyperLinks.size());
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current url = " + currentUrl);

		String pageTitle = driver.getTitle();
		System.out.println("Webpage title = " +pageTitle);
		
		String window = driver.getWindowHandle();
		System.out.println("Window Handle ="+window);
		

	}

}

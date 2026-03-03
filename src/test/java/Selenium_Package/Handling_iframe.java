package Selenium_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Handling_iframe {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='navbar-iframe']"));
		
		driver.switchTo().frame(iframe);
		
		WebElement dropdown = driver.findElement(By.xpath("//select[@class='L3Qlm PGEEnb s8lUn ToxeQe']"));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Share by email");
		
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//textarea[@id='ta1']")).sendKeys("Hello Everyone");
		
	}

}

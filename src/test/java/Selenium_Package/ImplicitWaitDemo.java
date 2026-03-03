package Selenium_Package;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ImplicitWaitDemo {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[text()='Check this']")).click();
		WebElement checkbox = driver.findElement((By.xpath("//div[@class='widget-content']")));
		
		System.out.println(checkbox.isEnabled());
		
		WebElement check = driver.findElement((By.xpath("//input[@id='dte']")));
		
		System.out.println(check.isSelected());
		
	}

}

package Selenium_Package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import util.Utilities;

public class TestNG_TC {
	@Test
	public void firstTC() {
		
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

		driver.get(Utilities.getProperty("url"));
		WebElement search = driver.findElement(By.xpath("//a[@title='Login']"));
		System.out.println("Home: "+search.getAttribute("title"));
		search.click();
		WebElement login = driver.findElement(By.xpath("//input[@class='c3Bd2c yXUQVt']"));
		login.sendKeys("9730445252");
		WebElement otp = driver.findElement(By.xpath("//button[@class='dSM5Ub Kv3ekh KcXDCU']"));
		otp.click();
		
			
	}
	
	
}

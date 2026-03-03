package Selenium_Package;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.apache.hc.core5.util.Asserts;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;


public class VerifyHomePage {

	WebDriver driver;
	SoftAssert verify;
	@BeforeMethod
	public void setUp() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		verify = new SoftAssert();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();	
}
	@Test
	public void homepage() {
				
		verify.assertEquals(driver.getCurrentUrl(), "https://omayo.blogspot.com/");
		WebElement button1 = driver.findElement(By.cssSelector("#but1"));
		WebElement button2 = driver.findElement(By.cssSelector("#but2"));

		verify.assertTrue(button2.isEnabled());
		verify.assertTrue(button2.isEnabled(), "Button is disabled");

		verify.assertFalse(button1.isEnabled());
		verify.assertFalse(button1.isEnabled(), "Button1 is enabled");

		WebElement check= driver.findElement(By.xpath("//button[text()='Check this']"));
		check.click();
		verify.assertEquals(check.isEnabled(), true);
		
		verify.assertEquals(driver.getCurrentUrl(), "https://omayo.blogspot.com/", "Home page url is not correct");

		verify.assertNotEquals(driver.getTitle(), "Welcome to codedisha");
		verify.assertEquals(driver.getTitle(), "omayo (QAFox.com)");
		
		String attributeValue = driver.findElement(By.xpath("//input[@name='accessories'][3]")).getAttribute("value");
		System.out.println(attributeValue);
		verify.assertEquals(attributeValue, "Laptop");
		
		String attributeValue2 =driver.findElement(By.xpath("//input[@id='checkbox1']")).getAttribute("value");
		System.out.println(attributeValue2);
		verify.assertEquals(attributeValue2, "orange");
		verify.assertAll();
	}
	
	
	//@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}


}

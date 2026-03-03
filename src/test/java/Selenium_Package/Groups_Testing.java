package Selenium_Package;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Groups_Testing {

	WebDriver driver;
	SoftAssert verify;
	@BeforeMethod(alwaysRun = true)
	public void setUp() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		verify = new SoftAssert();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();	
		
	}
	@Test(groups = {"smoke"})
	public void pageURL() {
		assertEquals(driver.getCurrentUrl(), "https://omayo.blogspot.com/");
	}
	@Test(groups = {"smoke"})
	public void pageTitle() {
		assertEquals(driver.getTitle(), "omayo (QAFox.com)");
		
	}
	@Test(groups = {"sanity"})
	public void verifyButton() {
		WebElement button1 = driver.findElement(By.cssSelector("#but1"));
		verify.assertFalse(button1.isEnabled());
		verify.assertFalse(button1.isEnabled(), "Button1 is enabled");
		
		WebElement button2 = driver.findElement(By.cssSelector("#but2"));
		verify.assertTrue(button2.isEnabled());
		verify.assertTrue(button2.isEnabled(), "Button is disabled");
		verify.assertAll();
	}
	@Test(groups = {"Regression"})
	public void checkBox() {
		
		String attributeValue = driver.findElement(By.xpath("//input[@name='accessories'][3]")).getAttribute("value");
		System.out.println(attributeValue);
		verify.assertEquals(attributeValue, "Laptop");
		
		String attributeValue2 =driver.findElement(By.xpath("//input[@id='checkbox1']")).getAttribute("value");
		System.out.println(attributeValue2);
		verify.assertEquals(attributeValue2, "orange");
		verify.assertAll();
	}

	@AfterMethod(alwaysRun = true)
	
		public void tearDown() {
			if (driver != null) {
				driver.quit();
			}
		}
}

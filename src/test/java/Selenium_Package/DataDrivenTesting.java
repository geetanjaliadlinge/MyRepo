package Selenium_Package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataDrivenTesting {
	
	WebDriver driver;
	SoftAssert verify;
	@BeforeMethod
	public void setUP(){
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		verify = new SoftAssert();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demo.guru99.com/test/newtours/index.php");
		driver.manage().window().maximize();	
	
	}
	
	@Test(description = "Verify user login", dataProvider = "userData")
	public void verifyUserLogin(String uname, String password, String msg) {

		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name='submit']")).click();

		String loginSuccessMsg = driver.findElement(By.xpath("//h3[text()='Login Successfully']")).getText();

		verify.assertEquals(loginSuccessMsg, msg);
		verify.assertAll();
	}

	@DataProvider(name = "userData")
	public String[][] dataProvider() {
		String[][] userData = { { "Priya", "priya@123", "Login Successfully" },{ "Radha", "radha@123", "Login Successfully" }, 
				{ "Krishna", "krishna@123", "Login Successfully"} };
		return userData;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	

}

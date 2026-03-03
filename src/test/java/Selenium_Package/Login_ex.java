package Selenium_Package;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login_ex {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		WebElement search = driver.findElement(By.xpath("//a[@title='Login']"));
		System.out.println("Home: "+search.getAttribute("title"));
		search.click();
		WebElement login = driver.findElement(By.xpath("//input[@class='c3Bd2c yXUQVt']"));
		login.sendKeys("9730445252");
		WebElement otp = driver.findElement(By.xpath("//button[@class='dSM5Ub Kv3ekh KcXDCU']"));
		otp.click();
		//WebElement sendotp = driver.findElement(By.xpath("//div[@class='XizdcU F6zvvW']"));
//		login.sendKeys("263243");
//		sendotp.click();
//		WebElement verify = driver.findElement(By.xpath("//button[@class='dSM5Ub VGJZ_8 KtnAdx']"));
//		verify.click();
	}

}

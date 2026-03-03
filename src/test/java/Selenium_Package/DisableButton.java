package Selenium_Package;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DisableButton {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement button= driver.findElement(By.xpath("//button[@id='myBtn']"));
		button.click();
		System.out.println("Button Enabled? :" +button.isDisplayed());
		
		WebElement text = driver.findElement(By.xpath("//button[text()='Try it']"));
		text.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.domAttributeToBe(button,"disabled", "true"));
		
		System.out.println("Button Enabled? :" +button.isEnabled());
	}

}

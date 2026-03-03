package Selenium_Package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HowToHandleSynchrinization_button {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[text()='Check this']")).click();
		WebElement mrCheckbox = driver.findElement(By.xpath("//input[@id='dte']"));

		System.out.println("checkbox is enabled : " + mrCheckbox.isEnabled());

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(mrCheckbox));

		System.out.println("checkbox is enabled : " + mrCheckbox.isEnabled());

	}

}

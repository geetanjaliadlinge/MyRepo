package Selenium_Package;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


import io.github.bonigarcia.wdm.WebDriverManager;
import util.Utilities;

public class ReadingMultipleRowsFromExcelSheets {

	public static void main(String[] args) {
		
			WebDriverManager.chromedriver().setup();

			WebDriver driver = new ChromeDriver();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

			driver.get(Utilities.getProperty("url"));
			String[] userData = Utilities.getRowData(2);
			

			driver.findElement(By.xpath("//a[text()='REGISTER']")).click();

			driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(userData[0]);
			driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(userData[1]);
			driver.findElement(By.xpath("//input[@name='phone']")).sendKeys(userData[2]);
			driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(userData[3]);

			driver.findElement(By.xpath("//input[@name='address1']")).sendKeys(userData[4]);
			driver.findElement(By.xpath("//input[@name='city']")).sendKeys(userData[5]);
			driver.findElement(By.xpath("//input[@name='state']")).sendKeys(userData[6]);
			driver.findElement(By.xpath("//input[@name='postalCode']")).sendKeys(userData[7]);

			WebElement selectIndia = driver.findElement(By.xpath("//select[@name='country']"));

			Select se = new Select(selectIndia);
			se.selectByContainsVisibleText("INDIA");

			driver.findElement(By.xpath("//input[@name='email']")).sendKeys(userData[8]);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys(userData[9]);
			driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys(userData[10]);

			driver.findElement(By.xpath("//div[@class='cb-close']")).click();
			driver.findElement(By.xpath("//input[@name='submit']")).click();

		}

	}
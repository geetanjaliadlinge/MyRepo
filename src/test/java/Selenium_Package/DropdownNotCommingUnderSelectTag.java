package Selenium_Package;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DropdownNotCommingUnderSelectTag {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		optionFromDropdown(driver,"gmail");
	}
		
		public static void optionFromDropdown(WebDriver driver, String optionSelect) throws InterruptedException {
			
			WebElement dropdownBtn = driver.findElement(By.xpath("//button[@class='dropbtn']"));
			dropdownBtn.click();
			
			Thread.sleep(10000);
			List<WebElement> listAll = driver.findElements(By.xpath("//div[@id='myDropdown']/a"));
			
			for(WebElement Option :listAll) {
				if(Option.getText().equalsIgnoreCase(optionSelect)) {
				
					Option.click();
				}
			}
		}		

}

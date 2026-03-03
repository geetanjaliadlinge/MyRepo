package Selenium_Package;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MultiSelectDropdown {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement multiselect= driver.findElement(By.xpath("//select[@id='multiselect1']"));
		Select select= new Select(multiselect);
		
		select.selectByContainsVisibleText("Hyun");
		select.selectByIndex(0);
		select.selectByValue("swiftx");
		select.selectByVisibleText("Audi");
			
		System.out.println("");
		select.deselectByIndex(0);
		System.out.println(select.getFirstSelectedOption().getText());
		
		System.out.println("");
		List<WebElement> allOptions = select.getOptions();
		for (WebElement opt : allOptions) {
			System.out.println(opt.getText());
		}

		select.deSelectByContainsVisibleText("Audi");
		
		System.out.println("");
		List<WebElement> listAll =select.getAllSelectedOptions();
		for(WebElement li:listAll) {
			System.out.println(li.getText());
		}
		
	}

}

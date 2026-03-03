package Selenium_Package;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SingleSelectDropdown {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement singleselect= driver.findElement(By.xpath("//select[@id='drop1']"));
		Select select= new Select(singleselect);
		
		List<WebElement> alloptions = select.getAllSelectedOptions();
		for(WebElement selectedoption :alloptions) {
			System.out.println(selectedoption.getText());
		}
		System.out.println("");
		//WebElement firstoption =select.getFirstSelectedOption();
		System.out.println("First Selected Option: "+select.getFirstSelectedOption().getText());
		
		select.selectByVisibleText("doc 3");
		select.selectByContainsVisibleText("Older");
		select.selectByIndex(3);
		select.selectByValue("def");
		
		System.out.println("Is multi selection allowed ? :" + select.isMultiple());
		
		System.out.println("");
		List<WebElement> allOptionsFromDropdown = select.getOptions();

		for (WebElement opt : allOptionsFromDropdown) {
			System.out.println(opt.getText());
		}

		

	}

	
}

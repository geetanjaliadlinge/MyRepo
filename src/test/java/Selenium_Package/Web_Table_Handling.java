package Selenium_Package;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Web_Table_Handling {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().reset();
		driver= new ChromeDriver();
		driver.get("https://vinothqaacademy.com/webtable/");
		driver.manage().window().maximize();
		
		WebElement table1 = driver.findElement(By.xpath("//table[@id='myTable']"));
		List<WebElement> firstRow = table1.findElements(By.xpath("//tbody//tr[1]//td"));
		
		for (WebElement row : firstRow) {
			System.out.println(row.getText());
		}

		firstRow.clear();
		firstRow = driver.findElements(By.xpath("//table[@id='myTable']//tbody//tr//td[2]"));

		System.out.println("");
		System.out.println(driver.findElement(By.xpath("//td[text()='UI/UX Designer']")).getText());

		
		List<WebElement> secondRow = table1.findElements(By.xpath("//tbody//tr[2]//td"));
		
		for (WebElement row1 : secondRow) {
			System.out.println(row1.getText());
		}

//		firstRow.clear();
//		firstRow = driver.findElements(By.xpath("//table[@id='myTable']//tbody//tr//td[3]"));

		

		
	}

}

package Selenium_Package;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AdvanceActions {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Actions actions = new Actions(driver);

		//actions.contextClick().build().perform();
		
		//Keyboard Action
		actions.sendKeys(driver.findElement(By.xpath("//input[@class='lNPl8b']")),"Mobiles").click().build().perform();
		actions.keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
		
		//Mouse Hover Action
    	actions.moveToElement(driver.findElement(By.xpath("//a[@class='ol1oIH']"))).build().perform();
		Thread.sleep(5000);
		
		//Scrolling
		actions.scrollToElement(driver.findElement(By.xpath("(//div[@class='RG5Slk'])[13]"))).build().perform();
    	Thread.sleep(5000);
    	
    	//Drag and Drop Actions
    	driver.navigate().to("https://jqueryui.com/droppable/");

		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));

		WebElement source = driver.findElement(By.cssSelector("#draggable"));
		WebElement target = driver.findElement(By.cssSelector("#droppable"));

//		actions.clickAndHold(source).pause(Duration.ofSeconds(2)).moveToElement(target).release(source).build()
//				.perform();

		actions.dragAndDrop(source, target).build().perform();


		
		
		
		


		
	}

}

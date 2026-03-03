package Selenium_Package;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Multiple_Windows_Handling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[@id='selenium143']")).click();
		
		String CurrentWindow = driver.getWindowHandle();
		Set<String> newWindows = driver.getWindowHandles();
		
		for(String handle : newWindows) {
			if(!(handle.equals(CurrentWindow))) {
				driver.switchTo().window(handle);
			}
		}
		
		System.out.println(driver.findElement(By.xpath("//a[text()='How to create projects in Eclipse IDE?']")).getText());
		Thread.sleep(1000);
		driver.close();
		
		System.out.println(driver.switchTo().window(CurrentWindow).findElement(By.xpath("//a[text()='Open a popup window']")).getText());
			
	}

}

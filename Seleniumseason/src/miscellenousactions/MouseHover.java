package miscellenousactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseHover {

	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://www.spicejet.com/");
		 driver.manage().window().maximize();
	}
	
	@Test
	
	public void mouseOverTest() {
		
		Actions action= new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[text()='Add-ons']")))
		.pause(3000);
		action.moveToElement(driver.findElement(By.xpath("//div[text()='BagProtekt']")))
		.pause(3000)
		.build()
		.perform();
		
	}
	
	
	@AfterMethod
	
	public void end() {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

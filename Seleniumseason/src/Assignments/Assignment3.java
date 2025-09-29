package Assignments;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment3 {

	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		driver =new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
	public void flipkartTest() {
		
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[contains(text(),'Fashion')]")))
		.pause(3000);
		action.moveToElement(driver.findElement(By.xpath("(//span[@class='_3Pzn-c'])[4]")))
		.pause(3000)
		/*action.click(driver.findElement(By.xpath("//a[contains(text(),'Men's Casual Shoes')]")))*/
		.build()
		.perform();

	}
	
	
	@AfterMethod
	
	public void end() {
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
	}
			
			
}

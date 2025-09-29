package Assignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment7 {
	
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.manage().window().maximize();
		
	}
	@Test
	public void alertsHandling() throws InterruptedException {
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Alert')]")).click();
		
		Alert alert = driver.switchTo().alert();	
		
		String Alertexpected=alert.getText();
		
		Assert.assertEquals(Alertexpected,"I am a JS Alert");
		
		Thread.sleep(3000);
		
		alert.accept();
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Confirm')]")).click();
		
		alert = driver.switchTo().alert();
		
		String Alertexpected1=alert.getText();
		
		Assert.assertEquals(Alertexpected1,"I am a JS Confirm");
		
		Thread.sleep(3000);
		
		alert.dismiss();
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Prompt')]")).click();
		
		alert = driver.switchTo().alert();
		
		String Alertexpected2=alert.getText();
		
		Assert.assertEquals(Alertexpected2,"I am a JS prompt");
		
		alert.sendKeys("selenium");
		
		Thread.sleep(3000);
		
		alert.accept();
	}
	
	@AfterMethod
	public void teardown()
	{
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.quit();
	}




}

package Windowhandling;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleWindowsHAndling2 {
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://adactinhotelapp.com/");
		 driver.manage().window().maximize();
	}
	
	@Test
	
	public void MultipleWindowHandlingTest() throws InterruptedException {
		
		String homeWindowID=driver.getWindowHandle();
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		Thread.sleep(3000);
		
		Set<String> allWindowsID=driver.getWindowHandles();
		
		//logic for each window
		
		for(String windowId:allWindowsID) {
			
			driver.switchTo().window(windowId);
			
			if(driver.getTitle().equals("Not found")) {
				
				break;
			}
			
		}
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		Thread.sleep(3000);
		
		//switching to homewindow
		driver.switchTo().window(homeWindowID);
		
		driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		
		allWindowsID=driver.getWindowHandles();
		
		for(String windowId:allWindowsID) {
			
			driver.switchTo().window(windowId);
			
			Thread.sleep(2000);
			
			if(driver.getTitle().equals("TestFlight - Apple")) {
				
				break;
			}
			
		}
		
		driver.findElement(By.xpath("//a[contains(text(),'Terms of Service')]")).click();
		
		Thread.sleep(3000);
		
		allWindowsID=driver.getWindowHandles();
		
		for(String windowId:allWindowsID) {
			
			driver.switchTo().window(windowId);
			
			Thread.sleep(2000);
			
			if(driver.getTitle().equals("Legal - Apple Media Services - Apple")) {
				
				break;
			}
			
	}
		
		driver.findElement(By.xpath("//a[contains(@class,'typography-tout')]")).click();
		
		Thread.sleep(3000);
		
		driver.switchTo().window(homeWindowID);
	}
	
	
	@AfterMethod
	
	public void end() {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
	}
	

	

}

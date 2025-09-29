package ExtraTopics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class FileUpload {
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://practice.expandtesting.com/upload");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	
	public void fileUploadTest() throws InterruptedException {
		
		WebElement upload=driver.findElement(By.xpath("//input[@id='fileInput']"));
		upload.sendKeys("D:\\FLM2ndJuneWS\\adactin1.png");
		Thread.sleep(3000);
		
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();",driver.findElement(By.xpath("//button[@type='submit']")));
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='container']/h1")).getText(), "File Uploaded!"); 
		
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

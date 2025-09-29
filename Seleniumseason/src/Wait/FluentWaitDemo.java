package Wait;


import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class FluentWaitDemo {

	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://bonigarcia.dev/selenium-webdriver-java/slow-calculator.html");
		 driver.manage().window().maximize();
		 
		 
	}
	
	@Test
	
	public void WaitTest() {
		
		
		driver.findElement(By.xpath("//span[text()='2']")).click();
		driver.findElement(By.xpath("//span[text()='+']")).click();
		driver.findElement(By.xpath("//span[text()='3']")).click();
		driver.findElement(By.xpath("//span[text()='=']")).click();
		
		FluentWait<WebDriver> myWait=new FluentWait<WebDriver>(driver)
		.withTimeout(Duration.ofSeconds(30))
		.pollingEvery(Duration.ofMillis(200))
		.ignoring(NoSuchElementException.class);
		
		myWait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//span[@class='spinner-border']")));

		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='screen']")).getText(),"5");
				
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

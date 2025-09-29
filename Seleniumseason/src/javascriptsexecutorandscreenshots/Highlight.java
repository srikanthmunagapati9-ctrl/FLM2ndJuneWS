package javascriptsexecutorandscreenshots;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Highlight {
	
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void loginTest( ) throws InterruptedException{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(3000);
		
		WebElement usernamebox=driver.findElement(By.xpath("//input[@name='username']"));
		js.executeScript("arguments[0].style.border='3px solid red'", usernamebox);
		usernamebox.sendKeys("reyaz0806");
		Thread.sleep(3000);
		
		WebElement passwordbox=driver.findElement(By.xpath("//input[@name='password']"));
		js.executeScript("arguments[0].style.border='3px solid red'", passwordbox);
		passwordbox.sendKeys("reyaz123");
		Thread.sleep(3000);
		
		WebElement loginButton=driver.findElement(By.xpath("//input[@name='login']"));
		js.executeScript("arguments[0].style.border='3px solid red'", loginButton);
		loginButton.click();
		Thread.sleep(3000);
		
		
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Search Hotel");
		
		WebElement logoutButton=driver.findElement(By.xpath("//a[text()='Logout']"));
		js.executeScript("arguments[0].style.border='3px solid red'", logoutButton);
		logoutButton.click();
		Thread.sleep(3000);
		
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Logout");
		
		WebElement loginAgain=driver.findElement(By.xpath("//a[text()='Click here to login again']"));
		js.executeScript("arguments[0].style.border='3px solid red'", loginAgain);
		loginAgain.click();
		Thread.sleep(3000);
		
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
		
		Thread.sleep(1000);
		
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

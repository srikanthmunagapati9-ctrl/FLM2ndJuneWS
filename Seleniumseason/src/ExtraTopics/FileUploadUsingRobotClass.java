package ExtraTopics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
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


public class FileUploadUsingRobotClass {
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://imgur.com/meme-generator");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	
	public void fileUploadTest() throws InterruptedException, AWTException  {
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@title='Picsart']")));
		driver.findElement(By.xpath("//button[@id='uploads-category']")).click();
		Thread.sleep(3000);
		WebElement upload=driver.findElement(By.xpath("(//input[@type='file'])[3]/parent::label//*[name()='svg']"));
		upload.click();
		//upload.sendKeys("D:\\FLM2ndJuneWS\\adactin1.png");
		
		//code for path
		StringSelection path=new StringSelection("D:\\FLM2ndJuneWS\\adactin1.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null);
		
		Thread.sleep(5000);
		Robot rb= new Robot();
		
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		rb.delay(3000);
		
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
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

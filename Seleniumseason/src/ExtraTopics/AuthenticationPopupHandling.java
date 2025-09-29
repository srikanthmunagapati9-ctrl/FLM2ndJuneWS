package ExtraTopics;

import static org.testng.Assert.expectThrows;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AuthenticationPopupHandling {
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://the-internet.herokuapp.com/basic_auth");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	
	public void popupHandlingTest() throws InterruptedException, AWTException {
		
		 String username="admin";
		 StringSelection usernameselect= new StringSelection(username);
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(usernameselect, null);
		 
		 Thread.sleep(5000);
		 
		 Robot r1=new Robot();
		 
		 r1.keyPress(KeyEvent.VK_CONTROL);
		 r1.keyPress(KeyEvent.VK_V);
		 r1.keyRelease(KeyEvent.VK_V);
		 r1.keyRelease(KeyEvent.VK_CONTROL);
		 
		 r1.keyPress(KeyEvent.VK_TAB);
		 r1.keyRelease(KeyEvent.VK_TAB);
		 
		 r1.keyPress(KeyEvent.VK_CONTROL);
		 r1.keyPress(KeyEvent.VK_V);
		 r1.keyRelease(KeyEvent.VK_V);
		 r1.keyRelease(KeyEvent.VK_CONTROL);
		 
		 r1.delay(3000);
		 
		 r1.keyPress(KeyEvent.VK_ENTER);
		 r1.keyRelease(KeyEvent.VK_ENTER);
		 
		 Thread.sleep(3000);
		 
		 Assert.assertEquals(driver.findElement(By.xpath("//h3[text()='Basic Auth']/following-sibling::p")).getText().trim(), "Congratulations! You must have the proper credentials.");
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

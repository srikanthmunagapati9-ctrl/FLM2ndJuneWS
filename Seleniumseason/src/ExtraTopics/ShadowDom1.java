package ExtraTopics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShadowDom1 {
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("http://watir.com/examples/shadow_dom.html");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	
	public void shadowDomTest()  {
		
		WebElement shadowHost1 =driver.findElement(By.xpath("//div[@id='shadow_host']"));
		SearchContext shadowRoot= shadowHost1.getShadowRoot();
		//WebElement textBox=shadowRoot.findElement(By.xpath("input[type='text'"));
		WebElement textBox= shadowRoot.findElement(By.cssSelector("input[type='text'"));
		textBox.sendKeys("flm22ndjune");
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

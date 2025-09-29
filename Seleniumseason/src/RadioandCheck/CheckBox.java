package RadioandCheck;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import graphql.Assert;

public class CheckBox {

		WebDriver driver;
		@BeforeMethod
		
		public void setup() {
			
			 driver = new ChromeDriver();
			 driver.get("https://echoecho.com/htmlforms09.htm");
			 driver.manage().window().maximize();
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		
		@Test(description="To validate default check boxes in app",enabled = false)
		
		public void checkBoxTest1() {
			
			Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
			Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
			Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		}
		
		@Test(description="To validate all check boxes in app",enabled = false)
		
		public void checkBoxTest2() throws InterruptedException {
			
			List<WebElement> allChecks=driver.findElements(By.xpath("//td[@class='table5']/input[@type='checkbox']"));
			
			for(WebElement checks:allChecks) {
				
				if(checks.isSelected()) {
					
					checks.click();
					Thread.sleep(2000);
				}
			}
			
			//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
			//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
			//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
			
			for(WebElement checks:allChecks) {
				
				Assert.assertFalse(checks.isSelected());
			}
			
		}
		
		@Test(description="To validate all check boxes when unselected in app",enabled = true)
		
		public void checkBoxTest3() throws InterruptedException {
			
			List<WebElement> allChecks=driver.findElements(By.xpath("//td[@class='table5']/input[@type='checkbox']"));
			
			for(WebElement checks:allChecks) {
				
				if(!checks.isSelected()) {
					
					checks.click();
					Thread.sleep(2000);
				}
			}
			
			//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
			//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
			//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
			
			for(WebElement checks:allChecks) {
				
				Assert.assertTrue(checks.isSelected());
			}
			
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

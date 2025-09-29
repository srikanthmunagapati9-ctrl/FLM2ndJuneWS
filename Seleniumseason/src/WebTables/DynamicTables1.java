package WebTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DynamicTables1 {

		WebDriver driver;
		@BeforeMethod
		
		public void setup() {
			
			 driver = new ChromeDriver();
			 driver.get("https://www.timeanddate.com/worldclock/");
			 driver.manage().window().maximize();
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		
		@Test
		
		public void webTableTest() {
			
			WebElement table=driver.findElement(By.xpath("//table[@class='zebra fw tb-theme']/child::tbody"));
			
			List<WebElement> rows=table.findElements(By.tagName("td"));
			
			for(WebElement row:rows) {
				
				List<WebElement> cols=driver.findElements(By.tagName("td"));
				for(WebElement col:cols) {
					
					System.out.print(col.getText()+"\td");
				}
				System.out.println();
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


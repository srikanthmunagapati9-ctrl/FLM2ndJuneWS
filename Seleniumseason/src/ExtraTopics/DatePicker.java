package ExtraTopics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DatePicker {
	
	WebDriver driver;
	@BeforeMethod
	
	public void setup() {
		
		 driver = new ChromeDriver();
		 driver.get("https://www.spicejet.com/");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	
	public void shadowDomTest() throws InterruptedException  {
		
		driver.findElement(By.xpath("//div[@data-testid='departure-date-dropdown-label-test-id']")).click();		
		
		String targetDay="15";
		String targetMonth="January";
		String targetYear="2026";
		
		int index1=1;
		int index2=2;
		
		while(true) {
			
			WebElement monthYear1= driver.findElement(By.xpath("(//div[contains(@data-testid,'undefined-month')])["+index1+"]/descendant::div[2]"));
			String textDisplayed1= monthYear1.getText();
			
			WebElement monthYear2= driver.findElement(By.xpath("(//div[contains(@data-testid,'undefined-month')])["+index2+"]/descendant::div[2]"));
			String textDisplayed2= monthYear2.getText();
			
			if((textDisplayed1.contains(targetYear) && textDisplayed1.contains(targetMonth))) {
				
				break;
			}
			else {
				
				driver.findElement(By.xpath("(//*[local-name()='svg'])[18]")).click();
				Thread.sleep(2000);
				index1=index1+2;
				index2=index2+2;
				
				
			}
			
			String part1="//div[@data-testid='undefined-month-";
			String part2="']/descendant::div[text()='";
			String part3="']";

			driver.findElement(By.xpath(part1+targetMonth+"-"+targetYear+part2+targetDay+"']")).click();
			
			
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

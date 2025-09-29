package linktesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinksTesting3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		 	
		WebElement block=driver.findElement(By.xpath("//*[@id=\"navFooter\""
				+ "]/div[1]/div/div[5]"));
		List<WebElement> Allblocks=block.findElements(By.tagName("a"));
		System.out.println(Allblocks.size());
		
		for(int i=0;i<Allblocks.size();i++) {
			
			WebElement links=Allblocks.get(i);
			System.out.println(links.getText());
			System.out.println(links.getDomAttribute("href"));
			links.click();
			Thread.sleep(1000);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			Thread.sleep(1000);
			driver.navigate().back();
			Thread.sleep(1000);
			block=driver.findElement(By.xpath("//*[@id=\"navFooter\""
					+ "]/div[1]/div/div[5]"));
			Allblocks=block.findElements(By.tagName("a"));
		}
		
		Thread.sleep(2000);
		driver.quit();
	}

}

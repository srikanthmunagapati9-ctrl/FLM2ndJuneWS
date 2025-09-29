package Webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods3 {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver= new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		
		System.out.println(driver.getWindowHandle());
				
		driver.manage().window().maximize();
		
		
		Thread.sleep(3000);
		
		driver.quit();

		  

	}

}

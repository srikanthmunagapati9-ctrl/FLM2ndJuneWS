package linktesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTesting2 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		WebElement NewRegisterUser=driver.findElement(By.linkText("New User Register Here"));
		
		System.out.println(NewRegisterUser.getAttribute("href"));
		NewRegisterUser.click();
		System.out.println(driver.getCurrentUrl());		
		driver.quit();

	}
	


}

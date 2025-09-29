package linktesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTesting1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		WebElement ForgotPassword=driver.findElement(By.linkText("Forgot Password?"));

		//isdisplayed
		
		System.out.println(ForgotPassword.isDisplayed());//true
		System.out.println(ForgotPassword.getText());//forgot password?
		
		//click
		
		ForgotPassword.click();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		

		driver.navigate().back();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		driver.quit();

	}
	


}

package droptesting;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FirstSelectOptionDemo1 {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/book-a-free-demo");
		driver.manage().window().maximize();
		
		WebElement CountryDropDown=driver.findElement(By.id("Form_getForm_Country"));
		Select s1= new Select(CountryDropDown);
		System.out.println(s1.getFirstSelectedOption().getText());
		
		
		WebElement NoofEmployesDropDown=driver.findElement(By.id("Form_getForm_NoOfEmployees"));
		Select s2= new Select(NoofEmployesDropDown);
		System.out.println(s2.getFirstSelectedOption().getText());
		
		driver.quit();
	}

}

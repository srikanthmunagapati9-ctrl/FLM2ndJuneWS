package droptesting;

import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AllOptionsInDropDownDemo2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/book-a-free-demo");
		driver.manage().window().maximize();
		
		WebElement CountryDropDown=driver.findElement(By.id("Form_getForm_Country"));
		Select s1=new Select(CountryDropDown);
		List<WebElement> AllItems=s1.getOptions();
		
		System.out.println(AllItems.size()-1);
		
		for(int i=1;i<AllItems.size();i++) {
			
			System.out.println(AllItems.get(i).getText());
		}
		
		Thread.sleep(1000);
		driver.quit();
	}

}

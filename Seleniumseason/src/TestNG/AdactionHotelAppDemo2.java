package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import dev.failsafe.internal.util.Assert;

public class AdactionHotelAppDemo2 {
	
	@BeforeMethod
	
	public void setUp() {
		
		System.out.println("Start Browser");
		System.out.println("Luanch Browser");
		
	}
	
	@AfterMethod
	
	public void setUp2() {
		
		System.out.println("End Browser");	
	}

	@Test(priority =2)
	
	public void Login() {
		
		
		org.testng.Assert.assertTrue(true);
		System.out.println("Login Page");
		
		
		
	}
	
	@Test(priority = 1)
	
	public void registrartion() {
		
		
		System.out.println("Register Page");
		
		
	}
	
	@Test(priority = 3)
	
	public void forgotPassword() {
		
		
		System.out.println("ForgotPassword");
	}
	
	@Test(priority = 4,dependsOnMethods = "Login")
	
	public void changePassword() {
		
		
		System.out.println("ChangePassword");
	}
}

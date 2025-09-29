package TestNG;

import org.testng.annotations.Test;

import dev.failsafe.internal.util.Assert;

public class AdactionHotelAppDemo1 {

	@Test(priority =2)
	
	public void Login() {
		
		System.out.println("Strat Browser");
		System.out.println("Luanch Browser");
		org.testng.Assert.assertTrue(false);
		System.out.println("Login Page");
		System.out.println("End Browser");
		
		
	}
	
	@Test(priority = 1)
	
	public void registrartion() {
		
		System.out.println("Strat Browser");
		System.out.println("Luanch Browser");
		System.out.println("Register Page");
		System.out.println("End Browser");
		
		
	}
	
	@Test(priority = 3)
	
	public void forgotPassword() {
		
		System.out.println("Strat Browser");
		System.out.println("Luanch Browser");
		System.out.println("ForgotPassword");
		System.out.println("End Browser");
	}
	
	@Test(priority = 4,dependsOnMethods = "Login")
	
	public void changePassword() {
		
		System.out.println("Strat Browser");
		System.out.println("Luanch Browser");
		System.out.println("ChangePassword");
		System.out.println("End Browser");	
	}
}

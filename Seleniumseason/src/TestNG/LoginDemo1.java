package TestNG;

import org.testng.annotations.Test;

public class LoginDemo1 {
	
	@Test
	
	public void validUserNameAndValidPassword() {
		
		System.out.println("Login succesful....");
	}
	
	@Test
	
	public void invalidUserNameAndValidPassword() {
		
		System.out.println("Error message...");
	}
	
	@Test
	
	public void validUserNameAndInValidPassword() {
		
		System.out.println("Error message...");
	}

	@Test
	
	public void invalidUserNameAndInValidPassword() {
		
		System.out.println("Error message...");
	}
	
	@Test
	
	public void emptyUserNameAndEmptyPassword() {
		
		System.out.println("Error message...");
	}
	
	@Test
	
	public void emptyUserNameAndSomePassword() {
		
		System.out.println("Error message...");
	}
	
	@Test
	
	public void someUserNameAndEmptyPassword() {
		
		System.out.println("Error message...");
	}

	@Test
	
	public void emailVerificationPending() {
		
		System.out.println("Error message...");
	}
}

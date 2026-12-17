package testprioritization;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewTest2 {
	
	@BeforeMethod 
	void login() {
		
		System.out.println("This is before method :-Login pge");
		
	}
	@AfterMethod
	void logout()
	
	{
		System.out.println("This is After method :-Loginout");

	}
	@Test(priority=2)
	void search(){
		
		System.out.println("This is search");

	}
	@Test(priority=1)
	void advsearch() {
		System.out.println("This is advance search ");
	}
	
}

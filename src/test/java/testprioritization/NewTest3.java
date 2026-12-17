package testprioritization;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NewTest3 {

	
	@BeforeClass
	void login () {
		
		System.out.println("Login");
		
	}
	@Test
	void dashBoard() {
		System.out.println("Dashboard");
		
	}
	@Test
	void getOrdersId() {
		System.out.println("Orders ID");

		
	}
	@Test
    void getOrdersRng() {
		
		System.out.println("ORders Range");

	}
	@AfterClass
    void logout() {
    	
    	System.out.println("Logout");
    	
    	
    }
}


package CheckAnnonationsCases;

import org.testng.annotations.*;

public class ToTestAnnotation1 {
	
	@BeforeTest
	public void login() {
		
		
		System.out.println("BeforeTest");
	}
	@Test(priority=5)
    public void Dashboard() {
		 
		
		System.out.println("M5  ");
	}

	@Test(priority=6)
    public void Adminpanel () {
	
	
	System.out.println("M6");
}
   @AfterTest
public void logout() {
		
		
		System.out.println("AfterTest");
}
   
}

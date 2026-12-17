package testprioritization;

import org.testng.annotations.Test;

// Open applicatioin 
// Login to App 
// Logout from app

public class NewTest1
{
	@Test(priority=1)
	public void openapp()
	{
		System.out.println("App opened :Priority 1");
	}
	
	@Test(priority=3)
	public void Logout()
	{
		System.out.println("App logout :Priority 3");
	}
	
	@Test(priority=2)
	public void Login()
	{
		System.out.println("App login :Priority 2");
	}
}

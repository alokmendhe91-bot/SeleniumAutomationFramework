package CheckAnnonationsCases;

import org.testng.annotations.*;


public class CheckAnnotatioin2 {
	
	@BeforeSuite
	public void login() {
		
		
		System.out.println("BeforeSuite");
	}
		
		@Test(priority=1)
		public void login2() {
			
			
			System.out.println("M1");
		}
		@Test(priority=2)
	    public void Dashboard2() {
			
			
			System.out.println("M2  ");
		}

		@Test(priority=3)
	    public void Adminpanel2 () {
		
		
		System.out.println("M3 ");
	   }
	   @Test(priority=4)
	public void logout2() {
			
			
			System.out.println("M4");
		}
	   @AfterSuite
	   public void logout() {
	   		
	   		
	   		System.out.println("AfterSuite");
	   }
	}



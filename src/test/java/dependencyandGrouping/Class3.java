package dependencyandGrouping;

import org.testng.annotations.Test;

public class Class3 {

	
	@Test(groups= {"regression"})
	public void paymentTest() {
		
		
		System.out.println("Class3 - Payment Test - Regression");
	}
}

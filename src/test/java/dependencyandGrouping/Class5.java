package dependencyandGrouping;

import org.testng.annotations.Test;

public class Class5 {
	
	@Test(groups= {"sanity","regression","functional"})
	public void logout() {
		
		
		System.out.println("Class 5-logout- sanity,regression");
	}

}

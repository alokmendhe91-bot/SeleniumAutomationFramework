package dependencyandGrouping;

import org.testng.annotations.Test;

public class Class1 {

	    @Test(groups = {"sanity"})
	    public void loginTest() {
	        System.out.println("Class1 - Login Test - Sanity");
	    }

}

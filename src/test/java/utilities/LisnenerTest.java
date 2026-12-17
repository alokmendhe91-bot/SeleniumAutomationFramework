package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class LisnenerTest implements ITestListener{// ITestListener is an interface 
	
	public void onStart(ITestContext context) {
	    System.out.println("on start ");
	  }

	  
	public  void onTestStart(ITestResult result) {
		 System.out.println("on Teststart ");
	  }

	  /**
	   * Invoked each time a test succeeds.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SUCCESS
	   */
	public void onTestSuccess(ITestResult result) {
		 System.out.println("on TestSuccess ");
	  }

	  /**
	   * Invoked each time a test fails.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#FAILURE
	   */
	public void onTestFailure(ITestResult result) {
		 System.out.println("on TestFail");
	  }
      
	  /**
	   * Invoked each time a test is skipped.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SKIP
	   */
	public void onTestSkipped(ITestResult result) {
		 System.out.println("on Test Skipped");
	  }
	
	public void onFinish(ITestContext context) {
		    System.out.println("On Test Finish");
		  }
	
	

}

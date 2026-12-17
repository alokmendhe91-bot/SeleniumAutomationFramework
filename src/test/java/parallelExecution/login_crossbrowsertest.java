package parallelExecution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
// This test will execute on 3 different bro
public class login_crossbrowsertest {

	
	WebDriver driver;
	
	WebDriverWait wait;
	
	private static final String  LOGINURL1="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";	
	
	@BeforeClass
	@Parameters({"browser"})//browser is  name of varible from testng.xml
	void setup(String br) throws InterruptedException//br store value of variable (browser) from testng.xml
	{
	switch(br)	// Switch case statements in which the dr  which contain the browser value is used to check the condition 
	{
	
	case "chrome": driver=new ChromeDriver(); break;
	case "edge": driver=new EdgeDriver(); break;
	case "firefox": driver=new FirefoxDriver(); break;
	default:System.out.println("Invalid browser");return;
	}
	wait= new WebDriverWait(driver,Duration.ofSeconds(15));
	driver.manage().window().maximize();
	Thread.sleep(3000);
		
	}
	
	@Test()
	void logintest() {
		
	driver.get(LOGINURL1);	
	wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.xpath("//input[@placeholder='Username']"))).sendKeys("Admin");
	
	wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.xpath("//input[@placeholder='Password']"))).sendKeys("admin123");
	
	wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.xpath("//button[@type='submit']"))).click();
		
	String actualresult=driver.getCurrentUrl();
	String Expectedresult="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	Assert.assertEquals(actualresult, Expectedresult);
	System.out.println(actualresult);
	}
	
	
	
	@AfterClass
	void tearDown() {
		
		if(driver!=null) {
		driver.quit();	
		}
	}
	
}

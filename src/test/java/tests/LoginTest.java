package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import page.LoginPage;
 
public class LoginTest {

	WebDriver driver;
	
	
	@BeforeClass
	public void setup() 
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// implicit wait 
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
	}
	@Test
	public void Login() {
		
		LoginPage obj = new LoginPage(driver);
		obj.LoginHrm("Admin","admin123");
//		obj.setUserName("Admin");
//		obj.setPassword("admin123");
//		obj.clickLoginButton();
		
		
	}
	
	@AfterClass 
	public void tearDown()
	{
		driver.quit();
	}
}

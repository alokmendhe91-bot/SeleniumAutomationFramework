package Dataprovider;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;


 public class LoginDemo{
	 
	 WebDriver driver;
	 WebDriverWait wait;
	 
	 //Public is an Access modifier and can access through other classes.
	 // Static variable belongs to class rather than individual object , its shared with all the object 
	 // Final it cannot be reassign 
	 public static final String LOGIN_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	 
	 @BeforeClass
	 public void setup() {
		 
		 driver = new ChromeDriver();
		 wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		 driver.manage().window().maximize();
	 }
	 @BeforeMethod
	 public void openLoginPage() {
		
		 
		 driver.manage().deleteAllCookies();
		 driver.get(LOGIN_URL);
		 
	 }
	 @Test(dataProvider="dp")// under the test annotation dataprovider is an attribute just like priority 
	 public void login(String username,String password,String expected ) {
		 
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//input[@placeholder='Username']")))
	                .sendKeys(username);

	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//input[@placeholder='Password']")))
	                .sendKeys(password);

	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//button[@type='submit']")))
	                .click();
	        
	     //   to check the user navigated to the dashboard when valid values are passed to login method by Dataprovider. 
	        if (expected.equals("valid")) {
	        	
	       boolean dashboard = wait.until(ExpectedConditions.urlContains("dashboard"));
	        Assert.assertTrue(dashboard,
                    "Login should succeed for: " + username);
	        }
	        else {
	        	
	        	String error= wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//p[contains(@class,'oxd-alert-content-text')]"))).getText();
	        	Assert.assertEquals(error, "incorrect credentials");
	        }
	 }
	 
	 @DataProvider(name="dp")
	 public Object[][] loginData() {
		 
		 Object data [][]= {
				 	{"Admin", "admin123", "valid"},
	                {"Admin", "admin13", "invalid"},
	                {"wrongUser", "admin123", "invalid"},
	                {"wrongUser", "wrongpass", "invalid"}		 
				 
		 }; 
		 return data;
		 
	 }
	
	@AfterClass  
	 public void tearDown() {
		 if (driver!=null) {
			 driver.quit();
		 }
		 
	 }
 }




package assertationssss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;




public class validatedash {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setupbrowser() {
		
		driver = new ChromeDriver();
		wait= new WebDriverWait(driver,Duration.ofSeconds(15));
		driver.manage().window().maximize(); 
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@Test
	void dashboardnavigate() {
	
	
	
	wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.xpath("//input[@placeholder='Username']"))).sendKeys("Admin");
	

	wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.xpath("//input[@placeholder='Password']"))).sendKeys("admin123");
	

	wait.until(ExpectedConditions.visibilityOfElementLocated
			(By.xpath("//button[normalize-space()='Login']"))).click();	
	//button[normalize-space()='Login']
	
	
	String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index1";

	String ActualUrl=driver.getCurrentUrl();
	
//	Assert.assertEquals(expectedUrl, ActualUrl);//
	
	SoftAssert soft = new SoftAssert();
	soft.assertEquals(expectedUrl, ActualUrl);
	
	System.out.println("CAse passed");
	soft.assertAll();	
	
	
	
	}
	@AfterClass
	public void tearDown() {
		
		driver.quit();
	}

}

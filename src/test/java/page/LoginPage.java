package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	// Constructor 
	
	public LoginPage(WebDriver driver){
		
		this.driver=driver;
	}
	
		
	// Locators
	
By username_txt=By.xpath("//input[@placeholder='Username']");	

By password_txt=By.xpath("//input[@placeholder='Password']");

By login_button=By.xpath("//button[normalize-space()='Login']");

	
	//Action methods

	public void setUserName(String actual_username) {// user is the value we can send from test method
		
		driver.findElement(username_txt).sendKeys(actual_username);	
	}
	
	public void setPassword(String actual_password) {
		
		driver.findElement(password_txt).sendKeys(actual_password);
		}
	
	public void clickLoginButton() {
		driver.findElement(login_button).click();
	}

	public void LoginHrm(String ursenm,String pssrd) {
		
//		setUserName(ursenm);
//		setPassword(pssrd);
//		clickLoginButton();

		driver.findElement(username_txt).sendKeys(ursenm);	
		driver.findElement(password_txt).sendKeys(pssrd);
		driver.findElement(login_button).click();
	}
}

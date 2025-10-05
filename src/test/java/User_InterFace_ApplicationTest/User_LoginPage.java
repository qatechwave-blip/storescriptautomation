package User_InterFace_ApplicationTest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;

public class User_LoginPage  extends User_BasePage{

	
	
	
public static WebDriver driver;
	
	public User_LoginPage(WebDriver driver)
	{
		super(driver);
	}
	

	 
	
	
	@FindBy (name="username")
	WebElement txt_userid ;
    	@FindBy (name="password")
    	
          WebElement txt_password;
	@FindBy (xpath="//button[normalize-space()='Sign in']")
     WebElement btn_login ;
	
	
	//Action methods
	
	public void  setUserName(String email)
	{
	
		txt_userid.sendKeys(email);
		
	}
	public void setUserPass(String pass)
	{
		txt_password.sendKeys(pass);
	}
	public void signINBTN()
	{
		
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(btn_login));
			btn_login.click();

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
		
		
	
	
	
	
	
	
	
}

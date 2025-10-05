package User_InterFace_ApplicationTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class User_BasePage {
	
	protected WebDriver driver;
	
	public  User_BasePage (WebDriver driver)
	{
		this.driver=driver;
		          
		PageFactory.initElements(driver, this);
	}


}

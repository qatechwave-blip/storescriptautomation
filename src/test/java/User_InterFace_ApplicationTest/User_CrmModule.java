package User_InterFace_ApplicationTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class User_CrmModule extends User_BasePage {
	WebDriver driver;

	public User_CrmModule(WebDriver driver) {
		super(driver);
	}
	
    @FindBy (xpath="(//div[@class='box-body '])[1]")
    WebElement click_Crm;
    
    public void crm_Module() throws Exception
    {
    	
    	Thread.sleep(1000);
    	click_Crm.click();
    }
    
    
    

}

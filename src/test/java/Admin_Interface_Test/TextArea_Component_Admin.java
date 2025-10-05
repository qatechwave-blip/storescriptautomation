package Admin_Interface_Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import utils_Class.FluentWait1;

public class TextArea_Component_Admin {
	
	
	WebDriver driver;
	private static final Logger Log = LogManager.getLogger(Number_component_Admin.class);

	public TextArea_Component_Admin(WebDriver driver) {
		this.driver = driver; // SET THE DRIVER!
		PageFactory.initElements(driver, this);

	}
	
	 @FindBy(xpath = "//*[@id='root']/div/div[1]/div[1]/div/div[2]/div/div[9]")
	    WebElement drag_Textarea;

	    @FindBy  (xpath = "//div[contains(@class,'p-4 mb-4 bg-gray-100 border border-gray-300 rounded')]")
	    WebElement section_drop;
	    
	    @FindBy(xpath = "//div[@class='p-2 bg-gray-300 rounded react-draggable']")
	    private WebElement textAreaFieldAfterDrop;

	    public void drop_NumberField() {
	        Log.info("DraggingTextArea field into the section...");
	        Actions action = new Actions(driver);
	        WebElement source = FluentWait1.fluentWait(driver, drag_Textarea);
	        WebElement target = FluentWait1.fluentWait(driver, section_drop);
	        action.dragAndDrop(source, target).perform();
	        Log.info("TextArea field dropped successfully.");

	        try {
	            FluentWait1.waitForVisibleElement(driver, textAreaFieldAfterDrop);
	            Assert.assertTrue(textAreaFieldAfterDrop.isDisplayed(), "TextArea field drop failed!");
	           
	            Log.info("TextArea Component field is visible after drop. Pass_@");
	        } catch (Exception e) {
	           
	        	Log.error("TextArea Component field not found after drop. Check XPath or drag-drop flow.");
	            throw e;
	        }
	    }


	
	
	

}

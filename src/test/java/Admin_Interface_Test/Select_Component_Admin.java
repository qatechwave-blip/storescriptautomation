package Admin_Interface_Test;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utils_Class.ElementUtil;
import utils_Class.FluentWait1;

public class Select_Component_Admin {
	
	WebDriver driver;
	WebDriverWait wait;
	private static final Logger Log = LogManager.getLogger(Select_Component_Admin.class);

	public Select_Component_Admin(WebDriver driver) {
		this.driver = driver; // SET THE DRIVER!
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}
	
	@FindBy(xpath = "//div[@class='bg-gray-800 rounded mb-2']//div[7]")
	WebElement drag_Select;

	@FindBy(xpath = "//div[contains(@class,'p-4 mb-4 bg-gray-100 border border-gray-300 rounded')]")
	WebElement section_drop;
	
	 @FindBy(xpath = "//div[@class='p-2 bg-gray-300 rounded react-draggable']")
	    private WebElement selectFieldAfterDrop;


	@FindBy(xpath = "//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[1]/div[7]/div[2]/button[2]")
	
	WebElement selEditButton;

	@FindBy(name = "label")
	WebElement txt_labal;

	@FindBy(name = "placeholder")
	WebElement txt_placeholder;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement btn_saveoption;

	// ==== Methods with Wait + Logging ====

	public void drop_SelectField() {
        Log.info("Dragging Name field into the section...");
        Actions action = new Actions(driver);
        WebElement source = FluentWait1.fluentWait(driver, drag_Select);
        WebElement target = FluentWait1.fluentWait(driver, section_drop);
        action.dragAndDrop(source, target).perform();
        Log.info("Name field dropped successfully.");
   
        try {
            FluentWait1.waitForVisibleElement(driver, selectFieldAfterDrop);
            Assert.assertTrue(selectFieldAfterDrop.isDisplayed(), "TextArea field drop failed!");
           
            Log.info("Select Component field is visible after drop. Pass_@");
        } catch (Exception e) {
           
        	Log.error("Select Component field not found after drop. Check XPath or drag-drop flow.");
            throw e;
        }
	}

	public void selEditButton() {
		Log.info("Clicking on Edit icon for Name field...");
		WebElement editBtn = FluentWait1.fluentWait(driver, selEditButton);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", editBtn);
		Log.info("Edit icon clicked.");
	}

	public void enterLabel(String name) {
		Log.info("Entering label name: " + name);
		ElementUtil.sendText(driver, txt_labal, name);
		Log.info("Label entered.");
	}

	public void enterPlaceholder(String pname) {
		Log.info("Entering placeholder: " + pname);
		ElementUtil.sendText(driver, txt_placeholder, pname);
		Log.info("Placeholder entered.");
	}

	public void saveOptions() {
		Log.info("Clicking on Save option...");
		FluentWait1.fluentWait(driver, btn_saveoption).click();
		Log.info("Field configuration saved.");
	}


	
	

}

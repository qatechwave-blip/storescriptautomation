package Admin_Email_TestBox;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils_Class.FluentWait1;

public class Email_TestBox_Admin {

	WebDriver driver;

	public Email_TestBox_Admin(WebDriver driver) {
		this.driver = driver; // SET THE DRIVER!
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//div[@class='bg-gray-800 rounded mb-2']//div[4]")
	WebElement drag_Email;

	@FindBy(xpath = "//div[contains(@class,'p-4 mb-4 bg-gray-100 border border-gray-300 rounded')]")
	WebElement section_drop;

	@FindBy(xpath = "//*[@id='root']//button[contains(@class,'text-curious-blue-600')]")
	WebElement emailEditBtn;

	@FindBy(name = "label")
	WebElement txt_label;

	@FindBy(name = "placeholder")
	WebElement txt_placeholder;

	@FindBy(xpath = "//*[@id='root']//button[normalize-space()='Save']")
	WebElement btn_saveField;

	@FindBy(xpath = "//button[normalize-space()='Publish Form']")
	WebElement btn_publishForm;

	// === Action Methods ====

	public void dragAndDropEmailField() {
		Actions action = new Actions(driver);
		action.dragAndDrop(FluentWait1.fluentWait(driver, drag_Email), FluentWait1.fluentWait(driver, section_drop))
				.perform();
	}

	public void clickEmailEditBtn() {
		FluentWait1.fluentWait(driver, emailEditBtn).click();
	}

	public void enterLabel(String label) {
		FluentWait1.fluentWait(driver, txt_label).sendKeys(label);
	}

	public void enterPlaceholder(String placeholder) {
		FluentWait1.fluentWait(driver, txt_placeholder).sendKeys(placeholder);
	}

	public void saveEmailField() {
		FluentWait1.fluentWait(driver, btn_saveField).click();
	}

	public void publishForm() {
		FluentWait1.fluentWait(driver, btn_publishForm).click();
	}
}

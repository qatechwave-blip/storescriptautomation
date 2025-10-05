package Admin_Interface_Test;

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

	// (xpath="//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[1]/div[2]/div[2]/button[2]")
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[1]/div[5]/div[2]/button[2]")

	// div[2]/div[2]/button[2]
	WebElement emailEditBtn;

	@FindBy(name = "label")
	WebElement txt_label;

	@FindBy(name = "placeholder")
	WebElement txt_placeholder;

	@FindBy(xpath = "//*[@id='root']//button[normalize-space()='Save']")
	WebElement btn_saveField;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div[1]/div[2]/div[2]/div/button")
	WebElement btn_publishForm;

	// === Action Methods ====

	public void dragAndDropEmailField() throws Exception {
		Thread.sleep(1000);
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
		// WebElement publishBtn = FluentWait1.fluentWait(driver, btn_publishForm);

		Actions action = new Actions(driver);
		action.click(btn_publishForm).build().perform();
	}
}

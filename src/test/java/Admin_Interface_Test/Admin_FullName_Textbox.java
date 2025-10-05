package Admin_Interface_Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils_Class.FluentWait1;

public class Admin_FullName_Textbox {

	WebDriver driver;
	WebDriverWait wait;

	public Admin_FullName_Textbox(WebDriver driver) {
		this.driver = driver; // SET THE DRIVER!
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	@FindBy(xpath = "//div[@class='bg-gray-800 rounded mb-2']//div[3]")
	WebElement fullnameTextbox;

	@FindBy(xpath = "//div[contains(@class,'p-4 mb-4 bg-gray-100 border border-gray-300 rounded')]")
	WebElement sectiondrop3;

	@FindBy(xpath = "//div[@class='p-6']//div[4]//div[2]//button[2]")
	WebElement fullNameEditButton;

	@FindBy(name = "label")
	WebElement txt_label;

	@FindBy(name = "placeholder")
	WebElement txt_placeholder;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement btn_saveField;

	@FindBy(xpath = "//button[normalize-space()='Publish Form']")
	WebElement btn_publishForm;

	// Action method

	public void drop_FullNameTextbox() {
		Actions action = new Actions(driver);
		action.dragAndDrop(FluentWait1.fluentWait(driver, fullnameTextbox),
				FluentWait1.fluentWait(driver, sectiondrop3)).perform();
	}

	public void editBtn() {
		FluentWait1.fluentWait(driver, fullNameEditButton).click();
	}

	public void txt_labelName(String label) {
		FluentWait1.fluentWait(driver, txt_label).sendKeys(label);
	}

	public void txt_placeholder(String placeholder) {
		FluentWait1.fluentWait(driver, txt_placeholder).sendKeys(placeholder);
	}

	public void btn_Save() {
		FluentWait1.fluentWait(driver, btn_saveField).click();
	}

	public void publishForm() {
		FluentWait1.fluentWait(driver, btn_publishForm).click();
	}

}

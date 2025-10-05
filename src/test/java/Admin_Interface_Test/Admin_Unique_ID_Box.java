package Admin_Interface_Test;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils_Class.FluentWait1;

public class Admin_Unique_ID_Box {

	WebDriver driver;
	WebDriverWait wait;
	private static final Logger Log = LogManager.getLogger(Admin_Unique_ID_Box.class);

	public Admin_Unique_ID_Box(WebDriver driver) {
		this.driver = driver; // SET THE DRIVER!
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	@FindBy(xpath = "//div[@class='p-2']/div[2]")
	WebElement unique_ID;

	@FindBy(xpath = "//div[contains(@class,'p-4 mb-4 bg-gray-100 border border-gray-300 rounded')]")
	WebElement sectiondrop1;

	@FindBy(xpath = "//div[@id='root']//div[3]//div[2]//button[2]")
	WebElement uniqueIdEditButton;

	@FindBy(name = "label")
	WebElement labelInput;

	@FindBy(name = "placeholder")
	WebElement placeholderInput;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement fieldSaveButton;

	@FindBy(xpath = "//button[normalize-space()='Publish Form']")
	WebElement publishFormBtn;

	By fieldBlockXPath = By.xpath("//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[1]/div[3]/div[2]");

	// Action method

	// drop_UniqueID()

	public void drop_UniqueID() {
		Actions action = new Actions(driver);
		action.dragAndDrop(FluentWait1.fluentWait(driver, unique_ID), FluentWait1.fluentWait(driver, sectiondrop1))
				.perform();
	}
	// clickEditIcon()

	public void clickEditIcon() {
		FluentWait1.fluentWait(driver, uniqueIdEditButton);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", uniqueIdEditButton);
	}
	// setLabelText(String text)

	public void setLabelText(String text) {
		WebElement label = FluentWait1.fluentWait(driver, labelInput);
		label.sendKeys(text);
	}
	// setPlaceholderText(String placeholder)

	public void setPlaceholderText(String placeholder) {
		WebElement place = FluentWait1.fluentWait(driver, placeholderInput);
		place.sendKeys(placeholder);
	}
	// clickFieldSave()

	public void clickFieldSave() {
		WebElement saveBtn = FluentWait1.fluentWait(driver, fieldSaveButton);
		System.out.println(saveBtn.getText());
		saveBtn.click();
	}
	// clickPublishForm()

	public void clickPublishForm() {
		FluentWait1.fluentWait(driver, publishFormBtn).click();
	}
}

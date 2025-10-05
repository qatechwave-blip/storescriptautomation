package Admin_Interface_Test;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utils_Class.FluentWait1;

public class Admin_TestBox extends BasePage {

	private static final Logger Log = LogManager.getLogger(Admin_TestBox.class);

	public Admin_TestBox(WebDriver driver) {
		super(driver);

	}

	@FindBy(css = ".p-2.bg-gray-300.rounded.react-draggable")
	WebElement resizable;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[1]/div[1]/h3")
	WebElement box_Sectionclick;

	@FindBy(xpath = "//input[@class='px-2 py-1 mr-2 border rounded']")
	WebElement txt_SectionName;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement btn_save;

	@FindBy(xpath = "//div[@class='p-2']/div[1]")
	WebElement textDrag;
	@FindBy(xpath = "//div[@class='bg-gray-100 h-[3000vh]']/div/div[1]")
	WebElement sectiondrop;

	@FindBy(xpath = "//div[@class='p-2 bg-gray-300 rounded react-draggable']")
	private WebElement textboxFieldAfterDrop;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[1]/div[2]/div[2]/button[2]")
	WebElement editOption;

	@FindBy(name = "label")
	WebElement txt_labelName;

	@FindBy(name = "placeholder")
	WebElement txt_placeholder;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/div[2]/button[1]")
	WebElement btn_saveBTN;

	@FindBy(xpath = "//button[normalize-space()='Save Form']")
	WebElement btn_saveForm;

	@FindBy(xpath = "//button[normalize-space()='Publish Form']")
	WebElement btn_publish;

	/*
	 * public void resizableBox() throws Exception { // WebElement resizable = //
	 * driver.findElement(By.cssSelector(".p-2.bg-gray-300.rounded.react-draggable")
	 * );
	 * 
	 * Rectangle rect = resizable.getRect(); int originalWidth = rect.getWidth();
	 * int originalHeight = rect.getHeight(); // Calculate the new size (2.2x) int
	 * xOffset = (int) (originalWidth * 1.9); // 2.2x total, so move by 1.2x int
	 * yOffset = (int) (originalHeight * 1.6);
	 * 
	 * Actions actions = new Actions(driver); actions.moveToElement(resizable,
	 * originalWidth / 2 - 1, originalHeight / 2 - 1) // Start at bottom-right
	 * .clickAndHold().moveByOffset(xOffset, yOffset).release().perform();
	 * 
	 * Thread.sleep(1000); Rectangle newRect = resizable.getRect();
	 * System.out.println("Resized to Width: " + newRect.getWidth() + ", Height: " +
	 * newRect.getHeight());
	 * 
	 * Thread.sleep(1000); }
	 */
	public void enterSectionClick() {
		Actions act1 = new Actions(driver);
		act1.doubleClick(FluentWait1.fluentWait(driver, box_Sectionclick)).build().perform();

	}
	// enterName(String cuname)

	public void enterName(String cuname) {
		FluentWait1.fluentWait(driver, txt_SectionName).sendKeys(cuname);
	}
	// btn_SaveOption()

	public void btn_SaveOption() {
		FluentWait1.fluentWait(driver, btn_save).click();
	}
	// textBoxDrag()

	public void textBoxDrag() {
		Actions act2 = new Actions(driver);
		act2.dragAndDrop(FluentWait1.fluentWait(driver, textDrag), FluentWait1.fluentWait(driver, sectiondrop)).build()
				.perform();

		try {
			FluentWait1.waitForVisibleElement(driver, textboxFieldAfterDrop);
			Assert.assertTrue(textboxFieldAfterDrop.isDisplayed(), "❌ Number field drop failed!");

			Log.info(" TestBox Component field is visible after drop. Pass_@");
		} catch (Exception e) {

			Log.error(" TestBox Component field not found after drop. Check XPath or drag-drop flow.");
			throw e;
		}
	}
	// editOptionBTN()

	public void editOptionBTN() {
		FluentWait1.fluentWait(driver, editOption).click();
	}
	// labelName(String lName)

	public void labelName(String lName) {
		FluentWait1.fluentWait(driver, txt_labelName).sendKeys(lName);
	}
	// placehoderName(String placename)

	public void placehoderName(String placename) {
		FluentWait1.fluentWait(driver, txt_placeholder).sendKeys(placename);
	}
// btn_savePlaceOP()

	public void btn_savePlaceOP() {
		FluentWait1.fluentWait(driver, btn_saveBTN).click();
	}
	// saveFormBTN() and publishFormOption()

}

package Admin_Interface_Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils_Class.FluentWait1;

public class Edit_Design_Page {

	WebDriver driver;

	public Edit_Design_Page(WebDriver driver) {
		this.driver = driver; // SET THE DRIVER!
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@placeholder='Search...']")
	WebElement searchBar;

	@FindBy(xpath = "//button[@title='Edit Interface']")
	WebElement btn_Edit;

	@FindBy(css = ".p-2.bg-gray-300.rounded.react-draggable")
	WebElement resizable;

	public void searchBAR(String search) {
		FluentWait1.fluentWait(driver, searchBar).sendKeys(search);
	}

	public void btnEDIT() {
		FluentWait1.fluentWait(driver, btn_Edit).click();
	}
	/*
	 * public void resizableBox() throws Exception { ///WebElement resizable =
	 * driver.findElement(By.cssSelector(".p-2.bg-gray-300.rounded.react-draggable")
	 * );
	 * 
	 * Thread.sleep(1000); Rectangle rect = resizable.getRect();
	 * 
	 * 
	 * int originalWidth = rect.getWidth(); int originalHeight = rect.getHeight();
	 * // Calculate the new size (2.2x) int xOffset = (int) (originalWidth * 1.2);
	 * // 2.2x total, so move by 1.2x int yOffset = (int) (originalHeight * 1.9);
	 * 
	 * Actions actions = new Actions(driver); actions.moveToElement(resizable,
	 * originalWidth / 2 - 1, originalHeight / 2 - 1) // Start at bottom-right
	 * .clickAndHold() .moveByOffset(xOffset, yOffset) .release() .perform();
	 * 
	 * Thread.sleep(1000); Rectangle newRect = resizable.getRect();
	 * System.out.println("Resized to Width: " + newRect.getWidth() + ", Height: " +
	 * newRect.getHeight());
	 * 
	 * 
	 * 
	 * }
	 * 
	 * 
	 */

}

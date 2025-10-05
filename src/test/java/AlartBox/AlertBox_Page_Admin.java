package AlartBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;
import utils_Class.FluentWait1;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AlertBox_Page_Admin extends BaseClass{
	

    WebDriver driver;
    private static final Logger Log = LogManager.getLogger(AlertBox_Page_Admin.class); //  Log4j logger

    public AlertBox_Page_Admin(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Input field with actual placeholder
    @FindBy(xpath = "//input[@placeholder='Type confirmation text here']")
    WebElement confirmationInput;

    // Confirm / Accept button
    @FindBy(xpath = "//button[normalize-space()='Confirm & Save']")
    WebElement confirmButton;

    //  Optional cancel button
    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    WebElement cancelButton;

    //  Method to type and confirm
    public void typeTextAndConfirm(String text) {
        Log.info("Waiting for confirmation input field...");
        FluentWait1.fluentWait(driver, confirmationInput).clear();
        Log.info("Typing confirmation text: " + text);
        confirmationInput.sendKeys(text);

        Log.info("Clicking on Confirm/Accept button...");
        FluentWait1.clickElementSafely(driver, confirmButton);
        Log.info("Confirmation submitted successfully.");
    }

    //  Optional: cancel action
    public void cancelConfirmation() {
        Log.info("Clicking on Cancel button...");
        FluentWait1.clickElementSafely(driver, cancelButton);
        Log.info("Confirmation cancelled.");
    }
    
    
    //Toast message verification method
    public boolean isToastMessageVisible(String expectedMessage) {
        try {
            Log.info("Waiting for toast message to appear...");

            WebElement toastElement = FluentWait1.fluentWait(driver,
                driver.findElement(By.xpath("//div[contains(@class,'Toastify')]")));

            String actualMessage = toastElement.getText();
            Log.info("Toast message shown: " + actualMessage);

            return actualMessage.contains(expectedMessage);

        } catch (Exception e) {
            Log.error("Toast message not found or timeout: " + e.getMessage());
            return false;
        }
    }
}





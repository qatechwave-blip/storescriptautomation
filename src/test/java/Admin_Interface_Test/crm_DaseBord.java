package Admin_Interface_Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;

public class crm_DaseBord extends BasePage {

	WebDriver driver;

	public crm_DaseBord(WebDriver driver) {

		super(driver);

	}

	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div[2]/div/div/div[1]")
	WebElement crm_Click;

	// Action method
	public void crmModule() {
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		mywait.until(ExpectedConditions.elementToBeClickable(crm_Click));
		crm_Click.click();
	}

}

package Admin_Interface_Test;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BaseClass;

public class LoginPage extends BasePage {

	public static final Logger Log = LogManager.getLogger(BaseClass.class);
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(BaseClass.admindriver);
	}

	@FindBy(name = "email")
	WebElement txt_userid;
	@FindBy(name = "password")

	WebElement txt_password;
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement btn_login;

	// Action methods

	public void setUserName(String email) {

		txt_userid.sendKeys(email);

	}

	public void setUserPass(String pass) {
		txt_password.sendKeys(pass);
	}

	public void signINBTN() {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(btn_login));
			btn_login.click();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

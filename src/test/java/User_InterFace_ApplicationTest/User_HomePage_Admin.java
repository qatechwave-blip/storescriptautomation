package User_InterFace_ApplicationTest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils_Class.FluentWait1;

public class User_HomePage_Admin extends User_BasePage {

	WebDriver driver;

	public User_HomePage_Admin(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[@class=\"grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6\"]/div[2]/div")
	WebElement btn_admin;

	@FindBy(xpath = "//li[3]//a[1]")
	WebElement btn_setting;

	@FindBy(xpath = "//a[normalize-space()='Others']")
	WebElement btn_other;

	@FindBy(xpath = "//*[@id=\"sidebar-scroll\"]/div[1]/div[2]/div/div/div/nav/ul/li[2]/span/li[3]/ul/li/ul/li[2]/div/div[2]")
	WebElement btn_rolePR;
///
	@FindBy(id = "8402d936-c33b-4cd1-a4cf-1fa77b51c129")
	WebElement btn_creat;

	@FindBy(xpath = "//select[@id='8402d936-c33b-4cd1-a4cf-1fa77b51c129']")
	WebElement select_role;

	@FindBy(xpath = "//select[@id='a908d48f-4037-4487-8f22-e3d6569cc072']")
	WebElement select_form;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div/div/div/form/div[1]/div/div[2]/div[3]/div/label/div")
	WebElement btn_canList;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div/div/div/form/div[1]/div/div[2]/div[4]/div/label/div")
	WebElement btn_canAdd;

	@FindBy(xpath = "//button[@id='submitBtn']")
	WebElement submitBTN;

	@FindBy(xpath = "//a[normalize-space()='List']")
	WebElement btn_List;

	@FindBy(xpath = "//*[@id=\"sidebar-scroll\"]/div[1]/div[2]/div/div/div/nav/ul/li[2]/span/div/button[1]")
	WebElement btn_Home;

	public void btn_Admin_Module() {
		FluentWait1.fluentWait(driver, btn_admin).click();
	}

	public void settingBTN() {
		FluentWait1.fluentWait(driver, btn_setting).click();
	}

	public void otherBTN() {
		FluentWait1.fluentWait(driver, btn_other).click();
	}

	public void rolesPrBTN() {
		FluentWait1.fluentWait(driver, btn_rolePR).click();
	}

	public void creatBTN() {
		FluentWait1.fluentWait(driver, btn_creat).click();
	}

	public void selectRole() {
		Select s1 = new Select(FluentWait1.fluentWait(driver, select_role));
		s1.selectByVisibleText(" ADMIN");
	}

	public void selectForm(String listName) {
		Select s2 = new Select(FluentWait1.fluentWait(driver, select_form));
		s2.selectByValue(listName);
	}

	public void click_canList() {
		FluentWait1.fluentWait(driver, btn_canList).click();
	}

	public void click_canAdd() {
		FluentWait1.fluentWait(driver, btn_canAdd).click();
	}

	public void optionSubmit() {
		FluentWait1.fluentWait(driver, submitBTN).click();
	}

	public void listOption() {
		FluentWait1.fluentWait(driver, btn_List).click();
	}

	public void homeBTN() {
		FluentWait1.fluentWait(driver, btn_Home).click();
	}
}

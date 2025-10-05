package User_InterFace_ApplicationTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils_Class.FluentWait1;

public class User_Settings_Module extends User_BasePage {

	public User_Settings_Module(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//*[@id=\"sidebar-scroll\"]/div[1]/div[2]/div/div/div/nav/ul/li[2]/span/li[3]/a")
	WebElement btn_setting;

	@FindBy(xpath = "//a[normalize-space()='HeroCompany Group']")
	WebElement btn_OrgGroup;

	@FindBy(xpath = "//*[@id=\"sidebar-scroll\"]/div[1]/div[2]/div/div/div/nav/ul/li[2]/span/li[3]/ul/li[6]/ul/li/div/div[2]")
	WebElement btn_CreatCU;
//
	@FindBy(xpath = "//*[@id='650639ee-2b28-455a-aa3b-071239e243f4']")
	WebElement txt_CuName;

	@FindBy(xpath = "//*[@id=\"ebd85e92-357f-4ef0-8005-7695d3b12dca\"]")
	WebElement txt_Firstname;

	@FindBy(xpath = "//*[@id=\"8f309f92-0552-4087-988b-07106c3a6122\"]")
	WebElement txt_Lastname;

	@FindBy(xpath = "//button[@id='submitBtn']")
	WebElement btn_Submit;

	// ===List form====//

	@FindBy(xpath = "//div[@class='flex-1 flex items-center gap-2']")
	WebElement btn_list;

	@FindBy(xpath = "//input[@placeholder='Search...']")
	WebElement txt_search;

	@FindBy(xpath = "//div[@class='ag-theme-alpine']//button[2]")
	WebElement btn_Eyes;

	@FindBy(xpath = "//div[@class=\"p-6 mb-4 \"]/div[1]/div")
	WebElement list_OverView;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div/div/div/div/div/div/main/div/div[2]/div[1]/div[1]/button[2]")
	// button[normalize-space()='Timeline']
	WebElement btn_timeline;

	// === Action Methods ===

	public void btnSetting() {
		FluentWait1.fluentWait(driver, btn_setting).click();
	}

	public void btnOrgGroup() {
		FluentWait1.fluentWait(driver, btn_OrgGroup).click();
	}

	public void btnCreatCUOption() {
		Actions act = new Actions(driver);
		act.click(FluentWait1.fluentWait(driver, btn_CreatCU)).build().perform();
	}

	public void customerName(String name) {
		FluentWait1.fluentWait(driver, txt_CuName).sendKeys(name);
	}

	public void firstName(String uname) {
		FluentWait1.fluentWait(driver, txt_Firstname).sendKeys(uname);
	}

	public void lastName(String lstname) {
		FluentWait1.fluentWait(driver, txt_Lastname).sendKeys(lstname);
	}

	public void btnPageSubmit() throws Exception {
		FluentWait1.fluentWait(driver, btn_Submit).click();
		Thread.sleep(1000);
	}

	// Action method Listform
	public void btnListOption() throws Exception {

		Thread.sleep(1000);

		FluentWait1.fluentWait(driver, btn_list).click();
	}

	public void searchBar(String sname) {
		FluentWait1.fluentWait(driver, txt_search).sendKeys(sname);
	}

	public void eyesOption() {
		FluentWait1.fluentWait(driver, btn_Eyes).click();
	}

	public void listOverView() {
		FluentWait1.fluentWait(driver, list_OverView).click();
	}

	public void btnTimeline() {
		FluentWait1.fluentWait(driver, btn_timeline).click();
	}
}

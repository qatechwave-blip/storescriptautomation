package Admin_Interface_Test;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import utils_Class.ElementUtil;
import utils_Class.FluentWait1;

public class Admin_InterfaceForm extends BasePage {
	WebDriver driver;

	public Admin_InterfaceForm(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}

	@FindBy(xpath = "//div[@id='root']/div/div[2]/div/button")
	WebElement interfaceWizard;

	@FindBy(xpath = "//div[@class='tab active']")
	WebElement interfaceFormBTN;

	@FindBy(name = "form")
	WebElement txt_fName;

	@FindBy(xpath = "//div[@class='flex justify-between']/button[2]")
	WebElement nextBTN;

	@FindBy(xpath = "//div[@class='space-y-2']/div/label/input")
	List<WebElement> list_redio;

	@FindBy(xpath = "//div[@class='space-y-2']/div/label[2]/input")
	WebElement btn_Redio;

	@FindBy(xpath = "//input[@value='select-group']")
	WebElement selectGroup;

	@FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div[2]/div/div[4]/div/div/form/div[1]/div/div/div/select")
	WebElement listgroupName;

	@FindBy(xpath = "//div[@class='space-y-2']/div/label[2]/input")
	WebElement btn_redioAdd;

	@FindBy(name = "addgroup")
	WebElement txt_entergroupname;

	@FindBy(xpath = "//div[@class='flex justify-between']/button[2]")
	WebElement btn_Next;

	@FindBy(xpath = "//div[@class='flex justify-between']/button[3]")
	WebElement btn_sub;

	@FindBy(xpath = "//div[@class='mb-4 pb-4']/button")
	WebElement btn_cross;

	// Action methods using utility methods

	public void clickInterfaceWizard() {
		ElementUtil.clickWhenReady(driver, interfaceWizard);
	}

	public void selectInterfaceFormTab() {
		ElementUtil.clickWhenReady(driver, interfaceFormBTN);
	}

	public void enterFormName(String fName) {
		ElementUtil.sendText(driver, txt_fName, fName);
	}

	public void clickNext() {
		ElementUtil.clickWhenReady(driver, nextBTN);
	}

	public void selectAllRadioOptions() {
		for (WebElement option : list_redio) {
			ElementUtil.clickWhenReady(driver, option);
		}
	}

	public void clickSecondRadioOption() {
		ElementUtil.clickWhenReady(driver, btn_Redio);
	}

	public void clickNextAgain() {
		ElementUtil.clickWhenReady(driver, btn_Next);
	}

	public void clickSelectGroup() {
		ElementUtil.clickWhenReady(driver, selectGroup);
	}

	public void dropdownlist_groupName(String name) {
		Select st = new Select(listgroupName);

		st.selectByValue(name);

	}

	/*
	 * public void dropdownlist_groupName() { // Wait for dropdown element using
	 * your FluentWait1 utility WebElement dropdown = FluentWait1.fluentWait(driver,
	 * listgroupName);
	 * 
	 * Select st = new Select(dropdown);
	 * 
	 * boolean matched = false; for (WebElement option : st.getOptions()) { if
	 * (option.getText().contains("HeroCompany Group")) { option.click(); matched =
	 * true; break; } }
	 * 
	 * if (!matched) { throw new
	 * RuntimeException("Dropdown option with partial text 'HeroCompany Group' not found."
	 * ); } }
	 */
	public void clickAddGroupRadio() {
		ElementUtil.clickWhenReady(driver, btn_redioAdd);
	}

	public void enterGroupName(String groupname) {
		ElementUtil.sendText(driver, txt_entergroupname, groupname);
	}

	public void submitGroupAdd() {
		ElementUtil.clickWhenReady(driver, btn_Next); // Or `btn_Click` if needed
	}

	public void finalSubmitForm() {
		ElementUtil.clickWhenReady(driver, btn_sub);
	}

	public void closeWizard() {
		ElementUtil.clickWhenReady(driver, btn_cross);
	}
}

package Admin_TestCases;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import testBase.BaseClass;
import utils_Class.LogExportUtil;

public class Example12 extends BaseClass {

	@Test(priority = 1)
	public void loginPage() throws Exception {

		Log.info("Starting loginPage test...");

		Admin_Interface_Test.LoginPage loginpg = new Admin_Interface_Test.LoginPage(admindriver);
		loginpg.setUserName("testing5");
		loginpg.setUserPass("7654321");
		loginpg.signINBTN();

		Log.info("loginPage test completed.");
	}

	@Test(priority = 2)
	public void CRM_Module() {
		Log.info("Starting CRM_Module test...");

		Admin_Interface_Test.crm_DaseBord dashPage = new Admin_Interface_Test.crm_DaseBord(admindriver);
		dashPage.crmModule(); // CRM Dashboard Access

		Log.info("CRM_Module test completed.");
	}

	@Test(priority = 3)
	public void interfaceWizard() throws Exception {

		Log.info("Starting interfaceWizard test...");
		/*
		 * Admin_Interface_Test.Admin_InterfaceForm inter = new
		 * Admin_Interface_Test.Admin_InterfaceForm(admindriver);
		 * inter.clickInterfaceWizard(); inter.selectInterfaceFormTab();
		 * inter.enterFormName("HondaCompany Customer"); inter.clickNext();
		 * inter.selectAllRadioOptions(); inter.clickSecondRadioOption();
		 * inter.clickNextAgain(); inter.clickSelectGroup();
		 * inter.dropdownlist_groupName("68661f06a50a06f8c0fd58b8"); //
		 * inter.clickAddGroupRadio(); //inter.enterGroupName("JCB Organization Group");
		 * inter.submitGroupAdd(); inter.finalSubmitForm();
		 */
		Log.info("interfaceWizard test completed."); // Optionally close form

	}

	@Test(priority = 4)
	public void exportLogsToExcelAndVerify() {
		String logPath = "C:\\Users\\LENOVO\\eclipse-workspace\\Com.Adaptix.Faram\\logs\\app.log";
		String excelPath = "C:\\Users\\LENOVO\\eclipse-workspace\\Com.Adaptix.Faram\\logs\\app_output.xlsx";

		boolean result = LogExportUtil.convertLogToExcel(logPath, excelPath);
		Assert.assertTrue(result, " Log export should succeed");

		File file = new File(excelPath);
		Assert.assertTrue(file.exists(), " Excel file should exist");
		Assert.assertTrue(file.length() > 0, " Excel file should not be empty");

		System.out.println(" Excel generated and verified successfully");
	}

	@Test(priority = 5)
	public void editPage() throws Exception {
		Log.info("Starting editPage test...");

		Admin_Interface_Test.Edit_Design_Page editAction = new Admin_Interface_Test.Edit_Design_Page(admindriver);
		editAction.searchBAR("HondaCompany Customer");
		editAction.btnEDIT();
		Log.info("editPage test completed.");
	}

	@Test(priority = 6)
	public void sectionProcess() {
		Log.info("Starting sectionProcess test...");
		Admin_Interface_Test.Admin_TestBox section = new Admin_Interface_Test.Admin_TestBox(admindriver);
		section.enterSectionClick();
		section.enterName("Customer form");
		section.btn_SaveOption();

		Log.info("sectionProcess test completed.");

	}

	@Test(priority = 7)
	public void textBoxProcess() throws Exception {
		Log.info("Starting textBoxProcess test...");
		Admin_Interface_Test.Admin_TestBox sect = new Admin_Interface_Test.Admin_TestBox(admindriver);
		sect.textBoxDrag();
		// sect.saveFormBTN();
		// AlartBox.AlertBox_Page_Admin al=new
		// AlartBox.AlertBox_Page_Admin(admindriver);
		// al.typeTextAndConfirm("I KNOW THIS WILL DELETE DATA");
		sect.editOptionBTN();
		sect.labelName("Customer Name");
		sect.placehoderName("Enter Customer Name");
		sect.btn_savePlaceOP();

		Log.info("textBoxProcess test completed.");
	}

	@Test(priority = 8)
	public void uniqueID_TestBox() throws Exception {

		Log.info("Starting uniqueID_TestBox test...");
		Admin_Interface_Test.Admin_Unique_ID_Box unic = new Admin_Interface_Test.Admin_Unique_ID_Box(admindriver);
		unic.drop_UniqueID();

		// Admin_Interface_Test.Admin_TestBox saveop = new
		// Admin_Interface_Test.Admin_TestBox(admindriver);
		// saveop.saveFormBTN();
		// AlartBox.AlertBox_Page_Admin al=new
		// AlartBox.AlertBox_Page_Admin(admindriver);
		// al.typeTextAndConfirm("I KNOW THIS WILL DELETE DATA");

		unic.clickEditIcon();
		unic.setLabelText("Customer Unique ID");
		unic.setPlaceholderText("Enter Unique ID");
		unic.clickFieldSave();

		Log.info("uniqueID_TestBox test completed.");
	}

	@Test(priority = 9)
	public void FullName_Textbox() throws Exception {

		Log.info("Starting FullName_Textbox test...");
		Admin_Interface_Test.Admin_FullName_Textbox namebox = new Admin_Interface_Test.Admin_FullName_Textbox(
				admindriver);
		namebox.drop_FullNameTextbox();

		//Admin_Interface_Test.Admin_TestBox saveop = new Admin_Interface_Test.Admin_TestBox(admindriver);
		// saveop.saveFormBTN();
		// AlartBox.AlertBox_Page_Admin al=new
		// AlartBox.AlertBox_Page_Admin(admindriver);
		// al.typeTextAndConfirm("I KNOW THIS WILL DELETE DATA");
		namebox.editBtn();
		namebox.txt_labelName("Full Name");
		namebox.txt_placeholder("Enter your full name");
		namebox.btn_Save();

		Log.info("FullName_Textbox test completed.");
	}

	@Test(priority = 10)
	public void email_TestBox() throws Exception {

		Log.info("Starting email_TestBox test...");

		Admin_Interface_Test.Email_TestBox_Admin emailField = new Admin_Interface_Test.Email_TestBox_Admin(admindriver);
		emailField.dragAndDropEmailField();

	//	Admin_Interface_Test.Admin_TestBox saveop = new Admin_Interface_Test.Admin_TestBox(admindriver);
		// saveop.saveFormBTN();
		// AlartBox.AlertBox_Page_Admin al=new
		// AlartBox.AlertBox_Page_Admin(admindriver);
		// al.typeTextAndConfirm("I KNOW THIS WILL DELETE DATA");
		emailField.clickEmailEditBtn();
		emailField.enterLabel("Official Email");
		emailField.enterPlaceholder("Enter your email");
		emailField.saveEmailField();

		Log.info("email_TestBox test completed.");

	}

	@Test(priority = 11)
	public void Calculation_Module() {

		Admin_Interface_Test.Calculation_Component_Admin cal = new Admin_Interface_Test.Calculation_Component_Admin(
				admindriver);

		cal.drop_CalculationField();
		cal.clickEditIcon();
		cal.enterLabel("Calculation textbox");
		cal.enterPlaceholder("Show Value");
		cal.saveOptions();

	}

	@Test(priority = 12)
	public void select_Component() {

		Admin_Interface_Test.Select_Component_Admin select = new Admin_Interface_Test.Select_Component_Admin(
				admindriver);

		select.drop_SelectField();
		select.selEditButton();
		select.enterLabel("Select an option ");
		// cal.enterPlaceholder("Show Value");
		select.saveOptions();

	}
	
	@Test(priority = 13)
	public void MultiSelect_component()  {
		Admin_Interface_Test.MulltiSelect_Component_Admin mulselect = new Admin_Interface_Test.MulltiSelect_Component_Admin(
				admindriver);
		mulselect.drop_MultiSelectField();
		mulselect.selEditButton();
		mulselect.enterLabel("MultiSelect an option ");
		 mulselect.enterPlaceholder("Show Value");
		mulselect.saveOptions();
	}
	@Test(priority=14)
	public void MultiSelect_components()
	{
		Admin_Interface_Test.MulltiSelect_Component_Admin mulselect=new Admin_Interface_Test.MulltiSelect_Component_Admin(admindriver);
		mulselect.drop_MultiSelectField();
		mulselect.selEditButton();
		mulselect.enterLabel("MultiSelect an option ");
		// mulselect.enterPlaceholder("Show Value");
		mulselect.saveOptions();
	}



	@Test(priority = 15)
	public void number_Module_Admin() throws Exception {
		Admin_Interface_Test.Number_component_Admin name = new Admin_Interface_Test.Number_component_Admin(admindriver);


		name.drop_NumberField();

		Admin_Interface_Test.Admin_TestBox saveop = new Admin_Interface_Test.Admin_TestBox(admindriver);
		// saveop.saveFormBTN();
		// AlartBox.AlertBox_Page_Admin al=new
		// AlartBox.AlertBox_Page_Admin(admindriver);
		// al.typeTextAndConfirm("I KNOW THIS WILL DELETE DATA");
		name.clickEditIcon();
		name.enterLabel("Mobile Number");
		name.enterPlaceholder("Enter Mobile Number");
		name.saveOptions();
	}
	
	
	
	

		/*
	 * @Test(priority = 11) public void formPublish() {
	 * Admin_Interface_Test.Email_TestBox_Admin emailField1 = new
	 * Admin_Interface_Test.Email_TestBox_Admin(admindriver);
	 * emailField1.publishForm() ; }
	 */
}

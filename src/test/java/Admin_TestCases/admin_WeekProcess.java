package Admin_TestCases;

import org.testng.annotations.Test;

import testBase.BaseClass;

public class admin_WeekProcess extends BaseClass {

	@Test(priority = 1)
	public void loginPage() throws Exception {

		Admin_Interface_Test.LoginPage loginpg = new Admin_Interface_Test.LoginPage(admindriver);

		loginpg.setUserName("testing5");
		loginpg.setUserPass("7654321");
		loginpg.signINBTN();

	}

	@Test(priority = 2)

	public void CRM_Module() {

		Admin_Interface_Test.crm_DaseBord dashPage = new Admin_Interface_Test.crm_DaseBord(admindriver);

		// crmmodule Action

		dashPage.crmModule();
	}

	@Test(priority = 3)
	public void interfacePage() throws Exception {

		// Edit Action

		Admin_Interface_Test.Edit_Design_Page editAction = new Admin_Interface_Test.Edit_Design_Page(admindriver);
		editAction.searchBAR("JCB Customer");

		editAction.btnEDIT();

		// editAction.resizableBox();

	}

	@Test(priority = 4)
	public void textBoxProcess() throws Exception {
		Admin_Interface_Test.Admin_TestBox sect = new Admin_Interface_Test.Admin_TestBox(admindriver);

		// textbox Action
		sect.textBoxDrag();

		//sect.saveFormBTN();
		sect.editOptionBTN();

		sect.labelName("Customer Name");
		sect.placehoderName("Enter Customer Name");
		sect.btn_savePlaceOP();

		// sect.editOptionBTN();
		// sect.publishFormOption();

	}

	@Test(priority = 5)
	public void uniqueID_TestBox() throws Exception {

		Admin_Interface_Test.Admin_Unique_ID_Box unic = new Admin_Interface_Test.Admin_Unique_ID_Box(admindriver);
		unic.drop_UniqueID();

		Admin_Interface_Test.Admin_TestBox saveop = new Admin_Interface_Test.Admin_TestBox(admindriver);
		//saveop.saveFormBTN();

		unic.clickEditIcon();
		unic.setLabelText("Customer Unique ID");
		unic.setPlaceholderText("Enter Unique ID");
		unic.clickFieldSave();

		// unic.clickPublishForm();
		// unic.isFormPublishedSuccessfully();

	}

	@Test(priority = 6)
	public void FullName_Textbox() throws Exception {

		Admin_Interface_Test.Admin_FullName_Textbox namebox = new Admin_Interface_Test.Admin_FullName_Textbox(
				admindriver);

		namebox.drop_FullNameTextbox();

		Admin_Interface_Test.Admin_TestBox saveop = new Admin_Interface_Test.Admin_TestBox(admindriver);
	//	saveop.saveFormBTN();

		namebox.editBtn();

		namebox.txt_labelName("Full Name");

		namebox.txt_placeholder("Enter your full name");
		namebox.btn_Save();

		// namebox.publishForm();
	}

	@Test(priority = 7)
	public void email_TestBox() throws Exception {
		Admin_Interface_Test.Email_TestBox_Admin emailField = new Admin_Interface_Test.Email_TestBox_Admin(admindriver);

		emailField.dragAndDropEmailField();

		Admin_Interface_Test.Admin_TestBox saveop = new Admin_Interface_Test.Admin_TestBox(admindriver);
	//	saveop.saveFormBTN();

		emailField.clickEmailEditBtn();
		emailField.enterLabel("Official Email");
		emailField.enterPlaceholder("Enter your email");
		emailField.saveEmailField();
		// emailField.publishForm();
	}

}

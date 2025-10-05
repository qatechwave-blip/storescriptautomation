package Admin_TestCases;

import org.testng.annotations.Test;

import testBase.BaseClass;

public class TC003_FullName_Textbox extends BaseClass {

	@Test(priority = 1)
	public void loginPage() throws Exception {

		Admin_Interface_Test.LoginPage loginpg = new Admin_Interface_Test.LoginPage(admindriver);

		loginpg.setUserName("testing5");
		loginpg.setUserPass("7654321");
		loginpg.signINBTN();

	}

	@Test(priority = 2)
	public void crm_Box() throws Exception {
		Admin_Interface_Test.crm_DaseBord dashPage = new Admin_Interface_Test.crm_DaseBord(admindriver);

		// crmmodule Action

		dashPage.crmModule();

		Admin_Interface_Test.Edit_Design_Page edit = new Admin_Interface_Test.Edit_Design_Page(admindriver);
		edit.searchBAR("JCB Customer");
		edit.btnEDIT();

	}

	@Test(priority = 3)
	public void FullName_Textbox() throws Exception {
		Admin_Interface_Test.Admin_FullName_Textbox namebox = new Admin_Interface_Test.Admin_FullName_Textbox(
				admindriver);

		namebox.drop_FullNameTextbox();
		
       namebox.editBtn();
       
		namebox.txt_labelName("Full Name");
		
		namebox.txt_placeholder("Enter your full name");
		namebox.btn_Save();
		
		// namebox.publishForm();
	}

}

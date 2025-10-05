package Admin_TestCases;

import org.testng.annotations.Test;

import testBase.BaseClass;

public class TC008_MultiSelect_Component extends BaseClass{
	
	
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
		edit.searchBAR("HondaCompany Customer");
		edit.btnEDIT();

	}
	
	@Test(priority=3)
	public void MultiSelect_component()
	{
		Admin_Interface_Test.MulltiSelect_Component_Admin mulselect=new Admin_Interface_Test.MulltiSelect_Component_Admin(admindriver);
		mulselect.drop_MultiSelectField();
		mulselect.selEditButton();
		mulselect.enterLabel("MultiSelect an option ");
		// mulselect.enterPlaceholder("Show Value");
		mulselect.saveOptions();
	}

}

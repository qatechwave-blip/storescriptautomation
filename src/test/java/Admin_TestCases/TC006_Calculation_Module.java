package Admin_TestCases;

import org.testng.annotations.Test;

import testBase.BaseClass;

public class TC006_Calculation_Module extends BaseClass {
	
	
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
	public void calculationTest()
	{
		Admin_Interface_Test.Calculation_Component_Admin cal=new Admin_Interface_Test.Calculation_Component_Admin(admindriver);	
	     cal.drop_CalculationField();
	     cal.clickEditIcon();
	     cal.enterLabel("Calculation textbox");
	     cal.enterPlaceholder("Show Value");
	     cal.saveOptions();
	     
	     
	    
	}
	


}

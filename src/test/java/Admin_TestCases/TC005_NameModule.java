package Admin_TestCases;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import testBase.BaseClass;
import utils_Class.LogExportUtil;

public class TC005_NameModule extends BaseClass{

	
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
	public void NumberText() throws Exception
	{
		Admin_Interface_Test.Number_component_Admin na=new Admin_Interface_Test.Number_component_Admin (admindriver);
	
	     na.drop_NumberField();
	     na.clickEditIcon();
	     na.enterLabel("phone number");
	     na.enterPlaceholder("Enter 10 digit number ");
	     na.saveOptions();
	   
	}
	
	
	
	
	
	
	
}

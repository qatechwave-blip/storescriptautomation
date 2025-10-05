package Admin_TestCases;

import org.openqa.selenium.WindowType;
import org.testng.annotations.*;

import testBase.BaseClass;

public class TC001_LoginPage extends BaseClass {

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

	/*
	 * @Test public void interfaceWizard() {
	 * 
	 * Admin_Interface_Test.Admin_InterfaceForm inter=new
	 * Admin_Interface_Test.Admin_InterfaceForm(admindriver);
	 * 
	 * // interfaceWizard Create Action
	 * 
	 * inter.interfaceWizardBTN();//Create Customer
	 * inter.txt_TextBox("JCB Customer"); inter.nextOPTION(); inter.multtiRedio();
	 * inter.btn_REDIO(); inter.btn_NEXT(); inter.addGroupRedio();
	 * inter.addGroupname("JCB Organization Group"); inter.addGroupBTN();
	 * //inter.btn_SubmitOP(); // inter.btn_CrossOption();
	 * 
	 * 
	 * }
	 */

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

		/*
		  // section Action sect.resizableBox(); sect.enterSectionClick();
		  sect.enterName("Customer Name"); sect.btn_SaveOption();
		  
		  
		 */

		// textbox Action
		sect.textBoxDrag();

		
		//sect.saveFormBTN();
		sect.editOptionBTN();

	      sect.labelName("Customer Name");
		 sect.placehoderName("Enter Customer Name");
		 sect.btn_savePlaceOP();
		// sect.saveFormBTN();
		//sect.editOptionBTN();
		// sect.publishFormOption();

	}

}

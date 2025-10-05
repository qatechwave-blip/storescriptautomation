package User_TestCase_interface;

import org.openqa.selenium.WindowType;
import org.testng.annotations.Test;

import testBase.User_interFace_BaseClass;
import utils_Class.WindowUtils;

public class UTC001_LoginPage extends User_interFace_BaseClass {

	@Test(priority = 1)
	public void userLoginpage() {
		
		Log.info("=== Starting User Login Test ===");
		User_InterFace_ApplicationTest.User_LoginPage callLogin = new User_InterFace_ApplicationTest.User_LoginPage(
				driver);

		callLogin.setUserName("testing5");
		callLogin.setUserPass("7654321");
		callLogin.signINBTN();
		
		Log.info("=== User Login Test Completed ===");

	}

	@Test(priority = 2)
	public void AdminModule() throws Exception {
	
	Log.info("=== Starting Admin Module Test ===");

		User_InterFace_ApplicationTest.User_HomePage_Admin ad = new User_InterFace_ApplicationTest.User_HomePage_Admin(
				driver);

		ad.btn_Admin_Module();
		ad.settingBTN();
		ad.otherBTN();
		ad.rolesPrBTN();
		ad.creatBTN();
		ad.selectRole();
		ad.selectForm("686b5d10079a31cffdb686dd");
		ad.click_canList();
		ad.click_canAdd();
		ad.optionSubmit();
		ad.listOption();
		ad.homeBTN();
Log.info("=== Admin Module Test Completed ===");
	}
/*
	@Test(priority = 3)
	public void crmModuleUS() throws Exception {
		
		Log.info("=== Starting CRM Module Test ===");
		User_InterFace_ApplicationTest.User_CrmModule crm = new User_InterFace_ApplicationTest.User_CrmModule(
				driver);

		crm.crm_Module();
		
		Log.info("=== CRM Module Test Completed ===");
	}

	@Test(priority = 4)
	public void settingModuleUS() throws Exception {
		
		Log.info("=== Starting Settings Module Test ===");
		User_InterFace_ApplicationTest.User_Settings_Module st = new User_InterFace_ApplicationTest.User_Settings_Module(
				driver);

		st.btnSetting();
		st.btnOrgGroup();
		st.btnCreatCUOption();

		st.customerName("python Testing");

		st.firstName("shivam");
		st.lastName("Gupta");
		st.btnPageSubmit();
		Log.info("Opening customer list and searching...");
		// ====List===//
		st.btnListOption();
		st.searchBar("python Testing");
		st.eyesOption();
		//st.listOverView();
		//st.btnTimeline();
		
		Log.info("=== Settings Module Test Completed ===");

	}
	*/

}

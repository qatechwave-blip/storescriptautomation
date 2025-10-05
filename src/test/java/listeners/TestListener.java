package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;
import org.openqa.selenium.WebDriver;

import utils_Class.ScreenshotUtils;
import utils_Class.ExtentTestManager;
import utils_Class.ReportExporterUtil;

import com.aventstack.extentreports.MediaEntityBuilder;

import testBase.User_interFace_BaseClass ;


public class TestListener 	implements ITestListener {

	  @Override
	    public void onTestStart(ITestResult result) {
	        // Test start - add to extent report
	        ExtentTestManager.startTest(result.getMethod().getMethodName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        ExtentTestManager.getTest().pass("✅ Test passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        // Get driver from base class
	        Object testClass = result.getInstance();
	        WebDriver driver = ((User_interFace_BaseClass) testClass).getDriver();

	        // Capture screenshot
	        String path = ScreenshotUtils.captureScreenshot(driver, result.getName());

	        if (path != null) {
	            try {
	                ExtentTestManager.getTest().fail(" Test failed. Screenshot attached.",
	                        MediaEntityBuilder.createScreenCaptureFromPath(path).build());
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }

	        // Log exception
	        ExtentTestManager.getTest().fail(result.getThrowable());
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        ExtentTestManager.getTest().skip(" Test Skipped: " + result.getMethod().getMethodName());
	    }

	    
	    // Optional
	    @Override
	    public void onFinish(ITestContext context) {
	        ExtentTestManager.flush(); // Flush Extent Report (optional, if using ExtentReports)

	        String htmlPath = "C:/Users/LENOVO/eclipse-workspace/Com.Adaptix.Faram/test-output/emailable-report.html";
	        String excelPath = "C:/Users/LENOVO/eclipse-workspace/Com.Adaptix.Faram/test-output/Test_Report.xlsx";

	        ReportExporterUtil.exportTestNGHtmlReportToExcel(htmlPath, excelPath);
	    }
	    
	    
	    
	
	}
	    
 





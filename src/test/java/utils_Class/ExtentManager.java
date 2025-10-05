package utils_Class;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getInstance() {
		if (extent == null) {

			// Reporter that generates the HTML report
			ExtentSparkReporter spark = new ExtentSparkReporter(
					System.getProperty("user.dir") + "/test-output/ExtentReport.html");

			// Optional: customize look of the report
			spark.config().setDocumentTitle("Adaptix Automation Report");
			spark.config().setReportName("Admin Interface Execution");
			spark.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.DARK);

			// Attach reporter
			extent = new ExtentReports();
			extent.attachReporter(spark);
		}
		return extent;
	}
}
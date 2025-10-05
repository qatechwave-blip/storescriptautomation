package utils_Class;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {
	private static final ExtentReports extent = ExtentManager.getInstance();

    // Thread-safe ExtentTest using ThreadLocal
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    // Start new test and store in thread
    public static void startTest(String testName) {
        ExtentTest test = extent.createTest(testName);
        testThread.set(test);
    }

    // Get current running test
    public static ExtentTest getTest() {
        return testThread.get();
    }

    // Flush to write everything to report file
    public static void flush() {
        extent.flush();
    }

    // Optional: remove test after flush
    public static void endTest() {
        testThread.remove();
    }
}

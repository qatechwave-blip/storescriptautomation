package utils_Class;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

	public static String captureScreenshot(WebDriver driver, String testName) {
		try {
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String screenshotDir = System.getProperty("user.dir") + "/screenshots/";
			File dir = new File(screenshotDir);
			if (!dir.exists()) {
				dir.mkdirs();
			}

			String screenshotPath = screenshotDir + testName + "_" + System.currentTimeMillis() + ".png";
			File dest = new File(screenshotPath);
			FileUtils.copyFile(src, dest);
			return screenshotPath;
		} catch (Exception e) {
			System.out.println("Screenshot capture failed: " + e.getMessage());
			return null;
		}
	}

	

}

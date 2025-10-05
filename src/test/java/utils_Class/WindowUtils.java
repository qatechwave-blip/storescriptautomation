package utils_Class;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowUtils {
	
	WebDriver driver;
	
	public static void switchToNewTab(WebDriver driver) {
        String parent = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();

        for (String handle : handles) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

}

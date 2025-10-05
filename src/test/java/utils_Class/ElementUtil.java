package utils_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class ElementUtil {

	public static void sendText(WebDriver driver, WebElement element, String value) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(value);
	}

	public static void clickWhenReady(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public static boolean isElementVisible(WebDriver driver, WebElement element) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (Exception e) {
			return false;
		}
	}


    // ⬇️ Ye aapka naya scroll method
    public static void scrollIntoView(WebDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            System.out.println(" Scrolled into view: " + element.toString());
        } catch (Exception e) {
            System.out.println(" Scroll into view failed: " + e.getMessage());
        }
    }

   

    public static void click(WebDriver driver, WebElement element) {
        element.click();
    }

    public static String getText(WebElement element) {
        return element.getText();
    }

    // ...aapke aur methods yahaan honge
}





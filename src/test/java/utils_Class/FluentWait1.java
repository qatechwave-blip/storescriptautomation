package utils_Class;

import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class FluentWait1 {

    public static WebElement fluentWait(WebDriver driver, WebElement element) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(d -> {
            if (element.isDisplayed()) {
                return element;
            } else {
                return null;
            }
        });
    }

    public static void clickElementSafely(WebDriver driver, WebElement element) {
        try {
            fluentWait(driver, element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            System.out.println("Element click failed: " + e.getMessage());
        }
    }

    // ✅ ADD THIS METHOD to resolve your error
    public static void waitForVisibleElement(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}

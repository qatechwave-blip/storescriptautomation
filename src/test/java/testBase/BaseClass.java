package testBase;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {

    public static WebDriver admindriver;
    public static final Logger Log = LogManager.getLogger(BaseClass.class);

    @BeforeClass
    public void setUP(ITestContext context) {
        admindriver = new ChromeDriver();
        Log.info("ChromeDriver setup is complete for Admin.");

        admindriver.manage().window().maximize();

        String url = System.getProperty("app.url", "https://designer.testing.adaptix.in/");
        admindriver.get(url);
        Log.info("Navigated to: " + url);

        admindriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Log.info("Admin - implicitlyWait set to 20 seconds");

        // 🔹 Yeh line zaroori hai → Listener me driver use ho sake
        context.setAttribute("driver", admindriver);

        System.out.println("URL= " + admindriver.getCurrentUrl());
        System.out.println("Title= " + admindriver.getTitle());
    }

    @AfterClass
    public void tearDown() {
        if (admindriver != null) {
           admindriver.quit();  // test ke baad band hona chahiye
           Log.info("Admin - Browser closed.");
        }
    }

    // 🔹 Screenshot capture helper
    public static String captureScreenshot(String testName) {
        File src = ((TakesScreenshot) admindriver).getScreenshotAs(OutputType.FILE);
        String screenshotPath = "screenshots/" + testName + ".png";
        try {
            Files.createDirectories(new File("screenshots/").toPath());
            Files.copy(src.toPath(), new File(screenshotPath).toPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return screenshotPath;
    }
}

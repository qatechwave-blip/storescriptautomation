package testBase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.logging.log4j.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;



public class User_interFace_BaseClass {

	protected WebDriver driver;
	public static final Logger Log = LogManager.getLogger(User_interFace_BaseClass.class);
	
	
	    public WebDriver getDriver() {
	        return driver;
	    }

	@BeforeTest
	public void setUP() {

		// System.setProperty("webdriver.chrome.driver",
		// "C:\\chromedriver-win64\\chromedriver.exe");

		driver = new ChromeDriver();
		
		
		
		Log.info("chromedriver setup is complete user..");

	      driver.manage().window().maximize();
		driver.get("https://testing.adaptix.in");
	
		Log.info("user..Logged into Adaptix");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Log.info("implicitlyWait of 10 seconds");

		System.out.println("URL= " + driver.getCurrentUrl());
		System.out.println("Title= " + driver.getTitle());

	}

	@AfterTest
	public void tearDown() {
		// userdriver.quit();

	}
	

}

package mainproject;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constance.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utility.ScreenshotUtility;

public class Base {
	Properties proper;
	FileInputStream file;
	
	public WebDriver driver;// web driver initialization, declared globally in oder to use everywhere.
	@BeforeMethod (alwaysRun = true)
	@Parameters ("browsers")
	public void initializeBrowser(String browsers) throws IOException {
	proper = new Properties();
	file = new FileInputStream(Constant.CONFIGFILE);
	proper.load(file);
	if (browsers.equalsIgnoreCase("chrome")) {
		driver = new ChromeDriver();// declared in the browser class//
	}
	else if (browsers.equalsIgnoreCase("firefox")) {
	driver = new FirefoxDriver();	
	}
	else if (browsers.equalsIgnoreCase("edge")) {
		WebDriverManager.edgedriver();
		driver = new EdgeDriver();
	}
	driver.get(proper.getProperty("url"));// get method is used to launch the URL,get method is defined in web driver
	driver.manage().window().maximize();// used to maximize the window
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	@AfterMethod (alwaysRun = true)
	public void driverQuit(ITestResult iTestResult) throws IOException {

		if (iTestResult.getStatus() == ITestResult.FAILURE) {

		ScreenshotUtility screenShot = new ScreenshotUtility();
		screenShot.getScreenshot(driver, iTestResult.getName());
		}
		//driver.quit();

		}
	}



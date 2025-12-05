package com.Jupiter.ecom.GenericUtil;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.Jupiter.ListenerUtil.UtilityClassObject;

public class BaseClass {

	public WebdriverUtil wlib = new WebdriverUtil();
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	
	public WebDriver driver;
	public static WebDriver sdriver;
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void configBC(@Optional("firefox") String browser) throws IOException {
		String Browser = System.getProperty("browser",flib.getProperty("browser"));
		
		if(Browser.equalsIgnoreCase("chrome")){
			driver = new ChromeDriver();
		}else if (Browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else {
			driver = new FirefoxDriver();
		}
		sdriver =driver;
		UtilityClassObject.setDriver(sdriver);
	}
	
	@BeforeMethod(alwaysRun = true)
	public void configBM() throws Throwable {
		String URL = System.getProperty("url",flib.getProperty("url"));
		wlib.maximize(driver);
		wlib.wait(driver,15);
		driver.get(URL); 
	}
	
	@AfterClass
	public void ConfigAC() {
		driver.quit();
	}
}

package utilitygeneric;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


public class BaseClass {
	public WebDriver driver;
public FileUtility fLib = new FileUtility();
public LoginPage Lp;


	@BeforeSuite
	public void configBS()
	{
		
	}

	@AfterSuite
	public void configAS()
	{
		
	}
	@BeforeClass
	
	
		public void launchBrowser() throws Throwable {
			
			/*
			 * String BROWSER = fLib.getDataFromPropertiesFile("browser"); String url =
			 * fLib.getDataFromPropertiesFile("url");
			 */
		String browser = System.getProperty("browser");
		String url = System.getProperty("url");
		System.out.println(browser);
		System.out.println(url);
				if (browser.equals("chrome")) {

		            driver = new ChromeDriver();
				}
		        else {

		        	  driver = new FirefoxDriver();
		        }
				   driver.get(url);
				   Lp= new LoginPage(driver);
	}
	@AfterClass
	public void configAC()
	{
		
	}
	@BeforeMethod
	public void configBM()
	{
		
	}
	@AfterMethod()
	public void configAM()
	{
		
	}
}


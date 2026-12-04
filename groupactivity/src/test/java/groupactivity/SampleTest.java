package groupactivity;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import utilitygeneric.BaseClass;

public class SampleTest extends BaseClass {
	@Test
	public void demo() throws Throwable
	{
		System.out.println("this is a demo");
		System.out.println(fLib.getDataFromPropertiesFile("url"));
		
		
		WebDriver driver= null;
		String browser = System.getProperty("browser");
		if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		driver.get(System.getProperty("url"));
	}

}



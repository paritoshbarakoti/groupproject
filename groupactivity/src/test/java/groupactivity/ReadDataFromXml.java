package groupactivity;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromXml {

	
	@Test
	public void ReadDataFromXml(XmlTest test){
		String browser=test.getParameter("browser");
		System.out.println(browser);
	}
}

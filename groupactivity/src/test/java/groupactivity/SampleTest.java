package groupactivity;

import org.testng.annotations.Test;

import utilitygeneric.BaseClass;

public class SampleTest extends BaseClass {
	@Test
	public void demo() throws Throwable
	{
		System.out.println("this is a demo");
		System.out.println(fLib.getDataFromPropertiesFile("url"));
		
		
		
	}

}



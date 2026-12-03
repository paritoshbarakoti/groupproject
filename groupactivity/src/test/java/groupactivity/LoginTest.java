package groupactivity;

import org.testng.annotations.Test;

import utilitygeneric.BaseClass;

public class LoginTest extends BaseClass{
@Test
public void Login() throws Throwable {
	 String URL = fLib.getDataFromPropertiesFile("url");

     // Enter username
     String USERNAME = fLib.getDataFromPropertiesFile("username");
     Lp.getUsernameEdt().sendKeys(USERNAME);

     // Enter password
     String PASSWORD = fLib.getDataFromPropertiesFile("password");
     Lp.getPasswordEdt().sendKeys(PASSWORD);

     // Click login button
     Lp.getLoginBtn().click();
}
}

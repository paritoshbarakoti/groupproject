package groupactivity;

import org.testng.annotations.Test;

public class KeyValueTest {

	    @Test
	    public void readKeyValues() {
	        String browser = System.getProperty("browser", "chrome");   // key, default value
	        String url = System.getProperty("url", "https://example.com");
	        String username = System.getProperty("username", "guest");

	        System.out.println("browser  = " + browser);
	        System.out.println("url      = " + url);
	        System.out.println("username = " + username);
	    }
	}



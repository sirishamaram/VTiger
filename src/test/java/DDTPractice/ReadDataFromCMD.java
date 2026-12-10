package DDTPractice;

import org.testng.annotations.Test;

public class ReadDataFromCMD {
	
	@Test
	public void usingcmdLine() {
	
	String BROWSER = System.getProperty("Browser");
	String URL = System.getProperty("Url");
	String USERNAME = System.getProperty("Username");
	String PASSWORD = System.getProperty("Password");

	System.out.println(BROWSER);
	System.out.println(URL);
	System.out.println(USERNAME);
	System.out.println(PASSWORD);

}

}

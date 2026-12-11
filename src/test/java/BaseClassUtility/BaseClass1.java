package BaseClassUtility;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import GenericUtilities.DataBaseUtility;
import GenericUtilities.FileUtility;
import GenericUtilities.WebDriverUtilities;
import PomPage.HomePage;
import PomPage.Login;

public class BaseClass1 {

	public DataBaseUtility dlib = new DataBaseUtility();
	public FileUtility fis = new FileUtility();
	public WebDriverUtilities wblib = new WebDriverUtilities();
	public WebDriver driver = null;

	@BeforeSuite
	public void configBS() throws Throwable {
		// dlib.createToDatabase("jdbc:mysql://localhost:3306/mydb","root","root");
		System.out.println("===connected to database===");
	}

	@Parameters("BROWSER")
	@BeforeClass
	public void configBC( @Optional String BROWSER) throws Throwable {
		String path = "C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties";
		String BROWSER1 = fis.getDataFromPropertyFile(path, "browser");
		String URL = fis.getDataFromPropertyFile(path, "url");
		driver = wblib.launchTheBrowser(BROWSER1);
		System.out.println("===launched the browser===");
		wblib.maximizeTheWindow(); 
		wblib.navigateToAppln(URL);

	}

	@BeforeMethod
	public void configBM() throws Throwable {
		String path = "C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties";
		String USERNAME = fis.getDataFromPropertyFile(path, "username");
		String PASSWORD = fis.getDataFromPropertyFile(path, "password");
		System.out.println("hi");
		Login lp = new Login(driver);
		lp.login(USERNAME, PASSWORD);
	}

	@AfterMethod
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.getsign();
		System.out.println("====logged out====");
	}

	@AfterClass
	public void configAclass() {
		wblib.quitWindow();
		System.out.println("====Browser closed====");
	}

	@AfterSuite
	public void configAS() {
	    System.out.println("===Test Suite Execution Completed===");
	}

}

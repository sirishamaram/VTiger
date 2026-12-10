package BaseClassUtility;

	import java.io.File;

import org.openqa.selenium.WebDriver;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.Optional;
	import org.testng.annotations.Parameters;

import VTiger.GenericUtilities.DatabaseUtility;
import VTiger.GenericUtilities.FileUtility;
import VTiger.GenericUtilities.WebDriverUtilities;
import VTiger.PomPage.HomePomPage;
import VTiger.PomPage.LoginPomPage;

	

	public class BaseClass {

		public DatabaseUtility dlib = new DatabaseUtility();
		public FileUtility fis = new FileUtility();
		public WebDriverUtilities wblib = new WebDriverUtilities();
		public WebDriver driver = null;

		@BeforeSuite
		public void configBS() throws Throwable {
			// dlib.createToDatabase("jdbc:mysql://localhost:3306/mydb","root","root");
			System.out.println("===connected to database===");
		}

		@Parameters("Browser")
		@BeforeClass
		public void configBC(@Optional String Browser) throws Throwable {
			System.out.println("hello");
			String path = "C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties";
			File file = new File(path);

	        System.out.println("Properties file exists: " + file.exists());
			String BROWSER = fis.getDataFromPropertyfile(path, "browser");
			String URL = fis.getDataFromPropertyfile(path, "url");
			driver = wblib.launchTheBrowser(BROWSER);
			System.out.println("===launched the browser===");
			wblib.maximizeTheWindow(); 
			wblib.navigateToAppln(URL);

		}

		@BeforeMethod
		public void configBM() throws Throwable {
			String path = "C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties";
			String USERNAME = fis.getDataFromPropertyfile(path, "username");
			String PASSWORD = fis.getDataFromPropertyfile(path, "password");
			System.out.println("hi");
			LoginPomPage lp = new LoginPomPage(driver);
			lp.login(USERNAME, PASSWORD);
		}

		@AfterMethod
		public void configAM() {
			HomePomPage hp = new HomePomPage(driver);
			hp.getSignout();
			System.out.println("====logged out====");
		}

		@AfterClass
		public void configAclass() {
			wblib.quitWindow();
			System.out.println("====Browser closed====");
		}

		@AfterSuite
		public void configAS() throws Throwable {
			dlib.closeConnection();
		}

	}




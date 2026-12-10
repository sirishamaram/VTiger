package AfterUsingGenericUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import GenericUtilities.FileUtility;
import GenericUtilities.JavaUtility;
import GenericUtilities.WebDriverUtilities;
import GenericUtilities.UtilityClassObject;
import GenericUtilities.ActionUtility;

import PomPage.Login;
import PomPage.HomePage;
import PomPage.OrganisationPage;
@Listeners(ListnerUtility.ListnerImplementation.class)
public class TestCase1 {
	@Test()

    public void CreateOrganisation()throws Throwable {
		//retryAnalyzer=ListnerUtility.RetryAnalyzerImplementation.class
        // Create Objects For Utilities
        FileUtility fLib = new FileUtility();
        JavaUtility jLib = new JavaUtility();
        WebDriverUtilities wLib = new WebDriverUtilities();
        ActionUtility aLib = new ActionUtility();
        UtilityClassObject uco=new UtilityClassObject();
        
        String propertypath="C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties";
        String excelpath="C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx";

     // Read Data From Property File
        String browser = fLib.getDataFromPropertyFile(propertypath, "browser");
        String url = fLib.getDataFromPropertyFile(propertypath, "url");
        String username = fLib.getDataFromPropertyFile(propertypath, "username");
        String password = fLib.getDataFromPropertyFile(propertypath, "password");

        // Generate Random Number
        int randomInt = jLib.randomNumber();

        // Read Test Data From Excel
        String OrgName = fLib.getDataFromExcelFile(excelpath, "Orgname", 1, 2) + randomInt;

        // Launch Browser
        wLib.launchTheBrowser(browser);

        WebDriver driver = UtilityClassObject.getDriver();

        // Navigate To Application
        wLib.navigateToAppln(url);

        // Login To Application Using Login POM
        Login lp = new Login(driver);
        lp.login(username, password);

        // Navigate To Organization Using HomePage POM
        HomePage hp = new HomePage(driver);
        hp.navigateToOrg();

        // Click On Create Organization
        OrganisationPage op = new OrganisationPage(driver);
        op.navigateToCreate();

        // Enter Organization Name
        op.getaccname(OrgName);

        // Click On Save
        op.getSave().click();
        
       // UtilityClassObject.getTest().log(Status.INFO, "inside the script");
       

        // Verify Organization Creation
       wLib.visibilityOfElementLocatedExWait("//span[@class='dvHeaderText']");

        String headerInfo = driver.findElement(
                By.xpath("//span[@class='dvHeaderText']")).getText();

        if (headerInfo.contains(OrgName)) {
            System.out.println(OrgName + " organisation created == PASS");
        } else {
            System.out.println(OrgName + " organisation is not created == FAIL");
        }

//        UtilityClassObject.getDriver().navigate().refresh();
//        Thread.sleep(2000);
        // Logout From Application Using HomePage POM
        aLib.ActionUtils(driver);
        aLib.mouseHoverElement(hp.getflink());
//
        WebElement signOut = hp.getsign();
        wLib.elementToClickableExplicitWait(signOut);
        aLib.clickElement(signOut);
        


        // Close Browser
        driver.quit();

    }
}

	



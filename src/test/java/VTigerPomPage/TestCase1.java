package VTigerPomPage;

	import java.io.FileInputStream;
	import java.time.Duration;
	import java.util.Properties;
	import java.util.Random;

	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import PomPage.HomePage;
	import PomPage.Login;
	import PomPage.OrganisationPage;

	public class TestCase1 {
		public static void main(String[] args) throws Throwable {
			 FileInputStream fis=new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties");
			  Properties pobj=new Properties();
			  pobj.load(fis);
//			  
			  String browser=pobj.getProperty("browser");
			  String url=pobj.getProperty("url");
			  String username=pobj.getProperty("username");
			  String password=pobj.getProperty("password");
			  
			  Random random=new Random();
			  int randomInt=random.nextInt(1000);
			  
			  FileInputStream fis1=new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx");
				Workbook wb=WorkbookFactory.create(fis1);
				Sheet sh=wb.getSheet("org");
				Row r=sh.getRow(1);
				Cell c=r.getCell(2);
				String OrgName=r.getCell(2).toString()+randomInt+"";
				//String phone=r.getCell(5).toString();
			  //read test data from excel
			  WebDriver driver;
			  if(browser.equalsIgnoreCase("chrome"))
			  {
				 driver = new ChromeDriver(); 
			  }
			  else if(browser.equalsIgnoreCase("edge"))
			  {
				  driver = new EdgeDriver();
			  }
			  else if(browser.equalsIgnoreCase("firefox"))
			  {
				  driver = new FirefoxDriver();
			  }
			  else
			  {
				  driver = new ChromeDriver();
			  }
			 
			    //login to app
			//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				 driver.get(url);
				 Login l=new Login(driver);
				 l.getUName().sendKeys(username);
				 l.getPwd().sendKeys(password);
				 l.getSub().click();
				  
				  //navigate to the Organization
				 HomePage h=new HomePage(driver);
				 h.getOrg().click();
				  //driver.findElement(By.linkText("Organizations")).click();
				  
				  //Click on Organization
				 OrganisationPage or=new OrganisationPage(driver);
				 or.getCrea().click();
				 
				  //driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
				  //enter the values
				 or.getOName().sendKeys(OrgName);
				  
				 // driver.findElement(By.id("phone")).sendKeys(phone);
				  or.getSave().click();
				  
				  
				  //logut the application
				
				  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				  
				  wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));
				  
				  String headerInfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				  if(headerInfo.contains(OrgName)) {
					  System.out.println(OrgName+"organisation created==pass");
				  }
				  else {
					  System.out.println(OrgName+"organisation is not created==fail");
				  }
				  
				 // WebElement ele = (driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
				  WebElement ele = h.getflink();
				  Actions act= new Actions(driver);
	            act.moveToElement(ele).perform();	
	            
	            

	            wait.until(ExpectedConditions.elementToBeClickable(h.getsign()));

	            h.getsign().click();
				 
			
//				   WebElement signOut=wait.until(ExpectedConditions.elementToBeClickable( By.linkText("Sign Out")));
//				   signOut.click();
				  
				 //driver.findElement(By.linkText("Sign Out")).click();
				  driver.quit();			  
				 
				  		  
			  
		}
		
	}



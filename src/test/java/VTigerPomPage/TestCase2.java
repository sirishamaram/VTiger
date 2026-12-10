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
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import PomPage.HomePage;
	import PomPage.Login;
	import PomPage.OrganisationPage;

	public class TestCase2 {
		public static void main(String[] args) throws Throwable {
			 FileInputStream fis=new FileInputStream("C:\\Users\\Bhavanithopuri\\OneDrive\\Desktop\\DDT\\commondata.properties");
			  Properties pobj=new Properties();
			  pobj.load(fis);
//			  
			  String browser=pobj.getProperty("browser");
			  String url=pobj.getProperty("url");
			  String username=pobj.getProperty("username");
			  String password=pobj.getProperty("password");
			  
			  Random random=new Random();
			  int randomInt=random.nextInt(1000);
			  
			  FileInputStream fis1=new FileInputStream("C:\\Users\\Bhavanithopuri\\OneDrive\\Desktop\\DDT\\multiple.xlsx");
				Workbook wb=WorkbookFactory.create(fis1);
				Sheet sh=wb.getSheet("org");
				Row r=sh.getRow(1);
				Cell c=r.getCell(2);
				String OrgName=r.getCell(2).toString()+randomInt+"";
				String Industry=r.getCell(3).toString();
				//String Type=r.getCell(4).toString();
				String Type=sh.getRow(4).getCell(3).toString();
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
				  
				  //Click on Organization
				 OrganisationPage or=new OrganisationPage(driver);
				 or.getCrea().click();
				  //enter the values
				 or.getOName().sendKeys(OrgName);
				  
//				  driver.findElement(By.name("industry")).sendKeys(OrgName);
//					WebElement Indu=driver.findElement(By.name("industry"));
//					Select dropdown1=new Select(Indu);
//					dropdown1.selectByVisibleText(Industry);
				 Select dropdown1 = new Select(or.getInd());
			        dropdown1.selectByVisibleText(Industry);

					
//					WebElement Ty=driver.findElement(By.name("accounttype"));
//					Select dropdown2=new Select(Ty);
//					dropdown2.selectByVisibleText(Type);
			        
			        Select dropdown2 = new Select(or.getTyp());
			        dropdown2.selectByVisibleText(Type);
					
				 // driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			        or.getSave().click();
				  
				  
				  //logut the application
				
				  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				  
				  wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));
				  String IndustryInfo=or.getInd().getText();
					if(IndustryInfo.equals(Industry))
					{
						System.out.println(Industry+" Industry is created==PASS");
					}
					else
					{
						System.out.println(Industry+" Industry is not created==FAIL");
					}
					
					//verify the Type after it created
					String TypeInfo=or.getTyp().getText();
					if(TypeInfo.equals(Type))
					{
						System.out.println(Type+" Type is created==PASS");
					}
					else
					{
						System.out.println(Type+" Type is not created==FAIL");
					}
					
				  WebElement ele = h.getflink();
				  Actions act= new Actions(driver);
	           act.moveToElement(ele).perform();			  
				 
//			
//				   WebElement signOut=wait.until(ExpectedConditions.elementToBeClickable( By.linkText("Sign Out")));
//				   signOut.click();
	           
	           wait.until(ExpectedConditions.elementToBeClickable(h.getsign()));

	           h.getsign().click();			  
				 //driver.findElement(By.linkText("Sign Out")).click();
				  driver.quit();			  
				 
				  
		}

	}



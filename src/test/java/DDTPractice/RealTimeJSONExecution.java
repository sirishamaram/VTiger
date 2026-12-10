 package DDTPractice;


	
	

	import java.io.FileInputStream;
	import java.io.FileReader;
	import java.io.IOException;
	import java.time.Duration;
	import java.util.Random;

	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	import org.json.simple.JSONObject;
	import org.json.simple.parser.JSONParser;
	import org.json.simple.parser.ParseException;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	
	public class RealTimeJSONExecution {

	
		public static void main(String[] args) throws IOException, Throwable {
			
			//Read Common Data From JSon File
			JSONParser parser=new JSONParser();
			Object obj=parser.parse(new FileReader("‪C:\\Users\\Administrator\\OneDrive\\Documents\\CommonData.json"));
			JSONObject map=(JSONObject) obj;
					  
			  String URL=map.get("url").toString();
			  String BROWSER=map.get("browser").toString();
			  String USERNAME=map.get("username").toString();
			  String PASSWORD=map.get("password").toString();
			  
			  Random random=new Random();
			  int randomInt=random.nextInt(1000);
			  
			  FileInputStream fis1=new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx");
				Workbook wb=WorkbookFactory.create(fis1);
				Sheet sh=wb.getSheet("Sheet2");
				Row r=sh.getRow(1);
				Cell c=r.getCell(2);
				String OrgName=r.getCell(2).toString()+randomInt;
			  //read test data from excel
			  WebDriver driver;
			  if(BROWSER.equalsIgnoreCase("chrome"))
			  {
				 driver = new ChromeDriver(); 
			  }
			  else if(BROWSER.equalsIgnoreCase("edge"))
			  {
				  driver = new EdgeDriver();
			  }
			  else if(BROWSER.equalsIgnoreCase("firefox"))
			  {
				  driver = new FirefoxDriver();
			  }
			  else
			  {
				  driver = new ChromeDriver();
			  }
			 
			    //login to app
			//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				 driver.get(URL);
				 driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				 driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
				  driver.findElement(By.id("submitButton")).click();
				  
				  //navigate to the Organization
				  driver.findElement(By.linkText("Organizations")).click();
				  
				  //Click on Organization
				  driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
				  //enter the values
				  driver.findElement(By.name("accountname")).sendKeys(OrgName);
				  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				  
				  
				  
				  //logut the application
				
				  WebElement ele = (driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
				  Actions act= new Actions(driver);
	            act.moveToElement(ele).perform();			  
				  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
				   WebElement signOut=wait.until(ExpectedConditions.elementToBeClickable( By.linkText("Sign Out")));
				   signOut.click();
				  
				 //driver.findElement(By.linkText("Sign Out")).click();
				  driver.quit();			  
				 
				  			 

		}


	}



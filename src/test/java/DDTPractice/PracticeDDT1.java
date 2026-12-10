package DDTPractice;

	import java.io.FileInputStream;
	import java.io.IOException;
	import java.util.Properties;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;

	public class PracticeDDT1 {

		public static void main(String[] args) throws IOException {
			FileInputStream fis= new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\commondata.properties");
			Properties pob=new Properties();
			pob.load(fis);
			System.out.println(pob.getProperty("Url"));
			
			System.out.println(pob.getProperty("Username"));
			System.out.println(pob.getProperty("Password"));
//			System.out.println(pob.getProperty("Browser"));
		
			
			WebDriver driver= new FirefoxDriver();
			driver.get(pob.getProperty("Url"));
			driver.findElement(By.name("user_name")).sendKeys(pob.getProperty("Username"));
			driver.findElement(By.name("user_password")).sendKeys(pob.getProperty("Password"));
			driver.findElement(By.id("SubmitButton")).click();
			fis.close();
			
			

		}

	}



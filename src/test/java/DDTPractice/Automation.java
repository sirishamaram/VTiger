package DDTPractice;


	import java.io.File;
	import java.util.List;
	import java.util.Set;

	import org.openqa.selenium.Alert;
	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.Select;

	public class Automation {	

		public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			driver.findElement(By.id("name")).sendKeys("Sirisha");
	    	driver.findElement(By.id("email")).sendKeys("Siri@1234gmail.com");
			driver.findElement(By.id("phone")).sendKeys("8341494251");
			driver.findElement(By.id("textarea")).sendKeys("chimakurthi,Andhra Pradesh");
			driver.findElement(By.id("female")).click();
			List<WebElement> days=driver.findElements(By.xpath("//input[@type='checkbox']"));
			days.get(0).click();
			days.get(4).click();
			WebElement country=driver.findElement(By.id("country"));
			Select s=new Select(country);
			s.selectByVisibleText("Japan");
			
			WebElement colors=driver.findElement(By.id("colors"));
			Select s1=new Select(colors);
			s1.selectByIndex(6);
			
			WebElement Sorted=driver.findElement(By.id("animals"));
			Select s2=new Select(Sorted);
			s2.selectByIndex(3);
			Thread.sleep(2000);
			
			  WebElement W=driver.findElement(By.id("datepicker"));
			W.sendKeys("11/09/2026");
			W.sendKeys(Keys.ENTER);
			
			driver.findElement(By.id("txtDate")).click();
			driver.findElement(By.xpath("//a[@data-date='18']")).click();
			Thread.sleep(1000);
//			
			driver.findElement(By.id("start-date")).sendKeys("18/11/2026");
			driver.findElement(By.id("end-date")).sendKeys("23/11/2026");
			
			driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
			
			driver.findElement(By.id("result"));
			System.out.println("you selected a range of 5 days");
			Thread.sleep(3000);
	        
			//SINGLE FILE UPLOAD
	        File folder=new File("src/test/resources");
	        File[] files=folder.listFiles();
	        String path=null;
	        if(files!=null)
	        {
	        	for(File f1:files)
	        	{
	        	System.out.println(f1.getName());
	        	path=f1.getAbsolutePath();
	        	}
	        }
	        
		WebElement w=driver.findElement(By.id("singleFileInput"));
			w.sendKeys(path);
			Thread.sleep(2000);		
		driver.findElement(By.xpath("//form[@id='singleFileForm']//button")).click();
		Thread.sleep(1000);
//			
//	            //MULTIPLE FILES UPLOAD
				File f= new File("src/test/resources/133865889287221657.jpg");
				File f1= new File("src/test/resources/133850417533458545.jpg");

		    	WebElement w1=driver.findElement(By.id("multipleFilesInput"));
				w1.sendKeys(f.getAbsolutePath());
				w1.sendKeys(f1.getAbsolutePath());
				Thread.sleep(2000);		
//				
//				
//	           //POPUPS
			
			driver.findElement(By.id("alertBtn")).click();
			Alert alert=driver.switchTo().alert();
			System.out.println(alert.getText());
			alert.accept();
//			
			driver.findElement(By.id("confirmBtn")).click();
			Alert al=driver.switchTo().alert();
			System.out.println(al.getText());
			al.accept();
		
//			
			driver.findElement(By.id("promptBtn")).click();
			Alert ale=driver.switchTo().alert();
			System.out.println(ale.getText());
			ale.sendKeys("Spider");
			ale.accept();
//			
//			//DRAG AND DROP
			WebElement source= driver.findElement(By.id("draggable"));
			WebElement target=driver.findElement(By.id("droppable"));
			Actions act=new Actions(driver);
			act.dragAndDrop(source, target).perform();
			Thread.sleep(3000);
//			
//			//SVG TAGS
			driver.findElement(By.xpath("//*[name()='circle']")).click();
			Thread.sleep(2000);
//			
			//POPUP WINDOW
			String parent=driver.getWindowHandle();
			driver.findElement(By.xpath("//button[text()='Popup Windows']")).click();
			Set<String>windows=driver.getWindowHandles();
			for(String window:windows) {
				if(!window.equals(parent)) {
					driver.switchTo().window(window);
					System.out.println(driver.getTitle());
					driver.close();
				}
			}
//			//SWITCH BACK TO PARENT
			driver.switchTo().window(parent);
			Thread.sleep(2000);
			driver.close();
			
//			//MOUSE HOVER
			WebElement ele=driver.findElement(By.xpath("//button[@class='dropbtn']"));
			Actions ac=new Actions(driver);
			ac.moveToElement(ele).perform();
			
			//RANGE
			
			WebElement el=driver.findElement(By.xpath("//div[@id='slider-range']"));
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("argument[0].click();",el);
			
			
	     	Actions A=new Actions(driver);
	     	A.clickAndHold(el);
	     	A.moveByOffset(60, 120);
	     	A.release();
	     	A.perform();
			
			
			driver.quit();
			

		}

	}



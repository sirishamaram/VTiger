package DDTPractice;

	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.io.IOException;
	import java.util.List;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.CellType;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class WriteDataFromFlipkart {

		public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/search?q=mobiles&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");
			List<WebElement> mobiles=driver.findElements(By.xpath("//div[@class='RG5Slk']"));
			//List<WebElement> mobile=driver.findElements(By.xpath("//div[text()='Google Pixel 11 (Frost, 256 GB)']"));
			List<WebElement> cost=driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
			FileInputStream fis=new FileInputStream("‪C:\\Users\\Administrator\\OneDrive\\Documents\\Mobile.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			System.out.println("Names count "+ mobiles.size());
			System.out.println("Cost count "+ cost.size()); 

			Sheet sh=wb.getSheet("mobile");
			Row r=sh.getRow(0);
			Cell cel=r.createCell(1);
			cel.setCellType(CellType.STRING);
	         cel.setCellValue("MobileName");
		      cel.setCellValue("Price");
		      
		       int row = 1;
		       for (int i = 0; i < mobiles.size() && i < cost.size(); i++) {

		            Row row1 = sh.createRow(row++);

		            row1.createCell(0).setCellValue(mobiles.get(i).getText());
		            row1.createCell(1).setCellValue(cost.get(i).getText());
		        }
		       
		       FileOutputStream fos=new  FileOutputStream("C:\\Users\\Bhavanithopuri\\Downloads\\Mobile.xlsx");
		        wb.write(fos);
		        fos.close();
		        wb.close();
		        driver.quit();
		        //System.out.println("MobileName and Price saved in Excel");
		  
		}

	}
	



package DDTPractice;

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class SingleExcel {

		public static void main(String[] args) throws EncryptedDocumentException, IOException {
			FileInputStream fis = new FileInputStream("‪C:\\Users\\Administrator\\OneDrive\\Documents\\single.xlsx");

			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet("Sheet1");
			Row r=sh.getRow(0);
			Cell c=r.getCell(0);
			String val=c.getStringCellValue();
			System.out.println(val);
			wb.close();
			
			
			
		}

	
	
	}



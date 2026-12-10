package DDTPractice;


	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Row;              //Read Multiple data
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class MultipleExcel {

		public static void main(String[] args) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet("Sheet1");
			int rowcount=sh.getLastRowNum();
			for(int i=1;i<rowcount;i++) {
				Row r =sh.getRow(i);
				String col1=r.getCell(0).toString();
				String col2=r.getCell(1).toString();
				System.out.println(col1+"\t"+col2);
				
				wb.close();
				
			}
			
			
			

		}

	}



package DDTPractice;

	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.CellType;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class WriteDataFromExcel {

		public static void main(String[] args) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet("Sheet2");
			Row r=sh.getRow(1);
			Cell cel=r.createCell(4);
			cel.setCellType(CellType.STRING);
			cel.setCellValue("pass");
			
			FileOutputStream fos=new FileOutputStream("C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx");
			wb.write(fos);
			wb.close();
			System.out.println("excecuted");
			

		}

	}



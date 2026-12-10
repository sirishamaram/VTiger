package DDTPractice;

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class ExcelWithConditions {

		public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
			String ExceptedTestid="tc_04";
			String data1="";
			String data2="";
			String data3="";
			boolean flag=false;
			FileInputStream fis=new FileInputStream("‪C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet("Sheet2");
			int rowcount=sh.getLastRowNum();
			for(int i=1;i<=rowcount;i++) {
				String data="";
				try {
				 data=sh.getRow(i).getCell(0).toString();
				 if(data.equals(ExceptedTestid)) {
					 flag=true;
					 data1=data=sh.getRow(i).getCell(1).toString();
					 data2=data=sh.getRow(i).getCell(2).toString();
					 data3=data=sh.getRow(i).getCell(3).toString();
				 }
				}
				catch(Exception e) {}
				}
				if(flag==true) {
					System.out.println(data1+"\t"+data2+"\t"+data3);
				}
				else {
					System.out.println(ExceptedTestid+"is not available");
				}
				wb.close();
			}
			

		}



package TestNG;

	import org.testng.annotations.Test;

	public class DataProvider {
		@Test(dataProvider="getdata")
		public void sample(String name, String Model) {
			System.out.println(name+"-----"+Model);
		}
			@org.testng.annotations.DataProvider
			public Object[][] getdata(){
				Object[][] obj=new Object[2][2];
				obj[0][0]="M1";
				obj[0][1]="samsung";
				
				obj[1][0]="M2";
				obj[1][1]="iphone";
			
			return obj;
		
		
			
	}	
			
		}



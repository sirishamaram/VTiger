package BaseClassUtility;

	import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;

	public class BaseClass {
		
		
			@BeforeSuite
			public void configBS() {
				System.out.println("Before sutie");
			}
			

			@BeforeClass
			public void configBC() {
				System.out.println("Before class");
			}
			
			@BeforeMethod
			public void configBM() {
				System.out.println("Before Method");
			}
			
			@AfterMethod
			public void configAM() {
				System.out.println("After Method");
			}
			

			@AfterClass
			public void configAclass() {
				System.out.println("After class");
			}

			@AfterSuite
			public void configAS() {
				System.out.println("After Suite");
			}
		}



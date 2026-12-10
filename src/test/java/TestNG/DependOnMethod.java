package TestNG;

	import org.testng.annotations.Test;

	public class DependOnMethod {
		
		@Test
		public void test() {
			System.out.println("hello");
			
			}
		@Test(dependsOnMethods="test2")
		public void test1() {
			System.out.println("good morning");
		}
		@Test(priority=2)
		public void test2() {
			System.out.println("good evening");
		}

	}



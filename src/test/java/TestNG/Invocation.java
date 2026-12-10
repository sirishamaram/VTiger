package TestNG;


	import org.testng.annotations.Test;

	public class Invocation {
		
		@Test(priority=1, invocationCount=2,threadPoolSize=3)
		public void test() {
			System.out.println("hello");
			
			}
		@Test(priority=3)
		public void test1() {
			System.out.println("good morning");
		}
		@Test(priority=2)
		public void test2() {
			System.out.println("good evening");
		}

	}



package ListnerUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer {
         int count=0;
         int fcount=2;
	@Override
	public boolean retry(ITestResult result) {
		while(count<fcount) {
			count++;
			return true;
		}
		return false;
	}

}

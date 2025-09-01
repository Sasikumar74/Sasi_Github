package Demo_Pratice_TestNG;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class IMP_Sec_Listener  implements IRetryAnalyzer{
     
	
	int mincount = 0;
	int maxcount = 3;
	@Override
	public boolean retry(ITestResult result) {
		while(mincount<maxcount)
		{
			mincount++;
			return true;
		}
		
		return false;
	}

		
	
	
	
	

}

package Demo_Pratice_TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class calss_1 {
	@Test(groups= "smoke", retryAnalyzer = IMP_Sec_Listener.class)
	public void methode_1() {
		Assert.assertTrue(false);
		System.out.println("method_1");
		
	}
	@Test(groups= "sanity", dependsOnMethods = "methode_1", retryAnalyzer = IMP_Sec_Listener.class )
	public void methode_2() {
		
		
		System.out.println("method_2");
	}
	@Test(groups= "Retest", retryAnalyzer = IMP_Sec_Listener.class)
	public void methode_3() {
		
		System.out.println("method_3");
	}
	
	

}

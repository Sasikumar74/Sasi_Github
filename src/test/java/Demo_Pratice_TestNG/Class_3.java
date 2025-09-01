package Demo_Pratice_TestNG;

import org.testng.annotations.Test;

public class Class_3 {
	@Test(groups= "Retest")
	public void methode_7() {
		
		System.out.println("method_7");
	}
	@Test(groups= "sanity")
	public void methode_8() {
		
		System.out.println("method_8");
	}
	@Test(groups= "smoke")
	public void methode_9() {
		
		System.out.println("method_9");
	}

}

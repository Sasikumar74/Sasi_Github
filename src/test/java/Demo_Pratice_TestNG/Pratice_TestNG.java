package Demo_Pratice_TestNG;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Pratice_TestNG {
	
	
	@Test
	public void test1() {
		
		Assert.assertTrue(true);
		
	}
	@Test
	public void test2() {
		
		Assert.assertFalse(false);
	}
	
	@Test
	
	public void test3() {
		
		Assert.assertEquals(10, 10);
	}
	@Test
	public void test4() {
		
		String s = "Sasi";
		
		Assert.assertTrue(true, s);
	}
	@BeforeTest
	public void test5() {
		
		System.out.println("Program starting....");
	}
	

}

package Demo_Pratice_TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class demo_tesng {
	@Test(priority=-2)
	public void register() {
		
		System.out.println("registation complted");
		
	}
	@Test(priority = -1 , description= "This checking of the loging page")
  public void login() {
	 Assert.assertTrue(false);
	 System.out.println("login button");
	  
  }
  
  @Test(priority=0 , dependsOnMethods= "login")
  public void home_page() {
	  Assert.assertTrue(false);
	  System.out.println("home page");
  }
  @Test(priority=1, invocationCount = 3)
  public void cart() {
	  System.out.println("add cart");
  }
  
  @Test(priority=2, enabled=false)
  public void product() {
	  System.out.println("product");
  }
  @Test(priority=3, timeOut=2000)
  public void order() throws InterruptedException {
	  Thread.sleep(3000);
	  System.out.println("order");
  }
}

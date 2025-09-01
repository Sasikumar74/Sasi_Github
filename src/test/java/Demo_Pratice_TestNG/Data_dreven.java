package Demo_Pratice_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


import org.testng.annotations.Parameters;
public class Data_dreven {
	
	WebDriver driver = null;
	 @Parameters({"url"})
	@Test(priority =0)
	
	public void Test1(String url) {
		
		driver = new ChromeDriver();
		
		driver.get(url);
		
		driver.manage().window().maximize();
		System.out.println(url);
		
		
		
	}
	 @Parameters({"username", "pass"})
	@Test(priority =1)

	public void Test2(String username , String pass) {
		
		driver.findElement(By.id("email")).sendKeys(username);
		
		driver.findElement(By.id("pass")).sendKeys(pass);
		driver.findElement(By.name("login")).click();
		
	}
	
	
}

package Demo_Pratice_TestNG;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Base_Class_im {
	
WebDriver driver= null;
	@BeforeTest
  @Parameters({"browser"})
	public void setup(String browser) throws IOException, InterruptedException
	{
		
		
	switch (browser){
		
		case"chrome":
			driver = new ChromeDriver();
			break;
			
		case"edge":
			
			driver = new EdgeDriver();
			
			break;
			
		case"firefox":
			
			driver = new FirefoxDriver();
			
			break;
	    default:
				
				System.out.println("Browser not found");
	}
			
			driver.get("https://www.google.com/");
			
		
		}
	
	@Test
	public void cross_browser() {
		System.out.println("browser lanched");
	}

}

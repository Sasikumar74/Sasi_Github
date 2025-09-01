package Demo_Pratice_TestNG;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class baseClass {
	
	
WebDriver driver;
	
	@BeforeMethod
	public void setup() throws IOException, InterruptedException
	{
		File f = new File("\\Users\\kalig\\eclipse-workspace\\Demo_TestNG\\con_file\\cinfig.properties");
	
		FileReader fr = new FileReader(f);
		
		Properties prop = new Properties();
		
		prop.load(fr);
		
		if(prop.getProperty("browser").equalsIgnoreCase("chrome"))
	
		{
			driver = new ChromeDriver();
			driver.get(prop.getProperty("testURL"));
		}
		
		else
			
			if(prop.getProperty("browser").equalsIgnoreCase("edge"))
				
			{
				driver = new EdgeDriver();
				driver.get(prop.getProperty("testURL"));
			}
		
			else
				if(prop.getProperty("browser").equalsIgnoreCase("firefox"))
					
				{
					driver = new FirefoxDriver();
					driver.get(prop.getProperty("testURL"));
					
				
				}
		
		driver.findElement(By.id("email")).sendKeys("sasi");
		
		driver.findElement(By.id("pass")).sendKeys("12334434");
		driver.findElement(By.name("login")).click();
		
		
		
		
	}
	

	
	//@AfterMethod
	//public void tearDown()
	//{
	//	driver.quit();
	//}

}




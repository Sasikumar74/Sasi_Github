package Demo_Pratice_TestNG;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class IMP_ItestListener implements ITestListener {
	
	public static WebDriver driver;
	
	public void onTestStart(ITestResult result) {
		
		System.out.println("Test Start");
	   
	  }

	  
	   
	  public void onTestSuccess(ITestResult result) {
	    
		  System.out.println("Test Success");
	  }

	  
	  public void onTestFailure(ITestResult result) {
		  
		  System.out.println("Test Failure");
		  
		  driver=new ChromeDriver();
		  TakesScreenshot sce = (TakesScreenshot)driver;
			
		  File tmp = sce.getScreenshotAs(OutputType.FILE);
			
			File dcs = new File("./Screen_Shot/sasi"+System.currentTimeMillis()+".png");
			
			try {
				Files.copy(tmp, dcs);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
	    
	  }

	  
	  public void onTestSkipped(ITestResult result) {
		  
		  System.out.println("Test Skipped");
	    
	  }

	  public void onFinish(ITestContext context) {
	   
		  System.out.println("Test Finish");
	  }

}
	

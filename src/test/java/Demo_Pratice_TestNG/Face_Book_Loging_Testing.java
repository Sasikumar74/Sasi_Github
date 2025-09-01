package Demo_Pratice_TestNG;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Face_Book_Loging_Testing {
	
	WebDriver driver;
	
	
	
	@Test(priority= 0, dataProvider= "Data_Links" )
	
	public void login(String url_Data) {
		driver = new ChromeDriver();
		driver.get(url_Data);
		
	}
	@Test(priority = 1, dataProvider = "login")
	public void User_pss(String uname, String Password) {
		
		
		
		driver.findElement(By.id("email")).sendKeys(uname);
		driver.findElement(By.id("pass")).sendKeys(Password);
		driver.findElement(By.name("login")).click();
	}
	@DataProvider
	public String[]  Data_Links() {
		
		String [] links = {"https://www.facebook.com/"};
		return links;
		
	}
	 @DataProvider
	public Object[][] login(){
		
		Object[][] login_Names= {{"Sasi", "123455"},{"kavya", "12343434"},{"Rambabu Kaligatla", "9866307061"}};
		
		return login_Names;
		
		
		
				}

}

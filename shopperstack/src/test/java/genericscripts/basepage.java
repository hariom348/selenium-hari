package genericscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.homepage;
import pageobjects.loginpage;

public class basepage {
	public homepage hp;
	public WebDriver driver;
	@BeforeClass
	public void launchbrowser()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void launchApplication()
	{
		driver.get("https://practicetestautomation.com/practice-test-login/");
		login();
		 hp = new homepage(driver);
	}
	
	public void login()
	{
		LoginPageObject lp=new LoginPageObject(driver);
		lp.enterusn("student");
		lp.enterpsw("Password123");
		lp.clicklogin();		
	}
	@AfterMethod
	public void logout()
	{
		HomePageObject hp =new HomePageObject(driver);
		hp.clickLogout();
	}
	@AfterClass
	public void Closebrowser()
	{
		driver.close();
		
	}
}
 
package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class homepage {
		
	@FindBy(xpath="//a[.='Log out']")
	private WebElement logoutButton;
	
	public HomePageObject(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void clickLogout()
	{
		logoutButton.click();
			
		}

}

package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {
	@FindBy(id="username")
	private WebElement usntf;
	
	@FindBy(id="password")
	private WebElement pswtf;
	
	@FindBy(id="submit")
	private WebElement loginBtn;
	
	public LoginPageObject(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public void enterusn(String usn)
	{
		usntf.sendKeys(usn);
	}
	
	public void enterpsw(String psw)
	{
		pswtf.sendKeys(psw);
	}
	
	public void clicklogin()
	{
		loginBtn.click();
	}

}


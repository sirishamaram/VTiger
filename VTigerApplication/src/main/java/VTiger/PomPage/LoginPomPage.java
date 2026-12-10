package VTiger.PomPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPomPage {
	
	@FindBy(name="user_name")
	private WebElement usernameTxt;
	
	@FindBy(name="user_password")
	private WebElement PasswordTxt;
	
	@FindBy(id="submitButton")
	private WebElement LoginBtn;
	
	public LoginPomPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getUsernameTxt() {
		return usernameTxt;
	}

	public WebElement getPasswordTxt() {
		return PasswordTxt;
	}

	public WebElement getLoginBtn() {
		return LoginBtn;
	}
	
	public void login(String Username, String Password) {
		usernameTxt.sendKeys(Username);
		PasswordTxt.sendKeys(Password);
		LoginBtn.click();
	

    }
}


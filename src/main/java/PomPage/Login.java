package PomPage;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Login {
		
		@FindBy(name="user_name")
		private WebElement UName;
		
		@FindBy(name="user_password")
		private WebElement pwd;
		
		@FindBy(id="submitButton")
		private WebElement LoginBtn;
		
		public Login(WebDriver driver) {
			PageFactory.initElements(driver,this);
		}

		public WebElement getUName() {
			return UName;
		}

		public WebElement getPwd() {
			return pwd;
		}

		public WebElement getSub() {
			return LoginBtn;
		}
		
		public void login(String Username, String Password) {
			UName.sendKeys(Username);
			pwd.sendKeys(Password);
			LoginBtn.click();
			
		}
		
		
		

	}



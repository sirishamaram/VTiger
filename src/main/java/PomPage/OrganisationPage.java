package PomPage;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class OrganisationPage {
		
		@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
		private WebElement creabtn;
		
		@FindBy(name="accountname")
		private WebElement OName;
		
		@FindBy(name="industry")
		private WebElement Ind;
		
		@FindBy(name="accounttype")
		private WebElement Typ;
		
		@FindBy(xpath="//input[@title='Save [Alt+S]']")
		private WebElement save;
		
		@FindBy(id="phone")
		private WebElement ph;
		
		public OrganisationPage (WebDriver driver) {
			PageFactory.initElements(driver,this);
		}

		public WebElement getCrea() {
			return creabtn;
		}

		public WebElement getOName() {
			return OName;
		}

		public WebElement getInd() {
			return Ind;
		}

		public WebElement getTyp() {
			return Typ;
		}

		public WebElement getSave() {
			return save;
		}
		public WebElement getph() {
			return ph;
		}
		
		public void getaccname(String orgname) {
			OName.sendKeys(orgname);
			
		}
		
		

		public void getIndustryDD(String industryName) {
			Ind.sendKeys(industryName);
			
		}
		
		public void getTypeDD(String TypeName)
		{
			Typ.sendKeys(TypeName);
		}
		
		public void getPhoneNumber(String PhoneNumber)
		{
			ph.sendKeys(PhoneNumber);
		}
		public void navigateToCreate() {
			creabtn.click();
	}
	}



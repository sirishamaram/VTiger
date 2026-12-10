package VTiger.PomPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationPomPage {
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createBtn;
	
	@FindBy(name="accountname")
	private WebElement Orgname;
	
	@FindBy(name="industry")
	private WebElement indDD;
	
	@FindBy(name="accounttype")
	private WebElement typeDD;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
    private WebElement saveBtn;
	
	public OrganisationPomPage (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getOrgname() {
		return Orgname;
	}


	public WebElement getIndDD() {
		return indDD;
	}


	public WebElement getTypeDD() {
		return typeDD;
	}


	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void getaccname(String orgname) {
		Orgname.sendKeys(orgname);
		
	}
	
	
	public void getIndustryDD(String industryName) {
		indDD.sendKeys(industryName);
		
	}
	
	public void getTypeDD(String TypeName)
	{
		typeDD.sendKeys(TypeName);
	}
	
	public void navigateToCreate() {
		createBtn.click();
 }
	
}

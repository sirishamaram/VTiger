package VTiger.PomPage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class HomePomPage {
	VTiger.GenericUtilities.UtilityClassObject uco=new VTiger.GenericUtilities.UtilityClassObject();
	
	@FindBy(linkText="Calendar")
	private WebElement calendarlink;
	
	@FindBy(linkText="Organizations")
	private WebElement Orglink;
	
	@FindBy(linkText="Contacts")
	private WebElement contatlink;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement AdminBtn;
	
	@FindBy(xpath="//a[@href='index.php?module=Users&action=Logout']")
	private WebElement signout;
	

	public HomePomPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}


	public WebElement getCalendarlink() {
		return calendarlink;
	}


	public WebElement getOrglink() {
		return Orglink;
	}


	public WebElement getContatlink() {
		return contatlink;
	}
	
	
	
	public WebElement getAdminBtn() {
		return AdminBtn;
	}


	public WebElement getSignout() {
		return signout;
	}


	public void navigateToOrg() {
		Orglink.click();

	}

	public void navigateToCon() {
		contatlink.click();
	}
	
	public void logoutApp(WebDriver driver) {
		VTiger.GenericUtilities.WebDriverUtilities util = new VTiger.GenericUtilities.WebDriverUtilities();
		util.visibilityOfElementLocatedExWait("dvHeaderText");

		// 2. Locate and interact with the profile icon
		WebElement profile = uco.getDriver().findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		VTiger.GenericUtilities.ActionUtility act = new VTiger.GenericUtilities.ActionUtility();
		act.ActionUtils(driver);
		act.mouseHoverElement(profile);
		act.clickElement(profile); // Note: You may not need both hover and click depending on how the Vtiger menu
									// triggers

		// 3. Wait for and click Sign Out
		WebElement logout = uco.getDriver().findElement(By.linkText("Sign Out"));
		util.elementToClickableExplicitWait(logout);
		act.clickElement(logout);
}	


}

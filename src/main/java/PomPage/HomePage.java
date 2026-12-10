 package PomPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtilities.ActionUtility;
import GenericUtilities.UtilityClassObject;
import GenericUtilities.WebDriverUtilities;

public class HomePage {
	
	UtilityClassObject uco=new UtilityClassObject();

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@href='index.php?module=Calendar&action=index']")
	private WebElement calelink;

	@FindBy(linkText = "Organizations")
	private WebElement orglink;

	@FindBy(xpath = "//a[@href='index.php?module=Contacts&action=index']")
	private WebElement con;

	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement Flink;

	@FindBy(linkText = "Sign Out")
	private WebElement sign;

	public WebElement getCal() {
		return calelink;
	}

	public WebElement getOrg() {
		return orglink;
	}

	public WebElement getCon() {
		return con;
	}

	public WebElement getflink() {
		return Flink;
	}

	public WebElement getsign() {
		return sign;
	}
	
	public void logoutApp(WebDriver driver) {
		WebDriverUtilities util = new WebDriverUtilities();
		util.visibilityOfElementLocatedExWait("dvHeaderText");

		// 2. Locate and interact with the profile icon
		WebElement profile = uco.getDriver().findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		ActionUtility act = new ActionUtility();
		act.ActionUtils(driver);
		act.mouseHoverElement(profile);
		act.clickElement(profile); // Note: You may not need both hover and click depending on how the Vtiger menu
									// triggers

		// 3. Wait for and click Sign Out
		WebElement logout = uco.getDriver().findElement(By.linkText("Sign Out"));
		util.elementToClickableExplicitWait(logout);
		act.clickElement(logout);
	}

	public void navigateToOrg() {
		orglink.click();

	}

	public void navigateToCon() {
		con.click();
	}
}

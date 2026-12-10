package VTiger.PomPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPomPage {
	 
	@FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement createBtn;
	
	@FindBy(name="lastname")
	private WebElement Lastname;
	
	@FindBy(name="support_start_date")
	private WebElement strtdate;
	
	@FindBy(name="support_end_date")
	private WebElement enddate;
	
	public ContactPomPage (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getLastname() {
		return Lastname;
	}

	public WebElement getStrtdate() {
		return strtdate;
	}

	public WebElement getEnddate() {
		return enddate;
	}
	
	

}

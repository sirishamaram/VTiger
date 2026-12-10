 package VTiger.TestScripts;

import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;
import VTiger.GenericUtilities.ActionUtility;
import VTiger.GenericUtilities.JavaUtility;
import VTiger.PomPage.HomePomPage;
import VTiger.PomPage.OrganisationPomPage;

public class createOrgWithNameTest extends BaseClass {
	@Test
	public void WithOrgName() throws Throwable
	{

		//navigate to organization
		HomePomPage hp=new HomePomPage(driver);
		
		ActionUtility act=new ActionUtility();
		act.ActionUtils(driver);
//		
//		//WebElement targetLink=ntf.getOrglink();
//		act.clickElement(hp.getOrg());
		Thread.sleep(4000);
		hp.getOrglink().click();
		System.out.println("hi bye");
				
		//click on new organiztion
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String path="C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx";
		OrganisationPomPage op=new OrganisationPomPage(driver);
		op.getCreateBtn().click();
		String orgname=fis.getDataFromExcelFile(path, "OrgName", 1, 2)+randomint+"";
		OrganisationPomPage orgpage=new OrganisationPomPage(driver);
		//act.clickElement(orgpage.getCrea());
		orgpage.getaccname(orgname);
			
		act.clickElement(orgpage.getSaveBtn());
	}


}

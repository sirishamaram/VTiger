package BaseClassUtility;
	import org.testng.annotations.Test;

import GenericUtilities.ActionUtility;
import GenericUtilities.JavaUtility;
import PomPage.HomePage;
import PomPage.OrganisationPage;
	
	

	public class createOrgWithNameTest  extends BaseClass1{
		
		@Test
		public void WithOrgName() throws Throwable
		{
			
			//navigate to organization
			HomePage hp=new HomePage(driver);
			
//			ActionUtility act=new ActionUtility();
//			act.ActionUtils(driver);
//			
//			//WebElement targetLink=ntf.getOrglink();
//			act.clickElement(hp.getOrg());
			Thread.sleep(4000);
			hp.getOrg().click();
			System.out.println("hi bye");
					
			//click on new organiztion
			JavaUtility ju=new JavaUtility();
			int randomint=ju.randomNumber();
			String path="C:\\Users\\Administrator\\OneDrive\\Documents\\Multiple.xlsx";
			OrganisationPage op=new OrganisationPage(driver);
			op.getCrea().click();
			String orgname=fis.getDataFromExcelFile(path, "OrgName", 1, 2)+randomint+"";
			OrganisationPage orgpage=new OrganisationPage(driver);
			//act.clickElement(orgpage.getCrea());
			orgpage.getaccname(orgname);
				
			//act.clickElement(orgpage.getSave());
		}

	}



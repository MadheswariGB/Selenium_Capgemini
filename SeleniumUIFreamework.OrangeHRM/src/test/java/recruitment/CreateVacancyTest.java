package recruitment;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.OrangeHrmSeleniumFrameworkGeneric_utility.ActionsHelper;
import com.OrangeHrmSeleniumFrameworkGeneric_utility.Base_class;
import com.OrangeHrmSeleniumFrameworkGeneric_utility.ExcelUtility;
import com.OrangeHrmSeleniumFrameworkObject_Repository.AddVacancyPage;
//import com.OrangeHrmSeleniumFrameworkObject_Repository.RecruimentPage;
import com.OrangeHrmSeleniumFrameworkObject_Repository.DashBoardPage;
import com.OrangeHrmSeleniumFrameworkObject_Repository.RecruitmentPage;
import com.OrangeHrmSeleniumFrameworkObject_Repository.VacanciesPage;

public class CreateVacancyTest extends Base_class {
	    
		@Test
		public void addVacancy() throws Exception {
			DashBoardPage dbp=new DashBoardPage(driver);
			RecruitmentPage rp=new RecruitmentPage(driver);
			VacanciesPage vp=new VacanciesPage(driver);
			AddVacancyPage addvp=new AddVacancyPage(driver);
			//Actions action = new Actions(driver);
			ActionsHelper ah=new ActionsHelper(driver);
			ExcelUtility eu=new ExcelUtility();
			
			//dashboard
			dbp.clickRequirementLink();
			//recruiment page
			rp.clickVacanciesLink();
			//click add 
			vp.clickAddbtn();
			//recruiment vacancy
			
			String path="C:\\OrangeHrm testScriptdata\\VacanciesData.xlsx";
			eu.loadExcelFile(path,"addVacancy");
			String vacancyName = eu.getDataFromSingleCell(1, 1);
			String description = eu.getDataFromSingleCell(1, 2);
			String hiringManager = eu.getDataFromSingleCell(1, 3);
			String positions = eu.getDataFromSingleCell(1, 4);
			
			addvp.setVacancyName(vacancyName);
			
			ah.navigateDownDropdown(addvp.getJobTitle(),1,3);
			addvp.setDescription(description);
			
			ah.scrollDownAutoSuggestion("a",addvp.getHiringMgr(), 5, 1);
			addvp.setNumOfPos(positions);
			addvp.getSaveBtn();
			
			List<WebElement> valiationVacancy = driver.findElements(By.xpath("//div[@class=\"oxd-table-row oxd-table-row--with-border\"]"));
			  
	        for(WebElement vacancy: valiationVacancy) {
	        	String name=vacancy.getText();
	        	Assert.assertEquals(name,eu.getDataFromSingleCell(1, 1));
	        	if(name.equals(eu.getDataFromSingleCell(1, 1))) {
	        		Reporter.log("passed");
	        	}else {
	        		Reporter.log("failed");
	        	}
	        	
	        	
	        }		
		}
}





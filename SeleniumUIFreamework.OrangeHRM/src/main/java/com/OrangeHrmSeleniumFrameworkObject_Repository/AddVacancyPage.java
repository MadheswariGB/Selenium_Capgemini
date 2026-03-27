package com.OrangeHrmSeleniumFrameworkObject_Repository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddVacancyPage {
	
		public AddVacancyPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="//label[text()='Vacancy Name']/../..//input")
		private WebElement VacancyName;
		
		@FindBy(xpath="//label[.='Job Title']/../..//div[@class='oxd-select-text--after']")
		private WebElement JobTitle;
		
		@FindBy(css="[placeholder='Type description here']")
		private WebElement Description;
		
		@FindBy(xpath="//label[text()='Hiring Manager']/../..//input")
		private WebElement HiringMgr;
		
		@FindBy(xpath="//label[text()='Number of Positions']/../..//input")
		private WebElement NumOfPos;
		
		@FindBy(css="[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
		private WebElement SaveBtn;

		public WebElement getVacancyName() {
			return VacancyName;
		}

		public void setVacancyName(String vacancyName) {
			getVacancyName().sendKeys(vacancyName);
		}

		public WebElement getJobTitle() {
			return JobTitle;
		}

		

		public WebElement getDescription() {
			return Description;
		}

		public void setDescription(String description) {
			getDescription().sendKeys("Recruitment of technically sound engineers");
		}

		public WebElement getHiringMgr() {
			return HiringMgr;
		}

		

		public WebElement getNumOfPos() {
			return NumOfPos;
		}

		public void setNumOfPos(String numOfPos) {
			getNumOfPos().sendKeys(numOfPos);
		}

		public WebElement getSaveBtn() {
			return SaveBtn;
		}

		public void clickSaveBtn(String saveBtn) {
			getSaveBtn().click();
		}
		
		
		

	}



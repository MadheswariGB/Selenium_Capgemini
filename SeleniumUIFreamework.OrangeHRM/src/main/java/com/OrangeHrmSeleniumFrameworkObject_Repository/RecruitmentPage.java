package com.OrangeHrmSeleniumFrameworkObject_Repository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RecruitmentPage {
	WebDriver driver;
	

	
		public RecruitmentPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		@FindBy(linkText="Vacancies")
		private WebElement vacanciesLink;
		
		
		public WebElement getVacanciesLink() {
			return vacanciesLink;
		}
		public void clickVacanciesLink() {
			getVacanciesLink().click();
		}
		//addbutton
		@FindBy(css="[class='oxd-button oxd-button--medium oxd-button--secondary']")
		private WebElement addBtn;
		
		public WebElement getaddBtn() {
			return addBtn;
		}
		public void clickadd() {
			getaddBtn().click();
		}
		
		@FindBy(name="firstName")
        private WebElement firstName;


		public WebElement getFirstName() {
			return firstName;
		}
		public void clickFirstName() {
			getFirstName().click();
		}
		
		@FindBy(name="middleName")
		private WebElement middleName;
		
		
		public WebElement getMiddleName() {
			return middleName;
		}
		public void clickMiddleName() {
			getMiddleName().click();
		}
		
		@FindBy(name="lastName")
		private WebElement lastName;
		
		
		public WebElement getLastName() {
			return lastName;
		}
		public void clickLastName() {
			getLastName().click();
		}
		
		@FindBy(xpath="//input[@placeholder='Type here']")
		private WebElement emailId;
		
		public WebElement getEmailId() {
			return emailId;
		}
		public void clickEmailId() {
			getEmailId().click();
		}
		
		@FindBy(xpath="//label[.='Contact Number']/../..//input")
		private WebElement contactNo;
		
		public WebElement getContactNo() {
			return contactNo;
		}
		public void clickContactNo() {
			getContactNo().click();
		}
		
		

		
	}



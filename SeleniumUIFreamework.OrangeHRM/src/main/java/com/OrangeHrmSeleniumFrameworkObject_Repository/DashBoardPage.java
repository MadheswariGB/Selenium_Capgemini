package com.OrangeHrmSeleniumFrameworkObject_Repository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	
		WebDriver driver;

		public DashBoardPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}

		@FindBy(linkText = "PIM")
		private WebElement pimLink;

		@FindBy(linkText = "Recruitment")
		private WebElement recruitment;

		@FindBy(xpath = "//li[@class='oxd-userdropdown']")
		private WebElement logoutDropDown;
		
		@FindBy(linkText="Logout")
		private WebElement logoutLink;

		public WebElement getPimLink() {
			return pimLink;
		}

		public void clickPimLink() {
			getPimLink().click();
		}

		public WebElement getRecruitment() {
			return recruitment;
		}

		public void clickRequirementLink() {
			getRecruitment().click();
		}

		public WebElement getLogoutDropDown() {
			return logoutDropDown;
		}

		public void clickLogoutDropDown() {
			getLogoutDropDown().click();
		}
		
		public WebElement getLogoutLink() {
			return logoutLink;
		}

		public void clickLogoutLink() {
			getLogoutLink().click();
		}
		public void logout() {
			clickLogoutDropDown();
			clickLogoutLink();
		}

	}
	



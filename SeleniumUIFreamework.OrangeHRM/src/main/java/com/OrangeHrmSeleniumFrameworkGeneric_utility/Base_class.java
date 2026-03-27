package com.OrangeHrmSeleniumFrameworkGeneric_utility;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.OrangeHrmSeleniumFrameworkObject_Repository.DashBoardPage;
import com.OrangeHrmSeleniumFrameworkObject_Repository.Login_Page;

@Listeners(com.OrangeHrmSeleniumFrameworkGeneric_utility.ListenersImplementation.class)
public class Base_class {

		public WebDriver driver;
		Login_Page lp;
		FileUtility fiu = new FileUtility();
		WebDriverUtility wdu;
		public String Browser;
		DashBoardPage dsp;

		@BeforeSuite
		public void configbeforeSuite() {
			Reporter.log("Executing BeforeSuite", true);
		}

		@BeforeTest
		public void configbeforeTest() {
			Reporter.log("Executing BeforeTest", true);
		}
		
		@Parameters("BROWSER")

		@BeforeClass(groups= {"Regression","Smoke"})
		public void configbeforeClass() throws IOException {
			Reporter.log("---Launching the browser----", true);

//			fis = new FileInputStream("./src/test/resources/OrangeHRM_CommonData/commondata.properties");
//			prop = new Properties();
//			prop.load(fis);
			

			Browser = fiu.getPropertyKeyValue("browser");
			if (Browser.contains("chrome")) {
				driver = new ChromeDriver();
			} else if (Browser.contains("firefox")) {
				driver = new FirefoxDriver();
			} else if (Browser.contains("edge")) {
				driver = new EdgeDriver();
			}
			wdu=new WebDriverUtility(driver);
			lp = new Login_Page(driver);
			dsp=new DashBoardPage(driver);
			wdu.Maximize();
			wdu.waitForElementsToLoad(30);

		}

		@BeforeMethod
		public void configbeforeMethod() throws IOException {
			Reporter.log("---Navigating to the application and login-----", true);


			String URL =fiu.getPropertyKeyValue("url");
			String userName = fiu.getPropertyKeyValue("username");
			String password = fiu.getPropertyKeyValue("password");
			
			wdu.navigateToApplication(URL);
			lp.login(userName, password);
		}

		@AfterMethod
		public void configafterMethod() {
			Reporter.log("Logging out", true);
			dsp.logout();
		}

		@AfterClass
		public void configafterClass() {
			Reporter.log("Executing AfterClass", true);
			wdu.closingBrowserWindow();
		}

		@AfterTest
		public void configafterTest() {
			Reporter.log("Executing AfterTest", true);
		}

		@AfterSuite
		public void configafterSuite() {
			Reporter.log("Executing AfterSuite", true);
		}
	}
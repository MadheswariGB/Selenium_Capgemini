package demo;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.OrangeHrmSeleniumFrameworkGeneric_utility.FileUtility;
import com.OrangeHrmSeleniumFrameworkGeneric_utility.WebDriverUtility;
import com.OrangeHrmSeleniumFrameworkObject_Repository.Login_Page;


public class LoginTest {
	@Test
	
	public void login() throws IOException {
		
				
				ExtentReports extent = new ExtentReports();
				ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/login_report.html");
				extent.attachReporter(spark);
				ExtentTest test = extent.createTest("Login Test");
				
				WebDriver driver = new ChromeDriver();
				
				WebDriverUtility wu = new WebDriverUtility(driver);
				FileUtility fu = new FileUtility();
				Login_Page lp = new Login_Page(driver);
				wu.Maximize();
				wu.waitForElementsToLoad(20);
				
				String urlPath = fu.getPropertyKeyValue("url");
				String un = fu.getPropertyKeyValue("username");
				String pass = fu.getPropertyKeyValue("password");
				
				//Navigating the application
				wu.navigateToApplication(urlPath);
				test.log(Status.INFO, "Navigating to orangeHRM login page");
				//test.info("Navigating tomorangeHRM login page");
				lp.login(un,pass);
				
				test.log(Status.PASS, "Login Sucessful");
				//test.pass("Login successful");
				extent.flush();
			}

}

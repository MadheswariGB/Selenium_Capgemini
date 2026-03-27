package demo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.OrangeHrmSeleniumFrameworkGeneric_utility.WebDriverUtility;
import com.OrangeHrmSeleniumFrameworkObject_Repository.DashBoardPage;
import com.OrangeHrmSeleniumFrameworkObject_Repository.Login_Page;

public class CaptureScreenshot {
	@Test
	
	public void screenShot() throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		DashBoardPage dsp=new DashBoardPage(driver);
		WebDriverUtility wu = new WebDriverUtility(driver);	
		Login_Page lp=new Login_Page(driver);
		
		wu.Maximize();
		wu.waitForElementsToLoad(20);
		wu.navigateToApplication("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
		lp.login("Admin", "admin123");
		Thread.sleep(2000);
		
		//Capture the screenshot og home page
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp=  ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("./Reports/dashboard.png");
		FileHandler.copy(temp, perm);
		//capture th escreenshot of web element
		WebElement recruitmentLink=dsp.getRecruitment();
		File tempsrc=recruitmentLink.getScreenshotAs(OutputType.FILE);
		File permTrg=new File("./Reports/recruitmentlink.png");
		FileHandler.copy(tempsrc, permTrg);
		
	}

}

package pim;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

public class TestCase1 {

		
		WebDriver driver = null;
		
		@Test(priority=0)
		public void launch() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
		
		@Test (priority=1)
		public void login() {
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.findElement(By.name("username")).sendKeys("Admin");
			driver.findElement(By.name("password")).sendKeys("admin123");
			driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
		}
		
		@Test(priority=2)
		public void PIM() {
		
			driver.findElement(By.xpath("//span[.='PIM']")).click();
			driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
			
			driver.findElement(By.name("firstName")).sendKeys("Madheswri");
			driver.findElement(By.name("middleName")).sendKeys("G");
			driver.findElement(By.name("lastName")).sendKeys("B");
			
			driver.findElement(By.xpath("//label[.='Employee Id']/../..//input")).sendKeys("12345");
			driver.findElement(By.cssSelector("[class='oxd-switch-input oxd-switch-input--active --label-right']")).click();
			driver.findElement(By.xpath("//label[.='Username']/../..//input")).sendKeys("Madhu_GB");
			driver.findElement(By.xpath("//label[.='Password']/../..//input")).sendKeys("Madhu@h1");
			driver.findElement(By.xpath("//label[.='Confirm Password']/../..//input")).sendKeys("Madhu@h1");
			driver.findElement(By.xpath("//button[.=' Save ']")).click();
		}	
		
		@Test(priority=3)
		
		public void Admin() {
//			span[.='Admin']
			driver.findElement(By.xpath("//span[.='Admin']")).click();
			//enter usernsme
			WebElement we=driver.findElement(By.xpath("//label[.='Username']"));
			WebElement adminUserName=driver.findElement(RelativeLocator.with(By.tagName("input")).below(we));
			adminUserName.sendKeys("Madhu_GB");
			//select role
			WebElement role=driver.findElement(RelativeLocator.with(By.tagName("div")).toRightOf(adminUserName));
			role.click();
			
			driver.findElement(By.xpath("//div[@role='option']//span[text()='ESS']")).click();
			WebElement empName = driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(role));
			empName.sendKeys("Madheswri");

			driver.findElement(By.xpath("//div[@role='option']//span[text()='Madheswri G B']")).click();
			driver.findElement(RelativeLocator.with(By.tagName("div")).toRightOf(empName)).click();
			driver.findElement(By.xpath("//div[@role='option']//span[text()='Enabled']")).click();
			driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space'] ")).click();
//			driver.quit();
			
			if(driver.getPageSource().contains("Madheswri G B"))
	        {
	            System.out.println("User ID is present");
	        }
	        else
	        {
	            System.out.println("User ID is not present");
	        }
			driver.findElement(By.cssSelector("[class='oxd-userdropdown-tab']")).click();
			driver.findElement(By.xpath("//a[.='Logout']")).click();
		}
		    
		
		
			
		
}

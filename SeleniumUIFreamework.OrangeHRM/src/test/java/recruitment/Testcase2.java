package recruitment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

public  class Testcase2 {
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
	
	public void recruitment() {
		//name
		driver.findElement(By.xpath("//span[text()='Recruitment']")).click();
		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		driver.findElement(By.name("firstName")).sendKeys("Madhu");
		driver.findElement(By.name("middleName")).sendKeys("G");
		driver.findElement(By.name("lastName")).sendKeys("B");
		//dropdown
		WebElement vacancy=driver.findElement(By.xpath("//label[.='Vacancy']"));
		driver.findElement(RelativeLocator.with(By.cssSelector("[class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")).below(vacancy)).click();
		driver.findElement(By.xpath("//div[@role='option']//span[text()='Junior Account Assistant']")).click();
		//email
//		driver.findElement(By.xpath("//input[@placeholder='Type here']")).click();
		//contact no
//		driver.findElement(By.xpath("(//label[.='Contact Number']/../..//input")).sendKeys("4589625446");
		//resume
		driver.findElement(By.xpath("//input[@type=\"file\"]")).sendKeys("C:/Users/welcome/OneDrive/Desktop/certificates/Madheswari.G.B_Training completion (1).pdf");
		//keyword
		driver.findElement(By.xpath("//n input[@placeholder='Enter comma seperated words...']")).sendKeys("java,python");
		//calender
		driver.findElement(By.cssSelector("[placeholder='yyyy-dd-mm']")).click();
		//save
		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
	}
		@Test(priority=3)
		
		public void candidates() {
		
		//candidates
		driver.findElement(By.linkText("Candidates"));
	
	
	
	
	
	
	
	}
}

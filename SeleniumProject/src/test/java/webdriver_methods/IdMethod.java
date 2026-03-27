package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		
		// typing selenium in he search text fields
		driver.findElement(By.id("APjFqb")).sendKeys("Selenium");

		
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		// typing selenium in he search text fields
		driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys("Madheswari");
		
		driver.get("https://qspiders.com/");
		Thread.sleep(2000);
		
		// typing selenium in he search text fields
		driver.findElement(By.id("teleports")).sendKeys("hiii");
		
		
		driver.get("https://leetcode.com/accounts/login/");
		Thread.sleep(2000);
		
		// typing selenium in he search text fields
		driver.findElement(By.id("navbar-container")).sendKeys("hiii");
		
		
		
		
		
		
		
		
		
		
		

	}

}

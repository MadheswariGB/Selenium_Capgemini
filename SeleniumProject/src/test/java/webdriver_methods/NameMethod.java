package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://student.qspiders.com/login");
		Thread.sleep(2000);
		driver.findElement(By.name("email")).sendKeys("Admin");
		
		driver.findElement(By.name("password")).sendKeys("admin123");

	}

}

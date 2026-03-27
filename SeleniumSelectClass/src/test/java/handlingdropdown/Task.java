package handlingdropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		//handle the popup
		
		driver.switchTo().alert().accept();
		driver.findElement(By.id("small-searchterms")).sendKeys("Computer");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		
		
		

	}

}

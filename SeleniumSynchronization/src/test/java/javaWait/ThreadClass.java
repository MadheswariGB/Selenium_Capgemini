package javaWait;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThreadClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubWebDriver driver = new ChromeDriver();
		//taestcase
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		//sleep(long millis); 
		Thread.sleep(2000);
		//navigate to ebay
		driver.navigate().to("https://www.ebay.com/");
		//sleep(long milis,nano)
		Thread.sleep(1500, 100);
		driver.navigate().to("https://www.shoppersstack.com/");
		//sleep(Duration)
		Thread.sleep(Duration.ofSeconds(5));
		
		driver.quit();
		
	}

}

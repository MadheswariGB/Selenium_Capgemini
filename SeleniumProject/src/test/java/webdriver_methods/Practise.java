package webdriver_methods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practise {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		
		WebElement orange = driver.findElement(By.partialLinkText("OrangeHRM, Inc"));
		
		String parentId = driver.getWindowHandle();
		orange.click();
		
		Set<String> allWindow = driver.getWindowHandles();
		allWindow.remove(parentId);
		for(String childId : allWindow) {
			driver.switchTo().window(childId);
		}
		
		//validates

		System.out.println(driver.getCurrentUrl());
		
		String title = driver.getTitle();
		if(title!=null) {
			System.out.println("Title is: "+title);
		}
		else {
			System.out.println("no title");
		}
		
		driver.close();
		
		driver.switchTo().window(parentId);
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();

}
}

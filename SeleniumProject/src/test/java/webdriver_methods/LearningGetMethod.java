package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningGetMethod {

	public static void main(String[] args) {
		//launching the browser
		WebDriver driver=new ChromeDriver();
		//navigating to youtube
		driver.get("https://youtube.com/");
		
		String title=driver.getTitle();
		System.out.println(title);
		
		System.out.println(driver.getTitle());
		
		
		driver.get("https://www.amazon.com/");
		
		String title1=driver.getTitle();
		System.out.println(title1);
		
		System.out.println(driver.getTitle());
		
		

	}

}

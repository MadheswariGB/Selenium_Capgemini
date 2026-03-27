package navigation;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToURL {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		
		URL url=new URL("https://www.flipkart.com/");
		driver.navigate().to(url);
		Thread.sleep(2000);
		driver.navigate().to("https://www.ubereats.com/in?srsltid=AfmBOoo9G7pHbCmjySURFR7NUTRsT3Ud9lL-VI7fiuClPf6-BTUWHOtJ");
		
		
	}

}

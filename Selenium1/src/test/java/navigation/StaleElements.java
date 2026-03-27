package navigation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    Thread.sleep(2000);
	    WebElement searchTF=driver.findElement(By.id("small-searchterms"));
	    searchTF.sendKeys("mobile");
	    Thread.sleep(2000);
	    
	    driver.navigate().refresh();
	    Thread.sleep(2000);
	    searchTF.sendKeys("Mobile");

	}

} 

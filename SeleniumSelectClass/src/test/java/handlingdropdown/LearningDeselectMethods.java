package handlingdropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearningDeselectMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(2000);
		
		Select scl=new Select(driver.findElement(By.id("select-multiple-native")));
		scl.selectByVisibleText("Fjallraven - Foldsac...");
		scl.selectByVisibleText("Mens Casual Premium ...");
		scl.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(2000);
		
		scl.deselectByIndex(3);
		Thread.sleep(2000);
		
		scl.deselectByVisibleText("Fjallraven - Foldsac...");
		Thread.sleep(2000);
		scl.deselectByValue("Mens Cotton Jacket");
		Thread.sleep(2000);
		
		scl.selectByVisibleText("Fjallraven - Foldsac...");
		scl.selectByVisibleText("Mens Casual Premium ...");
		scl.selectByVisibleText("Mens Cotton Jacket...");
		
		
		
		
		
		
		

	}

}

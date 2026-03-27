package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathMultipleAttributes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//a[text()='Build your own expensive computer']/../..//input")).click();
		
		driver.get("https://demoapps.qspiders.com/ui/duplicate?sublist=0&scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[.=' RedMi ']/..//input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[.='Samsung']/../..//input")).click();
		
		

	}

}

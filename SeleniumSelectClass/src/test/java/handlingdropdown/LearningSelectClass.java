package handlingdropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearningSelectClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		
		WebElement dropdown = driver.findElement(By.id("Skills"));
		
		Select scl=new Select(dropdown);
		//index
		scl.selectByIndex(10);
		
		List<WebElement> allOpt=scl.getOptions();
		for(WebElement opt:allOpt) {
			System.out.println(opt.getText());
		}

	}

}

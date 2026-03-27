package webdriver_methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		List <WebElement> allLinks= driver.findElements(By.tagName("a"));
			for(WebElement link:allLinks) {
				System.out.println(link.getText());
			}
			
			for(WebElement i:allLinks) {
				if(i.getText().contains("Store")) {
					i.click();
				break;
			}
		}

	}
}



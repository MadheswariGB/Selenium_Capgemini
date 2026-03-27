package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAxesMAkeMyShow {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//div[@class='makeFlex cardInnerInfo']/following-sibling::div[@class='sliderFoot']/child::div[@class='makeFlex hrtlCenter spaceBetween flexOne']/child::a[text()='Book Now']")).click();
	}
}

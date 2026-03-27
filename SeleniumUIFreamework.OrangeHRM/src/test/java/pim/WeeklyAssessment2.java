package pim;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class WeeklyAssessment2 {
WebDriver driver = null;
	
	@Test(priority=0)
	
	public void launch() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	@Test (priority=1)
	public void login() {
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		//sort
		driver.findElement(By.xpath("//span[@class='select_container']")).click();
		driver.findElement(By.xpath("//option[@value='lohi']")).click();
		//addlowestprice
		driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
	}
		
		@Test(priority=2)
		
    	public void addToCart() {
        //verify addtocart
        driver.findElement(By.cssSelector("[class='shopping_cart_badge']")).click();
    	List<WebElement> productsInCart = driver.findElements(By.className("cart_list"));
    	
        String addToCartVerify ="";
		for(WebElement cartProducts : productsInCart) {
			addToCartVerify = cartProducts.getText();
		}
		if(addToCartVerify.contains("Sauce Labs Onesie")) {
			Reporter.log("The products are added | Status: pass", true);
		}
		else {
			Reporter.log("The products are not added | Status: fail", true);
		}
		//checkout
		driver.findElement(By.xpath("//button[@name='checkout']")).click();
		driver.findElement(By.id("first-name")).sendKeys("Madheswari");
		driver.findElement(By.id("last-name")).sendKeys("GB");
		driver.findElement(By.id("postal-code")).sendKeys("123456");
		driver.findElement(By.id("continue")).click();
		
		//VERIFY
		if(addToCartVerify.contains("Sauce Labs Onesie")) {
			Reporter.log("The products are added | Status: pass", true);
		}
		else {
			Reporter.log("The products are not added | Status: fail", true);
		}
		//finish
        driver.findElement(By.id("finish")).click();
        driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
        //logout
        driver.findElement(By.linkText("Logout")).click();
        driver.quit();
        }
	

}


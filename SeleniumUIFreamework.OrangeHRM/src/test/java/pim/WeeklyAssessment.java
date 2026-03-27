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

public class WeeklyAssessment {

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
		//validate 
		String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        //add to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.cssSelector("[class='shopping_cart_badge']")).click();
	}
        @Test (priority=2)
    	public void addToCart() {
        //verify addtocart
        driver.findElement(By.cssSelector("[class='shopping_cart_badge']")).click();
    	List<WebElement> productsInCart = driver.findElements(By.className("cart_list"));
    	
        String addToCartVerify ="";
		for(WebElement cartProducts : productsInCart) {
			addToCartVerify = cartProducts.getText();
		}
		if(addToCartVerify.contains("Sauce Labs Backpack") && addToCartVerify.contains("Sauce Labs Bike Light")) {
			Reporter.log("The products are added | Status: pass", true);
		}
		else {
			Reporter.log("The products are not added | Status: fail", true);
		}
        }
		
		
		@Test (priority=3)
		
    	public void validatePrice() {
			driver.findElement(By.xpath("//button[@name='checkout']")).click();
			driver.findElement(By.id("first-name")).sendKeys("Madheswari");
			driver.findElement(By.id("last-name")).sendKeys("GB");
			driver.findElement(By.id("postal-code")).sendKeys("123456");
			driver.findElement(By.id("continue")).click();
			//validate price complete order
			WebElement price = driver.findElement(By.className("summary_total_label"));
	        System.out.println("Total Price: " + price.getText());
	        String totalPrice = driver.findElement(By.cssSelector("[class='summary_total_label']")).getText();
			if(totalPrice.equals("Total: $43.18")) {
				System.out.println("Actual amount and expected amount are equal");
			}
			else {
				System.out.println("Actual amount and expected amount are not equal");
			}
	        //finish
            driver.findElement(By.id("finish")).click();
	        driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
	        //logout
	        driver.findElement(By.linkText("Logout")).click();
	        driver.quit();

		}
	}
        
        
        
        
        
        
        

        
	
	





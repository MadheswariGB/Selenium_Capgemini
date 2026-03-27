package com.OrangeHrmSeleniumFrameworkGeneric_utility;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	
		WebDriver driver;
		WebDriverWait wait;

		// Manage
		// Maximize
		public WebDriverUtility(WebDriver driver) {
			// TODO Auto-generated constructor stub
			this.driver=driver;
		}
		public void Maximize() {
			driver.manage().window().maximize();
		}

		// Minimize
		public void configMinimizedBrowser() {
			driver.manage().window().minimize();
		}

		// FullScreen
		public void configFullscreenBrowser() {
			driver.manage().window().fullscreen();
		}

		// Get size
		public Dimension fetchBrowserSize() {
			return driver.manage().window().getSize();
		}

		// Set size
		public void setBrowserSize(int width, int height) {
			driver.manage().window().setSize(new Dimension(width, height));
		}

		// Get Position
		public Point getPositionofBrowser() {
			return driver.manage().window().getPosition();
		}

		// Set Position
		public void setPositionofBrowser(int x, int y) {
			driver.manage().window().setPosition(new Point(x, y));
		}

		// Navigate
		// Navigate To
		public void navigateToApplication(String fullURL) {
			driver.navigate().to(fullURL);
		}

		// Forward
		public void navigateForward() {
			driver.navigate().forward();
		}

		// Backward
		public void navigateBackward() {
			driver.navigate().back();
		}

		// Refresh
		public void refreshCurrentPage() {
			driver.navigate().refresh();
		}

		// Get
		public void enterURL(String url) {
			driver.get(url);
		}

		// Get Title
		public String fetchApplicationTitle() {
			return driver.getTitle();
		}

		// Get Current URL
		public String fetchApplicationURL() {
			return driver.getCurrentUrl();
		}

		// Close
		public void closingBrowserTab() {
			driver.close();
		}

		// Quit
		public void closingBrowserWindow() {
			driver.quit();
		}

		// timeouts
		public void waitForElementsToLoad(long timeInSeconds) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
		}

		// explicit wait
		public void waitTillTheElementIsClickable(WebElement element, long maximumTimeToWait) {
			wait = new WebDriverWait(driver, Duration.ofSeconds(maximumTimeToWait));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}

		public void waitTillTheElementIsVisible(WebElement element, long maximumTimeToWait) {
			wait = new WebDriverWait(driver, Duration.ofSeconds(maximumTimeToWait));
			wait.until(ExpectedConditions.visibilityOf(element));
		}

		// Popups
		public void clickOnAccept() {
			driver.switchTo().alert().accept();
		}

		public void clickOnDismiss() {
			driver.switchTo().alert().dismiss();
		}

		public void typeMsgInJavascriptPopup(String text) {
			driver.switchTo().alert().sendKeys(text);
		}

		public String fetchJavascriptPopupMsg() {
			return driver.switchTo().alert().getText();
		}

		// ChildWindow Switching
		public void childWindowSwitching(String childApplicationUrl) {
			String parentId = driver.getWindowHandle();
			Set<String> childIds = driver.getWindowHandles();
			childIds.remove(parentId);
			for (String child : childIds) {
				driver.switchTo().window(child);
				String childURL = driver.getCurrentUrl();
				if (childURL.contains(childApplicationUrl)) {
					break;
				}
			}
		}
		
		//Frames
		public void switchToFrameByIndex(int indexNo) {
			driver.switchTo().frame(indexNo);
		}
		public void switchToFrameByIdorName(String idOrNameValue) {
			driver.switchTo().frame(idOrNameValue);
		}
		public void switchToFrameByFrameElement(WebElement frameElement) {
			driver.switchTo().frame(frameElement);
		}
		public void switchBackTheControlToPreviousFrame() {
			driver.switchTo().parentFrame();
		}
		public void switchBackTheControlToMainPage() {
			driver.switchTo().defaultContent();
		}
		
	}
package practice;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;


public class BaseClass {
	
		@BeforeSuite
		public void beforeSuite() {
			Reporter.log("--Executing Suite--", true);
		}
		@BeforeTest
		public void beforeTest() {
			Reporter.log("--Executing Suite--", true);
		}
		@BeforeClass
		public void beforeClass() {
			Reporter.log("--Executing Suite--", true);
		}
		@BeforeMethod
		public void beforeMethod() {
			Reporter.log("--Executing Suite--", true);
		}
		@AfterSuite
		public void afterMethod() {
			Reporter.log("--Executing Suite--", true);
		}
		@AfterTest
		public void afterClass() {
			Reporter.log("--Executing Suite--", true);
		}
		@AfterClass
		public void afterTest() {
			Reporter.log("--Executing Suite----", true);
		}
		@AfterMethod
		public void afterSiute() {
			Reporter.log("--Executing Suite--", true);
		}
		
		

	}



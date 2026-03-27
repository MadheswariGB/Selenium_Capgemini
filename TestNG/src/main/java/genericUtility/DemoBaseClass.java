package genericUtility;

import java.lang.reflect.Method;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class DemoBaseClass {
	@BeforeSuite
	
	public void beforeSuite() {
		System.out.println("--Executing beforeSuite");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("--Executing beforeTest--");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("--Executing beforeClass");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("--Executing beforeMethod-");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("--Executing afterMethod");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("--Executing afterClass-");
	}
	@AfterTest
	public void afterTest() {
		System.out.println("--Executing afterTest");
	}
	@AfterSuite
	public void afterSiute(Method m8) {
		System.out.println("--Executing afterTest"+ m8);
	}

}

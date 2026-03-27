package com.OrangeHrmSeleniumFrameworkGeneric_utility;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ListenersImplementation implements ITestListener {
		ExtentReports extent = new ExtentReports();
		ExtentSparkReporter spark =new ExtentSparkReporter("./Reports/test_result.html");
		ExtentTest test;
		WebDriver driver;


		@Override
		public void onTestStart(ITestResult result) {
			test = extent.createTest(result.getMethod().getMethodName()); //capture the name of the test report
		}

		@Override
		public void onTestSuccess(ITestResult result) { //pass the test case
			test.pass("Test Status : Pass");
		}

		@Override
		public void onTestFailure(ITestResult result) { //fail the test case and print the exception
			test.fail("Test Status : Fail");
			test.fail(result.getThrowable());
			ScreenshotUtility sc=new ScreenshotUtility();
			try {
				sc.captureScreenshot(driver, result.getMethod().getMethodName());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		@Override
		public void onTestSkipped(ITestResult result) { //status of skipped tc
			test.skip("Test status : Skip");
			
		}
		

		@Override
		public void onFinish(ITestContext context) {
			extent.flush();
		}

	}
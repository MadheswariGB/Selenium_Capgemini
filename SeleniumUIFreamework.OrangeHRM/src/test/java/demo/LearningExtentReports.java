package demo;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LearningExtentReports {
	@Test
	
	public void practise() {
		//create a new test
		ExtentReports  test=new ExtentReports();
		//create a reporter
		ExtentSparkReporter spark=new ExtentSparkReporter("./Reports/sample_report.html");
		test.attachReporter(spark);
		
		ExtentTest ref=test.createTest("Sample test");
		//logging
		ref.info("---Started test execution----");
		ref.pass("-----the test step has passed----");
		ref.fail("-----the test step has failed--");
		//write the report
		test.flush();
	}

}

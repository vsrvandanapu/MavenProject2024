package extentReports;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class TestExtentReports {

	public ExtentSparkReporter htmlReporter;// create HTML Files
	public ExtentReports extent; // Add config, system, testcases
	public ExtentTest test; // add logs for pass, fail, skip etc
	
	@BeforeTest
	public void setUpReport() {
		htmlReporter = new ExtentSparkReporter("./reports.html");
		htmlReporter.config().setEncoding("utf-8");
		htmlReporter.config().setDocumentTitle("CIS Automation Reports");
		htmlReporter.config().setReportName("Automation Test Results");
		htmlReporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
		extent.setSystemInfo("Automation Tester", "Vasu");
		extent.setSystemInfo("Build No :" , "CIS-1234");
		extent.setSystemInfo("Organization :" , "Computech");
		
	}

	@Test(priority = 2)
	public void loginTest() {
		test = extent.createTest("Login Test");
		test.log(Status.INFO, "Enter the username");
		test.log(Status.INFO, "Enter the Password");
		Assert.fail();
	}
	@Test(priority = 1)
	public void userRegTest() {
		test = extent.createTest("User Reg Test");
		test.log(Status.INFO, "Enter the firstname");
		test.log(Status.INFO, "Enter the lastname");
		test.log(Status.INFO, "clicking on Submit button");
		
	}
	@Test(priority = 3)
	public void isSkip() {
		test = extent.createTest("Skip Test");
		test.log(Status.INFO, "Enter some data");
		throw new SkipException("Skipping the testcase");
	}
	@AfterMethod
	public void updateResult(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			test.fail("Login test failed");
		}else if(result.getStatus() == ITestResult.SUCCESS) {
			test.pass("User Registration Test Passed..");
		}else if(result.getStatus() == ITestResult.SKIP) {
			test.skip("Skipping the testcase..");
		}
	}
	
	@AfterTest
	public void endReport() {
		extent.flush();
	}

}

package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;

public class CustomeListeners2 implements ITestListener{
	@Override
	public void onStart(ITestContext context) {
		// Before <test> tag of xml file
		System.out.println("onStart -> Test tagName : " + context.getName());
		ITestNGMethod [] methods = context.getAllTestMethods();
		System.out.println("These methods will be executed in this test tag : ");
		for(ITestNGMethod method : methods)
		{
			System.out.println(method.getMethodName());
		}
	}
	@Override
	public void onTestStart(ITestResult result) {
		// when testMethod starts
		System.out.println("onTestStart -> Test Name : " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// if testMehtod is successfull or Pass
		System.out.println("onTestSuccess -> TestName : " + result.getName());
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// if testMehtod is fail
		System.out.println("onTestFailure -> TestName : " + result.getName());
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// if testMehtod is skipped
		System.out.println("onTestSkipped -> TestName : " + result.getName());
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	

	@Override
	public void onFinish(ITestContext context) {
		// After <test> tag of xml file
		System.out.println("onFinish -> Test tagName : " + context.getName());
	}

}

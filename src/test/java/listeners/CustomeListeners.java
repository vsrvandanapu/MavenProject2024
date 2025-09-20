package listeners;

import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;

public class CustomeListeners implements IInvokedMethodListener, ITestListener, ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		// when <suite> tag starts
		System.out.println("onStart :   before Suite starts ");

	}

	@Override
	public void onFinish(ISuite suite) {
		// when <suite> tag completes
		System.out.println("onFinish :   after Suite completes ");

	}

	@Override
	public void onStart(ITestContext context) {
		// Before <test> tag of xml file
		System.out.println("onStart -> Test tagName : " + context.getName());
		ITestNGMethod[] methods = context.getAllTestMethods();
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

	@Override
	public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
		System.out.println("Before Invocation : " + testResult.getTestClass().getName()
				 + " --->  " + method.getTestMethod().getMethodName());
	}

	@Override
	public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
		System.out.println("After Invocation : " + testResult.getTestClass().getName()
				 + " --->  " + method.getTestMethod().getMethodName());
	}

}

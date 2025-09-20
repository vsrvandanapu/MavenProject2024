package testClasses;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Listeners2 {
	@BeforeClass
	public void beforeClass() {
		System.out.println("Code in BeforeClass..");
	}

	@Test
	public void testMethod1() {
		System.out.println("Code in testMethod1..");
		Assert.assertTrue(true);
	}

	@Test
	public void testMethod2() {
		System.out.println("Code in testMethod2..");
		Assert.assertTrue(false);
	}

	@AfterClass
	public void afterClass() {
		System.out.println("Code in AfterClass..");
	}

}

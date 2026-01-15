package reportgeneration;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utility.ExtentReportUtility;

public class Listeners implements ITestListener {

	ExtentTest test;
	ExtentReports extent = ExtentReportUtility.createExtentReports();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

	public void onTestStart(ITestResult result) {      // execute before the testcase start execution

	ITestListener.super.onTestStart(result);
	test = extent.createTest(result.getMethod().getMethodName());    //select/ fetch the method name of particular testcases
	extentTest.set(test);

	}

	public void onTestSuccess(ITestResult result) {       // this method invoke automatically after a testcase pass

	ITestListener.super.onTestSuccess(result);
	extentTest.get().log(Status.PASS, "Test Passed");     // test status

	}

	public void onTestFailure(ITestResult result) {    //  this method invoke automatically after a testcase failed

	ITestListener.super.onTestFailure(result);
                                                          // test will fail due to try catch or exception , so errors will show
	extentTest.get().log(Status.FAIL, "Test Failed");
	extentTest.get().fail(result.getThrowable());

	WebDriver driver = null;

	String testMethodName = result.getMethod().getMethodName();        //

	try {

	driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
	.get(result.getInstance());
	} catch (IllegalArgumentException e) {

	e.printStackTrace();                // print stacktrace used-  print error
	} catch (IllegalAccessException e) {

	e.printStackTrace();
	} catch (NoSuchFieldException e) {

	e.printStackTrace();
	} catch (SecurityException e) {

	e.printStackTrace();
	}

	try {
	driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
	.get(result.getInstance());
	} catch (Exception e) {
	}
	}

	public void onTestSkipped(ITestResult result) {     //after skipping a testcase, automatically invoke this method

	ITestListener.super.onTestSkipped(result);
	extentTest.get().log(Status.SKIP, "Test Skipped");
	String testMethodName = result.getMethod().getMethodName();

	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {    //if test case failed before reaching success percentage, this method invoked 

	ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	public void onTestFailedWithTimeout(ITestResult result) {     //will excute if the tests fails due timeout

	ITestListener.super.onTestFailedWithTimeout(result);
	}

	public void onStart(ITestContext context) {         // will execute before start/run the testcase

	ITestListener.super.onStart(context);
	}

	public void onFinish(ITestContext context) {        // this method execute after ran all the test cases

	ITestListener.super.onFinish(context);
	extent.flush();                              // flush method used for - fetched data(details) from all the above methods are using for report generation.
	                                             // so the details are logging in to reports with flush method
	}

	
}

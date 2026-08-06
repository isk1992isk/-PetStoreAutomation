package api.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	// Implement the methods of ITestListener interface here
	
	public ExtentSparkReporter extentSparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext) {
		// Create a new ExtentSparkReporter instance with the desired report file path
		repName = "Test-Report-" + System.currentTimeMillis() + ".html";
		extentSparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + repName);
		extentSparkReporter.config().setReportName("Rest API Automation Results");
		extentSparkReporter.config().setDocumentTitle("Pet Store API Testing");
		extentSparkReporter.config().setTheme(Theme.DARK);
		
		// Create a new ExtentReports instance and attach the reporter
		extent = new ExtentReports();
		extent.attachReporter(extentSparkReporter);
		
		// Set system information for the report
		extent.setSystemInfo("Application", "Pet Store API");
		extent.setSystemInfo("Module", "User Management");
		extent.setSystemInfo("Operating System", System.getProperty("os.name"));	
		extent.setSystemInfo("Host Name", "LocalHost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("User", "Iranna");
		
		// Configure the report appearance
		extentSparkReporter.config().setDocumentTitle("Rest API Automation Report");
		extentSparkReporter.config().setReportName("Pet Store API Testing");
	
	}
	
	public void onTestStart(ITestResult result) {
		// Create a new test in the report for each test method
		test = extent.createTest(result.getName());
	}
	
	public void onTestSuccess(ITestResult result) {
		// Log the test success in the report
		test=extent.createTest(result.getName());
		test.createNode(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, "Test Passed");
		
	}
	public void onTestFailure(ITestResult result) {
		// Log the test failure in the report
		test=extent.createTest(result.getName());
		test.createNode(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, "Test Failed");
		test.log(Status.FAIL, result.getThrowable());
	}
	
	public void onTestSkipped(ITestResult result) {
		// Log the test skip in the report
		test=extent.createTest(result.getName());
		test.createNode(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, "Test Skipped");
		test.log(Status.SKIP, result.getThrowable());
	}
	public void onFinish(ITestContext testContext) {
		// Flush the report to write the results to the file
		extent.flush();
	}
}

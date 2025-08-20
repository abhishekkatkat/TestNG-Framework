package ExtentReport;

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
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportTestCase {

	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;

	@BeforeTest
	public void startReport() {

		htmlReporter = new ExtentSparkReporter("ExtentReporte.html");
		reports = new ExtentReports();
		reports.attachReporter(htmlReporter);

		//Adding Environement Details

		reports.setSystemInfo("System", "TestLaptop");
		reports.setSystemInfo("OS", "Windows 11");
		reports.setSystemInfo("User", "Abhishek");
		reports.setSystemInfo("Browser", "Chrome");

		//Configuration to change look and feel
		htmlReporter.config().setDocumentTitle("Extent Report Demo");
		htmlReporter.config().setReportName("Test Report");
		htmlReporter.config().setTheme(Theme.STANDARD);
		htmlReporter.config().setTimeStampFormat("EEEE, MMMM dd yyyy, hh:mm a '('zzz')' ");


	}
	@Test
	public void LaunchBrowser() {

		test = reports.createTest("launch Browser and open URL");
		Assert.assertTrue(true);

	}
	@Test
	public void VerifyTitle() {

		test = reports.createTest("Verify Title");
		Assert.assertTrue(false);

	}

	@Test
	public void VerifyLogo() {

		test = reports.createTest("Verify Logo");
		Assert.assertTrue(true);

	}
	@Test
	public void VerifyEmail() {

		test = reports.createTest("Verify Email");
		throw new SkipException("Skipping the Test Case");

	}

	@Test
	public void VerifyUserName() {

		test = reports.createTest("Verify Username");
		Assert.assertTrue(true);

	}

	@AfterMethod
	public void getTestResult(ITestResult result) {
		if(result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName()+ "Fail", ExtentColor.RED));

		}
		else if(result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName()+ "Pass", ExtentColor.GREEN));

		}

		else if(result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName()+ "Skip", ExtentColor.ORANGE));
			
		}
	}
		@AfterTest
		public void tearDown() {
			reports.flush();
		
	}
}

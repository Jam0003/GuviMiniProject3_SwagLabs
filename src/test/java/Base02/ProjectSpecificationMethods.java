package Base02;

import org.openqa.selenium.support.PageFactoryFinder;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Utils01.UtilsClass;

public class ProjectSpecificationMethods extends UtilsClass {

	@BeforeSuite
	public void createReport() {

		
		System.out.println("Before Suite Test");
		
		// Set physical path
		ExtentSparkReporter reporter = new ExtentSparkReporter(
				"C:\\Users\\hry98\\eclipse-workspace\\GuviMiniProject1_DemoShop\\src\\test\\resources\\Test Report3\\Demoblaze_TestReport3.html");

		// optional report name
		reporter.config().setReportName("Demoblaze Test Report");
		
		

		// To attach a data to the reporter
		extent = new ExtentReports();
		extent.attachReporter(reporter);

	}

	@BeforeClass

	public void testDetails() {
		test = extent.createTest(testName, testDescription);
		test.assignAuthor(testAuthor);
		test.assignCategory(testCategory);

	}

	@Parameters({ "browser", "url" })

	@BeforeMethod
	public void launchingBrowserandLoadingURL(String browser, String url) {

		browser(url, browser);

	}

	@DataProvider(name = "excelRead")
	public Object[][] excelRead() throws Exception {

		return readExcel(ExcelsheetName);
	}

	@AfterMethod
	public void closeBrowser() {

		browserclose();
	}

	@AfterSuite
	public void closeReport() {
		extent.flush();
	}

}

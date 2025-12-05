package utility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class Report {
	public static ExtentReports extent;
	public static ExtentTest logger;
	@BeforeSuite
	public static void beforeSuite() {
		extent=new ExtentReports("C:\\Users\\Administrator\\Documents\\Selenium assessment\\Assessment2\\Extent Report\\report.html",true);
	}
	@AfterSuite
	public static void afterSuite() {
		extent.flush();
	}
}

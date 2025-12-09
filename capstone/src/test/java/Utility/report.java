package Utility;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class report {
	public static  ExtentReports extent;
	public static ExtentTest logger;
	
  @BeforeSuite
  public void beforeSuite() {
	  extent = new ExtentReports("C:\\Users\\Administrator\\Documents\\selenium demo\\mavenextentreport\\reports\\capstonereport.html",true);
  }

  @AfterSuite
  public void afterSuite() {
	  extent.flush();
  }

}
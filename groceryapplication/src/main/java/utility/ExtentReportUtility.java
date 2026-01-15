package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

   //ExtentSparkReporter and ExtentReports are the predefined classes for report generation
  //ExtentReports class configured in listeners class
public class ExtentReportUtility {

	public static final ExtentReports extentReports = new ExtentReports();            // public static final object creation
	                                                                                 // be shared across the application
	public synchronized static ExtentReports createExtentReports() {                 //ExtentReports is the return type
		                                                                
	ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");  // ./ will take local path of the project
	reporter.config().setReportName("7RMartSupermarketProject");      //setReportName method used for providing report name
	extentReports.attachReporter(reporter);

	extentReports.setSystemInfo("Organization", "Obsqura");
	extentReports.setSystemInfo("Name", "Anusha"); // provides context of the report using setSystemInfo method
	return extentReports;
	}

	
}

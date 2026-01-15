package automationcore;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constants.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utility.ScreenshotUtility;

public class Base {
Properties properties;  //predefined class
FileInputStream fileinputstream; //predefined class properties for url/data reading
	public WebDriver driver;
	@BeforeMethod (alwaysRun=true) //(alwaysRun=true) for grouping
	
	@Parameters ("browsers")
	
		public void initialisebrowser(String browsers) throws IOException
		{
		properties=new Properties();
		fileinputstream=new FileInputStream(Constant.CONFIGFILE);   //path can't pass directly. its inside constsant class
		properties.load(fileinputstream);  // to read file
		if(browsers.equalsIgnoreCase("Chrome")){
			//equalsignorecase for ignoring browser case sensitivity
			
			driver=new ChromeDriver();		
		}
		
		else if (browsers.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		
		else if (browsers.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver();
			driver=new EdgeDriver();
		}
		
		driver.get(properties.getProperty("url"));

		//driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  // implicit wait and it is in Duration of seconds class
		

		}
	@AfterMethod  (alwaysRun=true) // (alwaysRun=true) for grouping , extend these method properties
	public void driverQuit(ITestResult iTestResult) throws IOException {  // itestresult is an interfaece
        // provide the testcase status like failed or passed

if (iTestResult.getStatus() == ITestResult.FAILURE) {   //get status used if the testcase failed (only failed testcase can use screenshot)

ScreenshotUtility screenShot = new ScreenshotUtility();  // obj created
screenShot.getScreenshot(driver, iTestResult.getName());  // method called, passing driver
}
//driver.quit();

}
	
}

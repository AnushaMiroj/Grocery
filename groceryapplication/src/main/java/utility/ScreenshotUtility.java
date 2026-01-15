package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {

	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {   
 // failedtestcases stored
		TakesScreenshot scrShot = (TakesScreenshot) driver; // interface(Takesscreenshot) used to take screenshot //casting  ,(interface)driver
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);   // failed testcaes screenshot stored temporarily in file screenshot

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date()); // current date,time stored in to timestamp

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");// create file in directory // will fecth local path of prject and creating a folder "outoutscreenshot"
		if (!f1.exists()) {

		f1.mkdirs(); // in case the folder creation is'nt worked, here mkdirs method create folder
		}
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp
		+ ".png";
		// String destination = f1.getPath() + "//" + failedTestCase + timeStamp +
		// ".png";

		File finalDestination = new File(destination); // creating final destination
		FileHandler.copy(screenShot, finalDestination); //copying from temporary file to final destination
		}
}

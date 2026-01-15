package utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

	public static int EXPLICITWAIT=5;
	public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		
	}
	 public void waitUntilElementToBeSelected(WebDriver driver, WebElement element) {
		 
		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
		 wait.until(ExpectedConditions.elementToBeSelected(element));
	 }
	 
	 public void waitUntilElementToBeSelectedbylocator(WebDriver driver, By locator) {
		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(EXPLICITWAIT));
		 wait.until(ExpectedConditions.elementToBeSelected(locator));
	 }
	 
	 public void waitUntilElementToBeClickablebylocator(WebDriver driver, By locator) {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
			wait.until(ExpectedConditions.elementToBeClickable(locator));
	 }
	 public void waitUntilElementToBeVisible(WebDriver driver, WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }
	 public void waitUntilElementIsInvisible(WebDriver driver, WebElement element) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
		 wait.until(ExpectedConditions.invisibilityOf(element));
	 }
	 
	 
	 
}

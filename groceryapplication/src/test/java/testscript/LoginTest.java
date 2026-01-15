package testscript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationcore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;

public class LoginTest extends Base {
	HomePage homepage; // ref vari for chaining

	/*
	 * public void ValidateUserLoginWithValidCredentials() { WebElement
	 * Username=driver.findElement(By.name("username")); username.sendKeys("admin");
	 * WebElement Password=driver.findElement(By.name("password"));
	 * username.sendKeys("admin"); WebElement
	 * signin=driver.findElement(By.xpath("//button[text()='Sign In']"));
	 * signin.click(); }
	 */

	//
	@Test(priority = 1, description = "verify whether the user can login with valid credentials", groups = { "smoke" }) // grouping
																														// testcase
																														// 1
																														// and
																														// 2
	public void ValidateUserLoginWithValidCredentials() throws IOException {

		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col
		LoginPage loginpage = new LoginPage(driver).EnterUsernameOnUsernameField(usernamevalue); // connecting through .
		loginpage.EnterPasswordOnUsernameField(passwordvalue);
		homepage = loginpage.EnterSigninButton();
		// assert true
		boolean isdashboarddisplayedvalue = loginpage.isdashboarddisplayed();
		Assert.assertTrue(isdashboarddisplayedvalue, Constant.VALIDCREDENTIALERROR); // 2nd value should be error msg
		// Assert.assertTrue(isdashboarddisplayedvalue, "user is unable to login with
		// valid credentials"); // 2nd value should be error msg

	}

	@Test(priority = 2, description = "Verify whether the user can login with valid username and invalid pasword", retryAnalyzer = retry.Retry.class)
	public void ValidateUserWithInvalidPassword() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(1, 0, "Loginpage"); // 1st row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(1, 1, "Loginpage"); // 1st row 1th col

		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue)
				.EnterSigninButton();

		// assert equals
		String expectedtext = "7rmart supermarket";
		String actualtext = loginpage.isSignInPageTextReturned();
		Assert.assertEquals(actualtext, expectedtext, Constant.INVALIDCREDNTIALERROR);
	}

	@Test(priority = 3, description = "Verify whether the user can login with invalid username and valid pasword")
	public void ValidateUserLoginWithInvalidUserName() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(2, 0, "Loginpage"); // 2st row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(2, 1, "Loginpage"); // 2st row 1th col

		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue)
				.EnterSigninButton();

		// assert equals
		String expectedtext = "Sign in to start your session";
		String actualtext = loginpage.issignInToStartSession();
		Assert.assertEquals(actualtext, expectedtext, Constant.INVALIDCREDNTIALERROR);
	}

	@Test(priority = 4, description = "verify whether the user can login with invalid credentials", groups = {
			"smoke" }, dataProvider = "loginProvider")
	public void ValidateUserLoginWithInvalidCredentials(String usernamevalue, String passwordvalue) throws IOException {
		/*
		 * String usernamevalue= ExcelUtility.getStringData(3, 0, "Loginpage"); // 3rd
		 * row,0 th col,sheet name String passwordvalue=ExcelUtility.getStringData(3, 1,
		 * "Loginpage"); // 3rd row 1th col because we replace excelread with
		 * dtaprovider
		 */
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue)
				.EnterSigninButton();

		// assert equals
		String expectedtext = "Sign In";
		String actualtext = loginpage.isSignInDisplayed();
		Assert.assertEquals(actualtext, expectedtext, Constant.INVALIDCREDNTIALERROR);
	}

	@DataProvider(name = "loginProvider") // data providernmae: login provider
	public Object[][] getDataFromDataProvider() throws IOException { // everything inside the method consider as objects

		return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" }, // return also
																											// an object
				// new Object[] {ExcelUtility.getStringData(3,
				// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
		};
	}

}

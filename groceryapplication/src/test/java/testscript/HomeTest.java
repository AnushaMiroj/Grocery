package testscript;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;

public class HomeTest extends Base {
	HomePage homepage;

	@Test(description = "Verify whether the user can login and logout")
	public void verifyUserIsAbleToSuccessfullyLoggedOut() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue);
		homepage = loginpage.EnterSigninButton();

		// HomePage homepage=new HomePage(driver);

		homepage.clickadminbutton();

		loginpage = homepage.clicklogoutbutton();

		// assert true
		boolean isloginpagedisplayedvalue = homepage.isLoginPageDisplayed();

		Assert.assertTrue(isloginpagedisplayedvalue, Constant.LOGOUTERROR);

	}
}

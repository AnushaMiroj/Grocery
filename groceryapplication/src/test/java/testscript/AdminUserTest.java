package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Base;
import constants.Constant;
import pages.AdminUserPage;
import pages.HomePage;
import pages.LoginPage;
import utility.ExcelUtility;
import utility.RandomDataUtility;

public class AdminUserTest extends Base {

	HomePage homepage;
	AdminUserPage adminuserpage;

	@Test
	public void VerifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col

		RandomDataUtility randomdatautility = new RandomDataUtility();

		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue);
		homepage = loginpage.EnterSigninButton();

		// HomePage homepage=new HomePage(driver);
		adminuserpage = homepage.clickmoreinfo();

		/*
		 * String newusernamevalue=ExcelUtility.getStringData(0, 0, "Adminuserpage"); //
		 * 0th row,0 th col,sheet name String
		 * newpasswordvalue=ExcelUtility.getStringData(0, 1, "Adminuserpage"); // 0th
		 * row, 1st col
		 */
		String newusernamevalue = randomdatautility.getRandomUserName();
		String newpasswordvalue = randomdatautility.getRandomPassword();
		// AdminUserPage adminuserpage = new AdminUserPage(driver);
		adminuserpage.clicknewbutton().enternewadminusername(newusernamevalue)
				.enternewadminuserpassword(newpasswordvalue).selectuserbyindex().clicksavebutton();

		// assertion
		boolean isusercreatedalertdisplayedvalue = adminuserpage.isDisplayedUserCreatedAlert();
		Assert.assertTrue(isusercreatedalertdisplayedvalue, Constant.NEWADMINUSERCREATIONERROR);

	}

	@Test
	public void VerifyWhetherTheUserIsAbleToSearchTheNewlyAddedUser() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue);
		homepage = loginpage.EnterSigninButton();

		// HomePage homepage=new HomePage(driver);
		adminuserpage = homepage.clickmoreinfo();

		String searchusernamevalue = ExcelUtility.getStringData(0, 0, "Adminuserpage"); // 0th row,0 th col,sheet name
		// AdminUserPage adminuserpage = new AdminUserPage(driver);
		adminuserpage.clicksearchbutton().entersearchadminusername(searchusernamevalue).selectbyuserindexforsearch()
				.search();

		// assertions

		boolean isadminuserdisplayedValue = adminuserpage.isAdminuserDisplayed();
		Assert.assertTrue(isadminuserdisplayedValue, Constant.NEWADMINUSERSEARCHERROR);

	}

	@Test
	public void VerifyWhetherTheUserIsAbleToReset() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue)
				.EnterSigninButton();

		// HomePage homepage=new HomePage(driver);
		adminuserpage = homepage.clickmoreinfo();

		// AdminUserPage adminuserpage = new AdminUserPage(driver);
		adminuserpage.clickresetbutton();

		// assertion
		boolean isDisplayedsearchbuttonvalue = adminuserpage.isDisplayedsearchbuttonwhilereset();
		Assert.assertFalse(isDisplayedsearchbuttonvalue, Constant.RESETERROR);

	}

}

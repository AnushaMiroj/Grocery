package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationcore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utility.ExcelUtility;
//import utility.RandomDataUtility;

public class ManageNewsTest extends Base {
	HomePage homepage;
	ManageNewsPage managenewspage;

	@Test(description = "Verify whether the admin can create new news")
	public void VerifywhetherUserCanAddNewNews() throws IOException {

		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col

		// RandomDataUtility randomdatautility =new RandomDataUtility();

		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue);
		homepage = loginpage.EnterSigninButton();

		// HomePage homepage=new HomePage(driver);
		managenewspage = homepage.clicknewsmoreinfo();

		String newsvalue = ExcelUtility.getStringData(0, 0, "Managenewspage"); // 0th row,0 th col,sheet name
		// ManageNewsPage managenewspage=new ManageNewsPage(driver);
		managenewspage.clicknewbutton().enternewNews(newsvalue).clicksavebutton();
		// assertion
		boolean isNewsCreatedAlertdisplayedValue = managenewspage.isDisplayedNewsCreatedAlert();
		Assert.assertTrue(isNewsCreatedAlertdisplayedValue, Constant.NEWSCREATIONERROR);

	}

	@Test(description = "Verify whether the admin can search new news")
	public void VerifyWhetherUserCanSearchNewlyAddedNews() throws IOException {
		String usernamevalue = ExcelUtility.getStringData(0, 0, "Loginpage"); // 0th row,0 th col,sheet name
		String passwordvalue = ExcelUtility.getStringData(0, 1, "Loginpage"); // 0th row, 1st col

		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnterUsernameOnUsernameField(usernamevalue).EnterPasswordOnUsernameField(passwordvalue)
				.EnterSigninButton();

		// HomePage homepage=new HomePage(driver);
		managenewspage = homepage.clicknewsmoreinfo();

		String searchunewsvalue = ExcelUtility.getStringData(0, 0, "Managenewspage"); // 0th row,0 th col,sheet name
		// ManageNewsPage managenewspage=new ManageNewsPage(driver);
		managenewspage.clicksearchbutton().enternewsonplaceholder(searchunewsvalue).clicksearchnews();
		// assertion
		boolean isManagenewsdisplayedValue = managenewspage.isDisplayedmanageNews();
		Assert.assertTrue(isManagenewsdisplayedValue, Constant.NEWSSEARCHERROR);

	}

}

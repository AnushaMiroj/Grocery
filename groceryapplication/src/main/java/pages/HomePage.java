package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public WebDriver driver;
	  
	public HomePage(WebDriver driver)  //parameterised constructor
	{
		this.driver=driver; // (local and static variables are same, so used this concept)
	    PageFactory.initElements(driver, this);  // initElemets method used for element initialising
	        //@findbyannotation
	    
	
	}
	
	@FindBy(xpath=("//a[@class='nav-link' and @data-toggle='dropdown']")) WebElement adminbutton;
	@FindBy(xpath=("//i[@class='ace-icon fa fa-power-off']")) WebElement logoutbutton;
	//@FindBy(xpath=("//a[@data-toggle='dropdown']")) WebElement adminbutton;
	//@FindBy(className="dropdown-item") WebElement logoutbutton;
	
	@FindBy(xpath=("//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']")) WebElement moreinfo;
    @FindBy(xpath=("//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")) WebElement newsmoreinfo;
	
	//assertion
	@FindBy(xpath=("//body[@class='login-page']")) WebElement loginpage;
	
	
	public HomePage clickadminbutton()
	{
		adminbutton.click();
		return this;
	}
	public LoginPage clicklogoutbutton()
	{
		logoutbutton.click();
		return new LoginPage(driver);
		
	}
	
	public AdminUserPage clickmoreinfo()
	{
		moreinfo.click();
		return new AdminUserPage(driver);
	}
	
	public boolean isLoginPageDisplayed()
	{
		return loginpage.isDisplayed();
	}
	
	public ManageNewsPage clicknewsmoreinfo()
	{
		newsmoreinfo.click();
		return new ManageNewsPage(driver);
	}
}

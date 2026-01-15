package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class LoginPage {

	public WebDriver driver;
	WaitUtility waitutility=new WaitUtility();  //global declaration
	
	  
	public LoginPage(WebDriver driver)  //parameterised constructor
	{
		this.driver=driver; // (local and static variables are same, so used this concept)
	    PageFactory.initElements(driver, this);  // initElemets method used for element initialising
	        //@findbyannotation
	    
	
	}
	
	@FindBy(name="username")WebElement Username;
	@FindBy(name="password")WebElement Password;
    @FindBy(xpath="//button[text()='Sign In']")WebElement signin;
	 
    //assertions
    @FindBy(xpath="//p[text()='Dashboard']") WebElement dashboard;
    @FindBy(xpath="//b[text()='7rmart supermarket']") WebElement signinpage;
    @FindBy (xpath="//p[text()='Sign in to start your session']") WebElement signintostartsession;
	@FindBy (xpath="//button[text()='Sign In']")WebElement signIn;
    
    
	public LoginPage EnterUsernameOnUsernameField(String usernamevalue)
	{
		Username.sendKeys(usernamevalue);  // valid username, to store data from excel
	return this;  // remain in the same page
	}
	public LoginPage EnterPasswordOnUsernameField(String passwordvalue)
	{
		Password.sendKeys(passwordvalue); // valid pswd,  from excel sheet
	return this;  // still in the same page
	}
	public HomePage EnterSigninButton()
	{
		waitutility.waitUntilElementToBeClickable(driver, signin);
		signin.click();
		return new HomePage(driver);  // redirecting to new page(homepage)
	}
	
	
	
	//assertion
	public boolean isdashboarddisplayed()
	{
		return dashboard.isDisplayed();
	}
	
	public String isSignInPageTextReturned()
	{
		return signinpage.getText();
	}
	
	public String issignInToStartSession()
	{
		return signintostartsession.getText();
	}
	
	public String isSignInDisplayed()
	{
		return signIn.getText();
	}
}

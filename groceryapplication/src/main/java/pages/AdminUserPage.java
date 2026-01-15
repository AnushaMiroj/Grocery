package pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utility.PageUtility;

public class AdminUserPage {

	public WebDriver driver;
	PageUtility pageutility=new PageUtility();
	  
	public AdminUserPage(WebDriver driver)  //parameterised constructor
	{
		this.driver=driver; // (local and static variables are same, so used this concept)
	    PageFactory.initElements(driver, this);  // initElemets method used for element initialising
	        //@findbyannotation
	    
	
	}
	
	@FindBy(name="username")WebElement Username;
	@FindBy(name="password")WebElement Password;
    @FindBy(xpath="//button[text()='Sign In']")WebElement signin;
    @FindBy(xpath=("//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']")) WebElement moreinfo;
     
    //To add new admin user
    @FindBy(xpath= ("//a[@class='btn btn-rounded btn-danger' and @onclick='click_button(1)']")) WebElement newbutton;
    @FindBy(id="username") WebElement newusername;
    @FindBy(id="password") WebElement newpassword;
    @FindBy(id="user_type")WebElement usertype;
    @FindBy(xpath=("//button[@class='btn btn-block-sm btn-danger' and @name='Create']")) WebElement savebutton;
	 
    // To select admin user
    @FindBy(xpath=("//a[@class='btn btn-rounded btn-primary' and @onclick='click_button(2)']")) WebElement searchbutton;
    @FindBy(id="un")WebElement searchusername;
    @FindBy(id="ut")WebElement searchusertype;
    @FindBy(xpath=("//button[@class='btn btn-block-sm btn-danger' and @name='Search']")) WebElement search;
    
    //To reset page
    @FindBy(xpath=("//a[@class='btn btn-rounded btn-warning']")) WebElement resetbutton;
    
    //assertions
    @FindBy(xpath="//div[contains(@class,'alert-success') and contains(.,'User Created Successfully')]") WebElement usercreatedalert;
    @FindBy(xpath="//h4[text()='Admin Users']") WebElement adminuserforsearchassertion;
    @FindBy(xpath=("//button[@name='Search']")) WebElement searchforresetassertion;
    
    
    public AdminUserPage clicknewbutton()
    {
    	newbutton.click();
    	return this;
    }
    
    public AdminUserPage enternewadminusername(String newusernamevalue)
    {
    newusername.sendKeys(newusernamevalue);	
    return this;
    }
    
	public AdminUserPage enternewadminuserpassword(String newpasswordvalues)
	{
	newpassword.sendKeys(newpasswordvalues);	
	return this;
	}
	
	public AdminUserPage selectuserbyindex()
	{
		pageutility.selectDropDownWithIndex(usertype,1);
		//Select select=new Select(usertype);
		//select.selectByIndex(1);
		return this;
	}
	
	public AdminUserPage clicksavebutton()
	{
		savebutton.click();
		return this;
	} 
	
	// to search admin user
	public AdminUserPage clicksearchbutton()
	{
		searchbutton.click();
		return this;
	}
	
	public AdminUserPage entersearchadminusername(String searchusernamevalue)
	{
	searchusername.sendKeys(searchusernamevalue);	
	return this;
	}
	
	public AdminUserPage selectbyuserindexforsearch()
	{
		pageutility.selectDropDownWithIndex(searchusertype, 1);
		//Select select1=new Select(searchusertype);
		//select1.selectByIndex(1);
		return this;
	}
	
	public AdminUserPage search()
	{
		search.click();
		return this;
	}
	
	//to reset page
	public AdminUserPage clickresetbutton()
	{
		resetbutton.click();
		return this;
	}
	
	
	//assertions
	
  	public boolean isDisplayedUserCreatedAlert()
	{
		return usercreatedalert.isDisplayed();
	}  
  	public boolean isAdminuserDisplayed()
  	{
  		return adminuserforsearchassertion.isDisplayed();
  	}
	
	public boolean isDisplayedsearchbuttonwhilereset()
	{
		return searchforresetassertion.isDisplayed();
	}
}


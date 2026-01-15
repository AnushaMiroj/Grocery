package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {

	public WebDriver driver;
	  
	public ManageNewsPage(WebDriver driver)  //parameterised constructor
	{
		this.driver=driver; // (local and static variables are same, so used this concept)
	    PageFactory.initElements(driver, this);  // initElemets method used for element initialising
	        //@findbyannotation
	    
	
	}
	//To add news
	@FindBy(xpath=("//a[@class='btn btn-rounded btn-danger' and @onclick='click_button(1)']"))WebElement newbutton;
	@FindBy(id="news") WebElement news;
	@FindBy(xpath=("//button[@class='btn btn-danger' and @name='create' ]")) WebElement savebutton;
	
	
	// To search news
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary' and @onclick='click_button(2)']") WebElement searchbutton;
	@FindBy(xpath="//input[@class='form-control' and @placeholder='Title']")WebElement placeholder;
	@FindBy (xpath=("//button[@class='btn btn-danger btn-fix' and @type='submit']"))WebElement searchnews;
	
	//assertions
	@FindBy (xpath="//div[contains(@class,'alert-success') and contains(.,'News Created Successfully')]")WebElement newscreatedalert;
	@FindBy (xpath="//h4[@class='card-title'and text()='Search Manage News']")WebElement managenews;
	
	
	public ManageNewsPage clicknewbutton()
	{
		newbutton.click();
		return this;
	}
	
	public ManageNewsPage enternewNews(String newsvalue)
	{
		news.sendKeys(newsvalue);
		return this;
	}
	
	public ManageNewsPage clicksavebutton()
	{
	    savebutton.click();
	    return this;
	}
	
	// to search news
	public ManageNewsPage clicksearchbutton()
	{
		searchbutton.click();
		return this;
	}
	public ManageNewsPage enternewsonplaceholder(String searchunewsvalue)
	{
		placeholder.sendKeys(searchunewsvalue);
		return this;
	}
	public ManageNewsPage clicksearchnews()
	{
		searchnews.click();
		return this;
	}
	
	//assertion
	
	public boolean isDisplayedNewsCreatedAlert()
	{
		return newscreatedalert.isDisplayed();
	}
	
	public boolean isDisplayedmanageNews()
	{
		return managenews.isDisplayed();
	}
	
	
	
	
	 
}

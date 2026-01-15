package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {

	public void selectDropDownWithValue(WebElement element, String value) {
		Select object=new Select(element);
		object.selectByValue(value);
	}
	public void selectDropDownWithIndex(WebElement element, int index){
		Select object=new Select(element);
		object.selectByIndex(index);
	}
	public void selectDropDownWithVisibleText(WebElement element, String text) {
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	///
	public void enterText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }
	
	public void mouseHover(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
        actions.moveToElement(element).build().perform();
		
	}
	public void Verifyrightclick(WebDriver driver, WebElement element) {
		Actions actions = new Actions(driver);
		actions.contextClick(element).build().perform();
	}
	
	
	
}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage 
{
	
	public String getTitleOfHomepage (WebDriver driver ) 
	{
		
		return driver.getTitle();
		
	
				
	}
	
	
	@FindBy (id = "nav-cart")
	WebElement cartIcon ;
	
	 public boolean checkCartIconVisibility (WebDriver driver)
	 {
		return cartIcon.isDisplayed();
		 
	 }
	 
	 
	
	


}

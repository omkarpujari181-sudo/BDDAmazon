package amazonUI;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import driverManager.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class StepsAmazon 
{
	    
	WebDriver  driver = DriverFactory.initBrowser("chrome");
	
	@Given("user is at landing page")
	public void user_is_at_landing_page() 
	{
      
		driver.get("https://www.amazon.in/");
	
		}
	
	@Then("page title should should contains {string}")
	public void page_title_should_should_contains(String expTitle) 
	{
	
		HomePage hp = new HomePage();
		
		 String actTitle = hp.getTitleOfHomepage(driver);
		 
		 System.out.println(actTitle);
		 
		// Assert.assertTrue(actTitle.contains(expTitle), "Title validation failed");
		 	
	}
	
	
	
	@Then("cart icon should get displayed")
	public void cart_icon_should_get_displayed()
	{
	  
		
	}
	
	
	
	
	
	@When("user clicks on kids deal")
	public void user_clicks_on_kids_deal() 
	{
	  
	}
	
	@Then("user should redirect to kids deal page")
	public void user_should_redirect_to_kids_deal_page()
	{
	    
	}

	  
	}




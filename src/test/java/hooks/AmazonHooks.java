package hooks;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;

public class AmazonHooks 

{

	@After 
	public void tearDown(WebDriver driver)
	{
		driver.close();
	}
	

}

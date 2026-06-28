package driverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory
{
	static WebDriver driver ;
	
	public static WebDriver initBrowser(String browser)
	{
		if (browser.equals("chrome"))
		{
		 driver = new ChromeDriver();
		}
		if (browser.equals("msedge"))
		{
			driver = new EdgeDriver();
		}
		
		return driver;
		
	}
	
	public static WebDriver getDriver()
	{
		return driver;
	}

}

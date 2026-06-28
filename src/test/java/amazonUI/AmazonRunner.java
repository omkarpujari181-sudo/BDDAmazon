package amazonUI;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
     features = {"src\\test\\resources\\AmazonFeatures\\HomePage.feature"},
     glue = {"amazonUI", "myHooks"},
     plugin = {"pretty"}
		
)

public class AmazonRunner extends AbstractTestNGCucumberTests 
{
	
}

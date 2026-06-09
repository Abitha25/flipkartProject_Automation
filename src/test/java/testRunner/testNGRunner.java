package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features="src/test/java/features",
glue={"stepDefinition", "hooks"}, 
plugin= {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},tags="@tc001")
public class testNGRunner extends AbstractTestNGCucumberTests  {
	

}

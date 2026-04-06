package runnner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

//converts normal class into cucumber class
	@RunWith(Cucumber.class)
	@CucumberOptions(
		    features = "src/test/resources/features",
		    glue = {"stepDefinitions","hooks"},
		    plugin = {"pretty", "html:target/cucumber-report.html"},
			monochrome=true)
	
	
	public class TestRunner {
		
}

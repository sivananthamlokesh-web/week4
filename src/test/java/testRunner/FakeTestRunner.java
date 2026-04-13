package testRunner;

import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


	@CucumberOptions(
		    features = "src/test/resources/feature/FakeRestApi_featurefile.feature",
		    glue = "stepDefinition",
		    plugin = {
		        "pretty",
		        "html:target/cucumber-report.html",
		        "json:target/cucumber.json"
		    },
		    monochrome = true
		)
	@Test
	public class FakeTestRunner extends AbstractTestNGCucumberTests {
	}


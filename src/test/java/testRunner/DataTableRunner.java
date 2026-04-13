package testRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Feature/UsingDataTable.feature",
        glue = "StepDefinition",
        plugin = {"pretty", "html:target/report2.html"},
        monochrome = true
)
public class DataTableRunner extends AbstractTestNGCucumberTests {
	
}
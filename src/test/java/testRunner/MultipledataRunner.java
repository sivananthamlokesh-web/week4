package testRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Feature/UsingMultipledata.feature",
        glue = "stepDefinition",
        plugin = {"pretty", "html:target/report2.html"},
        monochrome = true
)
public class MultipledataRunner extends AbstractTestNGCucumberTests {
	
}
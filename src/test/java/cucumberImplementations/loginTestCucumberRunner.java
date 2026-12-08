package cucumberImplementations;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features = "src/test/java/cucumber",
	glue = "cucumberImplementations",
	plugin = {
		"pretty",
		"html:target/cucumber-report.html",
		"json:target/cucumber-report.json"
	}
)
public class loginTestCucumberRunner extends AbstractTestNGCucumberTests {
}

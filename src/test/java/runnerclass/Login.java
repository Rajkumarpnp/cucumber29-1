package runnerclass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features = "src/test/resources/Featurefile/Login.feature",
		dryRun = false,
		glue = "stepdefination",
		snippets = SnippetType.CAMELCASE,
		plugin = {"pretty","html:target/cucumber-reports/cucumber-pretty"},
		monochrome = true
		
		

		)
public class Login extends AbstractTestNGCucumberTests {

}

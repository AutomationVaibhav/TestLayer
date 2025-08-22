package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "features",
        glue = {"org.autoenterprise.plugin.stepDef", "org.autoenterprise.core.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/CucumberTestReport.json"
        },
        tags = "@Login",
        monochrome = true
)
public class TestRunner {
}

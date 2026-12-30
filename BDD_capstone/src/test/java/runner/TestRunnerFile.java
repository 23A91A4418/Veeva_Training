package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"StepDefinitions","hooks"},
        plugin = {"pretty"},
        monochrome = true,
        tags = "@positive"
)
public class TestRunnerFile {
}

package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"atmwithdrawal"},
    plugin = {"pretty", "html:target/cucumber-report.html"},
    monochrome = true
)
public class ATMWithdrawalTestRunner extends AbstractTestNGCucumberTests {
    // No step definitions here, only runner configuration
}

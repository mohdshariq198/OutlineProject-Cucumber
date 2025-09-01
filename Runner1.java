package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\mohd.shariq\\IdeaProjects\\ScenarioOutlineProject\\Feature1\\LoginFunctionality.feature",glue= {"StepDefinations"},
//        plugin = { "pretty", "html:C:\\Geetanjali\\Report\\test.html" },
        monochrome=true)

public class Runner1 {
}


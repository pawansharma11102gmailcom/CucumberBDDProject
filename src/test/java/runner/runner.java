package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/loginFeature/bikewWale_SearchBike.feature",
glue= {"stepDefinition"}, 
//tags="@smoke or @regression",
plugin= {"html:target/cucumber-report/cucumber-report-html.html"})
public class runner extends AbstractTestNGCucumberTests{

}

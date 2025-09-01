package com.example;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.*;
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(
   key = GLUE_PROPERTY_NAME,
   value = "com.example.stepDefinitions"
)
//@ConfigurationParameter(
//		   key = FILTER_TAGS_PROPERTY_NAME,
//		   value = "@DeletePlace"
//		)
@ConfigurationParameter(
		   key = "cucumber.plugin",
		   value = "pretty, html:target/cucumber-reports/cucumber.html, json:target/jsonReports/cucumber.json"
		)

public class RunCucumberTest {
}
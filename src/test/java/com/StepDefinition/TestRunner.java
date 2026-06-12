package com.StepDefinition;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src//test//resources//Features//iPhone17.feature",
                   glue= "com.StepDefinition",
                   plugin = "html:target/Report1.html",
                   dryRun = false,
                   tags = "@iphone17")
public class TestRunner {

}

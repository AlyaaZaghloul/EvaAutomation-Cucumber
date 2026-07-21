package Runners;

import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("Features")
@ConfigurationParameter(
        key = "cucumber.glue",
        value = "Steps"
)
public class TestRunner {
}
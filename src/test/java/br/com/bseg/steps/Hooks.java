package br.com.bseg.steps;

import br.com.bseg.core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void beforeScenario() {
        DriverFactory.getDriver();
    }

    @After
    public void afterScenario() {
        DriverFactory.quitDriver();
    }
}

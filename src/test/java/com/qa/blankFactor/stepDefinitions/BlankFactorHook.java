package com.qa.blankFactor.stepDefinitions;

import io.cucumber.java.Before;
import org.junit.After;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.DriverHelper;

public class BlankFactorHook {
    public WebDriver driver;
    @Before
    public void setup(){
        driver= DriverHelper.getDriver();
        driver.get(ConfigReader.readProperty("qa_url"));
    }

    @After
    public void tearDown(){
        driver.quit();
    }
}

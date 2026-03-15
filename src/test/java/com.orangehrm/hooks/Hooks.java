package com.orangehrm.hooks;

import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.DriverFactory;
import com.orangehrm.utils.ReportPrinter;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;


public class Hooks {

    WebDriver driver;

    @AfterAll
    public static void printReport() {
        ReportPrinter.printReportLink();
    }

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.getProperty("url"));
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}

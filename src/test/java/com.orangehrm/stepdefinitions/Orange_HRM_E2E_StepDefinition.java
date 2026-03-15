package com.orangehrm.stepdefinitions;

import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.DriverFactory;
import com.orangehrm.utils.ScreenshotUtil;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;


public class Orange_HRM_E2E_StepDefinition {

    WebDriver driver;
    LoginPage loginPage;

    @Given("user is on the OrangeHRM login page")
    public void user_is_on_login_page() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
    }

    @When("user enters valid username and password")
    public void user_enters_credentials() {
        loginPage.enterCredentials(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );
    }

    @And("user click on the login button")
    public void user_clicks_login() {
        loginPage.clickLoginButton();

    }

    @Then("user should be logged in successfully")
    public void verify_login_success() throws InterruptedException {
        Assert.assertTrue(loginPage.isDashboardDisplayed(), "Dashboard is not displayed");
        ScreenshotUtil.takeScreenshot(driver, "LoginSuccess");
    }

}

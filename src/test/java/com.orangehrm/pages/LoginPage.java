package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    @FindBy(name = "username")
    private WebElement untbx;

    @FindBy(name = "password")
    private WebElement pwtbx;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardText;

    public LoginPage(WebDriver driver) {

        PageFactory.initElements(driver, this);
    }

    public void enterCredentials(String username, String password) {

        untbx.sendKeys(username);
        pwtbx.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public boolean isDashboardDisplayed() {

        return dashboardText.isDisplayed();
    }


}

package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logoutpage {
    @FindBy(className = "oxd-dropdown-menu")
    private WebElement userdropdown;
    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutlink;
    @FindBy(xpath = "//img[@alt='company-branding']")
    private WebElement logo;

    Logoutpage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickUserDropdown() {
        userdropdown.click();
    }

    public void clickLogoutLink() {
        logoutlink.click();
    }

    public boolean isLogoDisplayed() {

        return logo.isDisplayed();
    }
}

package com.mike.bank.ui.pages;

import com.mike.bank.ui.base.BasePage;
import com.mike.bank.ui.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPagePractice extends BasePage {

    private By usernameInput = By.id("username");

    private By passwordInput = By.id("password");

    private By submitButton = By.cssSelector("button[id=submit]");

    private By textAfterLogin = By.cssSelector("p.has-text-align-center.wp-block-paragraph");

    private By loggedInSuccessfullyText = By.cssSelector("h1.post-title");

    private By logoutButton = By.cssSelector("a.wp-block-button__link[href*='practice-test-login']");


    public LoginPagePractice open(){

        driver.get("https://practicetestautomation.com/practice-test-login");

        return this;
    }

    public LoginPagePractice(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username){

        waitForVisible(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password){

        waitForVisible(passwordInput).sendKeys(password);
    }

    public void clickLogin(){

        waitForClickable(submitButton).click();
    }

    public void login(String username, String password){

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getSuccessMessage(){

        return getText(loggedInSuccessfullyText);

    }
    public boolean loggedOutButtonDisplayed(){

        return waitForVisible(logoutButton).isDisplayed();
    }


}

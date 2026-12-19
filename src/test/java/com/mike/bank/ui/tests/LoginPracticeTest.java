package com.mike.bank.ui.tests;

import com.mike.bank.ui.base.BaseTest;
import com.mike.bank.ui.pages.LoginPagePractice;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginPracticeTest extends BaseTest {

    @Test
    void positiveLoginTest(){

        LoginPagePractice loginPagePractice = new LoginPagePractice(driver).open();

        loginPagePractice.login("student", "Password123");

        String currentUrl = driver.getCurrentUrl();

        assertTrue(currentUrl.contains("/logged-in-successfully/"));

        String expectedText = "Logged In Successfully";

        String actualText = loginPagePractice.getSuccessMessage();

        assertEquals( expectedText, actualText);

        assertTrue(loginPagePractice.loggedOutButtonDisplayed());
    }

    @Test
    void positiveLoginTest2(){

        WebDriver driver = new ChromeDriver();

        try{

            driver.get("https://practicetestautomation.com/practice-test-login");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("username")
            ));

            username.sendKeys("student");

            WebElement password = driver.findElement(By.id("password")
            );

            password.sendKeys("Password123");

            WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[id=submit]")
            ));

            submitButton.click();

            wait.until(ExpectedConditions.urlContains("/logged-in-successfully"));

            assertTrue(driver.getCurrentUrl().contains("/logged-in-successfully"));

            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.post-title")));

            String expectedMessageText = "Logged In Successfully";

            assertEquals(expectedMessageText ,successMessage.getText());

            WebElement logoutButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a.wp-block-button__link[href*='practice-test-login']")));

            assertTrue(logoutButton.isDisplayed(), "Logout button should be displayed");

        }finally{

            driver.quit();
        }
    }
}

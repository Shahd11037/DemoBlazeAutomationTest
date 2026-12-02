package com.demoblaze.tests;

import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.SignUpPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    String validUsername;
    String validPassword = "Test@123";

    @BeforeClass
    public void createValidUser() {
        validUsername = "maryam" + System.currentTimeMillis();
        SignUpPage signUpPage = new SignUpPage(driver);
        signUpPage.signUp(validUsername, validPassword);
        signUpPage.getAlertText();
    }

    @BeforeMethod
    public void openHomePage() {
        driver.manage().deleteAllCookies();
        driver.get("https://www.demoblaze.com/");
        loginPage = new LoginPage(driver);
    }

    //AUTH-06 login with valid credentials
    @Test
    public void testLoginWithValidCredentials() {
        loginPage.login(validUsername, validPassword);
        Assert.assertTrue(loginPage.isWelcomeUserDisplayed());
        Assert.assertTrue(loginPage.getWelcomeText().contains(validUsername));
    }

    //AUTH-07 login with invalid password
    @Test
    public void testLoginWithInvalidPassword() {
        loginPage.login(validUsername, "wrongPassword123");
        Assert.assertEquals(loginPage.getAlertText(), "Wrong password.");
    }

    //AUTH-08 login with unregistered username
    @Test
    public void testLoginWithUnregisteredUsername() {
        loginPage.login("notExistUser" + System.currentTimeMillis(), "Test@123");
        Assert.assertEquals(loginPage.getAlertText(), "User does not exist.");
    }

    //AUTH-09 login with empty credentials
    @Test
    public void testLoginWithEmptyCredentials() {
        loginPage.login("", "");
        Assert.assertEquals(loginPage.getAlertText(), "Please fill out Username and Password.");
    }

    //AUTH-10 logout successfully
    @Test
    public void testLogoutSuccessfully() {
        loginPage.login(validUsername, validPassword);
        Assert.assertTrue(loginPage.isWelcomeUserDisplayed());
        loginPage.clickOnLogout();
        Assert.assertTrue(loginPage.isLoginLinkDisplayed());
    }
}
package com.demoblaze.tests;

import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.SignUpPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    private String validUsername;
    private String validPassword = "Test@123";

    @BeforeClass
    public void createValidUser() {
        driver.manage().deleteAllCookies();
        driver.get("https://www.demoblaze.com/");
        validUsername = "maryam" + System.currentTimeMillis();
        SignUpPage signUpPage = new SignUpPage();
        signUpPage.signUp(validUsername, validPassword);
        signUpPage.acceptSignUpAlert();
    }

    @BeforeMethod
    public void openHomePage() {
        loginPage = new LoginPage();
    }

    //AUTH-06 login with valid credentials
    @Test
    public void testLoginWithValidCredentials() {
        loginPage.login(validUsername, validPassword);
        soft.assertTrue(loginPage.isWelcomeUserDisplayed());
        soft.assertTrue(loginPage.getWelcomeText().contains(validUsername));
    }

    //AUTH-07 login with invalid password
    @Test
    public void testLoginWithInvalidPassword() {
        loginPage.login(validUsername, "wrongPassword123");
        soft.assertEquals(loginPage.getLoginAlertText(), "Wrong password.");
    }

    //AUTH-08 login with unregistered username
    @Test
    public void testLoginWithUnregisteredUsername() {
        loginPage.login("notExistUser" + System.currentTimeMillis(), "Test@123");
        soft.assertEquals(loginPage.getLoginAlertText(), "User does not exist.");
    }

    //AUTH-09 login with empty credentials
    @Test
    public void testLoginWithEmptyCredentials() {
        loginPage.login("", "");
        soft.assertEquals(loginPage.getLoginAlertText(), "Please fill out Username and Password.");
    }

    //AUTH-10 logout successfully
    @Test
    public void testLogoutSuccessfully() {
        loginPage.login(validUsername, validPassword);
        soft.assertTrue(loginPage.isWelcomeUserDisplayed());
        loginPage.clickOnLogout();
        soft.assertTrue(loginPage.isLoginLinkDisplayed());
    }
}
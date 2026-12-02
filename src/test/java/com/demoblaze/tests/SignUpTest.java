package com.demoblaze.tests;

import com.demoblaze.pages.SignUpPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {

    SignUpPage signUpPage;

    @BeforeMethod
    public void openHomePage() {
        driver.get("https://www.demoblaze.com/");
        signUpPage = new SignUpPage(driver);
    }

    //AUTH-01 successful registration
    @Test
    public void testSuccessfulRegistration() {
        String username = "maryam" + System.currentTimeMillis();
        signUpPage.signUp(username, "Test@123");
        Assert.assertEquals(signUpPage.getAlertText(), "Sign up successful.");
    }

    //AUTH-02 register with existing username
    @Test
    public void testRegisterWithExistingUsername() {
        String username = "maryam" + System.currentTimeMillis();
        signUpPage.signUp(username, "Test@123");
        signUpPage.getAlertText();

        driver.navigate().refresh();
        signUpPage.signUp(username, "Test@123");
        Assert.assertEquals(signUpPage.getAlertText(), "This user already exist.");
    }

    //AUTH-03 register with empty username
    @Test
    public void testRegisterWithEmptyUsername() {
        signUpPage.signUp("", "Test@123");
        Assert.assertEquals(signUpPage.getAlertText(), "Please fill out Username and Password.");
    }

    //AUTH-04 register with empty password
    @Test
    public void testRegisterWithEmptyPassword() {
        String username = "maryam" + System.currentTimeMillis();
        signUpPage.signUp(username, "");
        Assert.assertEquals(signUpPage.getAlertText(), "Please fill out Username and Password.");
    }

    //AUTH-05 register with both fields empty
    @Test
    public void testRegisterWithBothFieldsEmpty() {
        signUpPage.signUp("", "");
        Assert.assertEquals(signUpPage.getAlertText(), "Please fill out Username and Password.");
    }
}

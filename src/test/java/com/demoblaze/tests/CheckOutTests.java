package com.demoblaze.tests;


import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.ProductPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.PriorityQueue;

public class CheckOutTests extends BaseTest{

    private CartPage cartPage;
    @BeforeMethod
    public void goingToCheckout(){
        ProductPage productPage = homePage.clickOnPhoneProduct();
        productPage.clickAddToCart();
        cartPage = homePage.clickOnCartNav();
        cartPage.placeOrder();
        //soft.assertTrue(cartPage.isCheckoutPageOpen());
    }

    @Test(priority = 0)
    public void enterValidCheckOutInfo(){
        String name = "John";
        String country = "Egypt";
        String city = "Alaska";
        String creditCard = "123456789123456";
        String month = "5";
        String year = "2000";

        cartPage.checkOut(name, country, city, creditCard, month, year);
        soft.assertTrue(cartPage.isPurchaseSuccessful());

    }
    @Test(priority = 1)
    public void submitEmptyOrderForm(){
        cartPage.clickPurchaseBtn();
        String actualText = cartPage.getUnsuccessfulPurchaseAlertText();
        String expectedText = "Please fill out Name and Creditcard.";
        soft.assertEquals(actualText, expectedText,
                "\n Expected:" + expectedText + "\n Found:" + actualText);
    }

    @Test(priority = 2)
    public void submitPartiallyEmptyOrderForm(){
        String name = "John";
        String country = "Egypt";
        cartPage.enterName(name);
        cartPage.enterCountry(country);
        cartPage.clickPurchaseBtn();
        String actualText = cartPage.getUnsuccessfulPurchaseAlertText();
        String expectedText = "Please fill out Name and Creditcard.";
        soft.assertEquals(actualText, expectedText,
                "\n Expected:" + expectedText + "\n Found:" + actualText);
    }

    @Test(priority = 3)
    public void closingCheckOutModel(){
        cartPage.closeCheckout();
        soft.assertTrue(cartPage.isCheckoutPageClosed(),
                "checkout page is still open");
    }


}

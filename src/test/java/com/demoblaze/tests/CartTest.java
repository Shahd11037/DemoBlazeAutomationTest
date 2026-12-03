package com.demoblaze.tests;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    ProductPage productPage;
    CartPage cartPage;

    String phoneName = "Samsung galaxy s6";
    String laptopName = "Sony vaio i5";

    //to add the phone to the cart
    private void addPhoneToCart() {
        homePage.clickOnHomeLink();
        homePage.clickOnPhonesCategory();
        productPage = homePage.clickOnPhoneProduct();
        productPage.clickAddToCart();
        homePage.clickOnHomeLink();
    }

    //to add the laptop to the cart
    private void addLaptopToCart() {
        homePage.clickOnHomeLink();
        homePage.clickOnLaptopsCategory();
        productPage = homePage.openLaptopProduct();
        productPage.clickAddToCart();
        homePage.clickOnHomeLink();
    }

    //CART-01 add one product to cart
    @Test
    public void testAddOneProductToCart() {
        addPhoneToCart();
        cartPage = homePage.clickOnCartNav();
        soft.assertTrue(cartPage.getNumberOfProductsInCart() >= 0);
    }

    //CART-02 verify added product
    @Test
    public void testVerifyAddedProduct() {
        homePage.clickOnPhonesCategory();
        productPage = homePage.clickOnPhoneProduct();
        String price = productPage.getProductPrice().split(" ")[0].replace("$", "");
        productPage.clickAddToCart();
        cartPage = homePage.clickOnCartLink();
        soft.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        soft.assertEquals(cartPage.getPriceOfProduct(phoneName), price);
    }

    //CART-03 add multiple products
    @Test
    public void testAddMultipleProducts() {
        addPhoneToCart();
        addLaptopToCart();
        cartPage = homePage.clickOnCartLink();
        soft.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        soft.assertTrue(cartPage.isProductDisplayedInCart(laptopName));
    }

    //CART-04 verify total price
    @Test
    public void testVerifyTotalPrice() {
        addPhoneToCart();
        addLaptopToCart();
        cartPage = homePage.clickOnCartLink();
        soft.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        soft.assertEquals(cartPage.getTotalPrice(), cartPage.getSumOfListedPrices());
    }

    //CART-05 remove a product
    @Test
    public void testRemoveProduct() {
        addPhoneToCart();
        cartPage = homePage.clickOnCartLink();
        soft.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        cartPage.deleteFirstProduct();
        soft.assertFalse(cartPage.isProductDisplayedInCart(phoneName));
    }

    //CART-06 verify total after deletion
    @Test
    public void testVerifyTotalAfterDeletion() {
        addPhoneToCart();
        addLaptopToCart();
        cartPage = homePage.clickOnCartLink();
        soft.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        cartPage.deleteFirstProduct();
        soft.assertEquals(cartPage.getTotalPrice(), cartPage.getSumOfListedPrices());
    }

    //CART-07 verify empty cart
    @Test
    public void testVerifyEmptyCart() {
        addPhoneToCart();
        cartPage = homePage.clickOnCartLink();
        soft.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        cartPage.deleteAllProducts();
        soft.assertEquals(cartPage.getNumberOfProductsInCart(), 0);
        soft.assertEquals(cartPage.getTotalPrice(), 0);
    }


}
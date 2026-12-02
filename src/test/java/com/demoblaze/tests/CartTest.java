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

    @BeforeMethod
    public void openHomePage() {
        driver.manage().deleteAllCookies();
        driver.get("https://www.demoblaze.com/");

    }

    //to add the phone to the cart
    private void addPhoneToCart() {
        productPage.clickOnPhonesCategory();
        productPage.openPhoneProduct();
        productPage.clickOnAddToCart();
        productPage.getAlertText();
        cartPage.clickOnHomeLink();
    }

    //to add the laptop to the cart
    private void addLaptopToCart() {
        productPage.clickOnLaptopsCategory();
        productPage.openLaptopProduct();
        productPage.clickOnAddToCart();
        productPage.getAlertText();
        cartPage.clickOnHomeLink();
    }

    //CART-01 add one product to cart
    @Test
    public void testAddOneProductToCart() {
        productPage.clickOnPhonesCategory();
        productPage.openPhoneProduct();
        productPage.clickOnAddToCart();
        Assert.assertEquals(productPage.getAlertText(), "Product added");
    }

    //CART-02 verify added product
    @Test
    public void testVerifyAddedProduct() {
        productPage.clickOnPhonesCategory();
        productPage.openPhoneProduct();
        String price = productPage.getProductPrice().split(" ")[0].replace("$", "");
        productPage.clickOnAddToCart();
        productPage.getAlertText();
        cartPage.clickOnCartLink();
        Assert.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        Assert.assertEquals(cartPage.getPriceOfProduct(phoneName), price);
    }

    //CART-03 add multiple products
    @Test
    public void testAddMultipleProducts() {
        addPhoneToCart();
        addLaptopToCart();
        cartPage.clickOnCartLink();
        Assert.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        Assert.assertTrue(cartPage.isProductDisplayedInCart(laptopName));
    }

    //CART-04 verify total price
    @Test
    public void testVerifyTotalPrice() {
        addPhoneToCart();
        addLaptopToCart();
        cartPage.clickOnCartLink();
        Assert.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getSumOfListedPrices());
    }

    //CART-05 remove a product
    @Test
    public void testRemoveProduct() {
        addPhoneToCart();
        cartPage.clickOnCartLink();
        Assert.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        cartPage.deleteFirstProduct();
        Assert.assertFalse(cartPage.isProductDisplayedInCart(phoneName));
    }

    //CART-06 verify total after deletion
    @Test
    public void testVerifyTotalAfterDeletion() {
        addPhoneToCart();
        addLaptopToCart();
        cartPage.clickOnCartLink();
        Assert.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        cartPage.deleteFirstProduct();
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getSumOfListedPrices());
    }

    //CART-07 verify empty cart
    @Test
    public void testVerifyEmptyCart() {
        addPhoneToCart();
        cartPage.clickOnCartLink();
        Assert.assertTrue(cartPage.isProductDisplayedInCart(phoneName));
        cartPage.deleteAllProducts();
        Assert.assertEquals(cartPage.getNumberOfProductsInCart(), 0);
        Assert.assertEquals(cartPage.getTotalPrice(), 0);
    }


}
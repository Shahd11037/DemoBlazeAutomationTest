package com.demoblaze.pages;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class CartPage extends BasePage{

    //cart locators
    private By placeOrderBtnLocator = By.xpath("//button[normalize-space()='Place Order']");
    //checkout locators
    private By checkOutTitleLocator = By.xpath("//h5[@id='orderModalLabel']");
    private By nameFieldLocator = By.id("name");
    private By countryFieldLocator = By.id("country");
    private By cityFieldLocator = By.id("city");
    private By creditCardFieldLocator = By.id("card");
    private By monthFieldLocator = By.id("month");
    private By yearFieldLocator = By.id("year");
    private By purchaseBtnLocator = By.xpath("//button[normalize-space()='Purchase']");
    private By successfulPurchaseLocator = By.xpath("//div[contains(@class,'sa-placeholder')]");
    private By closeCheckoutBtnLocator = By.xpath("//div[@id='orderModal']//button[@type='button'][normalize-space()='Close']");
    //cart methods
    public void placeOrder(){
        myClick(placeOrderBtnLocator);
    }
    //checkout Methods
    public boolean isCheckoutPageClosed(){
        return isElementInvisible(checkOutTitleLocator);
    }
    public void enterName(String name){
        scrollToElementJS(nameFieldLocator);
        mySendKeys(nameFieldLocator, name);
    }
    public void enterCountry(String country){
        scrollToElementJS(countryFieldLocator);
        mySendKeys(countryFieldLocator, country);
    }
    public void enterCity(String city){
        scrollToElementJS(cityFieldLocator);
        mySendKeys(cityFieldLocator, city);
    }
    public void enterCreditCard(String creditCard){
        scrollToElementJS(creditCardFieldLocator);
        mySendKeys(creditCardFieldLocator, creditCard);
    }
    public void enterMonth(String month){
        scrollToElementJS(monthFieldLocator);
        mySendKeys(monthFieldLocator, month);
    }
    public void enterYear(String year){
        scrollToElementJS(yearFieldLocator);
        mySendKeys(yearFieldLocator, year);
    }
    public void clickPurchaseBtn(){
        scrollToElementJS(purchaseBtnLocator);
        myClick(purchaseBtnLocator);
    }
    public void checkOut(String name, String country, String city, String creditCard, String month, String year){
        enterName(name);
        enterCountry(country);
        enterCity(city);
        enterCreditCard(creditCard);
        enterMonth(month);
        enterYear(year);
        clickPurchaseBtn();
    }
    public boolean isPurchaseSuccessful(){
        return isElementDisplayed(successfulPurchaseLocator);
    }
    public String getUnsuccessfulPurchaseAlertText(){
        return getAlertText();
    }
    public void closeCheckout(){
        scrollToElementJS(closeCheckoutBtnLocator);
        myClick(closeCheckoutBtnLocator);
    }

}

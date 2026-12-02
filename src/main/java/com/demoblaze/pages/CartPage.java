package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class CartPage extends BasePage{

    //cart locators
    private By placeOrderBtnLocator = By.xpath("//button[normalize-space()='Place Order']");


    private By cartRowsLocator = By.xpath("//tbody[@id='tbodyid']/tr");
    private By productNamesLocator = By.xpath("//tbody[@id='tbodyid']/tr/td[2]");
    private By productPricesLocator = By.xpath("//tbody[@id='tbodyid']/tr/td[3]");
    private By deleteLinksLocator = By.xpath("//tbody[@id='tbodyid']//a[text()='Delete']");
    private By totalPriceLocator = By.xpath("//h3[@id='totalp']");

    //---------------------------------------------------------------------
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



    //to help assert the products inside the cart
    public List<WebElement> getCartRows() {
        return driver.findElements(cartRowsLocator);
    }

    public int getNumberOfProductsInCart() {
        return getCartRows().size();
    }

    public boolean isProductDisplayedInCart(String productName) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productNamesLocator));
        } catch (Exception e) {
            return false;
        }
        for (WebElement name : driver.findElements(productNamesLocator)) {
            if (name.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public String getPriceOfProduct(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productNamesLocator));
        List<WebElement> names = driver.findElements(productNamesLocator);
        List<WebElement> prices = driver.findElements(productPricesLocator);
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).getText().equals(productName)) {
                return prices.get(i).getText();
            }
        }
        return "";
    }

    //total price shown in the cart
    public int getTotalPrice() {
        String total = driver.findElement(totalPriceLocator).getText();
        if (total.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(total);
    }

    //sum of all the prices listed in the cart
    public int getSumOfListedPrices() {
        int sum = 0;
        for (WebElement price : driver.findElements(productPricesLocator)) {
            sum += Integer.parseInt(price.getText());
        }
        return sum;
    }

    //deleting the first product in the cart
    public void deleteFirstProduct() {
        int before = getNumberOfProductsInCart();
        myClick(deleteLinksLocator);
        wait.until(ExpectedConditions.numberOfElementsToBe(cartRowsLocator, before - 1));
    }

    //deleting all products
    public void deleteAllProducts() {
        while (getNumberOfProductsInCart() > 0) {
            deleteFirstProduct();
        }
    }
    //------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------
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

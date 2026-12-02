package com.demoblaze.pages;

import org.openqa.selenium.By;


import static utilities.JavaScriptUtility.scrollToElementJS;

public class ProductPage extends BasePage{

    private By productNameLocator = By.xpath("//h2[normalize-space()='Samsung galaxy s6']");
    private By addToCartLocator = By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a");

    private By productNameHeadingLocator = By.xpath("//h2[@class='name']");
    private By productPriceLocator = By.xpath("//h3[@class='price-container']");


    public String getProductName(){
        return getText(productNameLocator);
    }
    public void clickAddToCart(){
        myClick(addToCartLocator);
        acceptAlert();
    }

    public String getProductHeading() {
        return getText(productNameHeadingLocator);
    }

    public String getProductPrice() {
        return getText(productPriceLocator);
    }



}

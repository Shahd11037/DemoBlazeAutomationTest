package com.demoblaze.pages;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtility.scrollToElementJS;

public class ProductPage extends BasePage{

    private By productNameLocator = By.xpath("//h2[normalize-space()='Samsung galaxy s6']");
    private By addToCartLocator = By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a");

    public String getProductName(){
        return getText(productNameLocator);
    }
    public void clickAddToCart(){
        myClick(addToCartLocator);
        acceptAlert();
    }
}

package com.demoPlaze.pages;

import Utilites.UiUtilites;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PG03_AddAnOrderToTheCart {


    //  Locators
    private final By nextBtn = By.xpath("//button[@class ='page-link' and contains (text(), 'Next')]");
    private final By dell2017 = By.xpath("//a[@href='prod.html?idp_=13']");
    private final By addToCartBtn = By.linkText("Add to cart");
    private final By cartBtn = By.id("cartur");
    private final By placeTheOrderBtn = By.xpath("//button[@type='button' and contains(text(), 'Place Order')]");
    private final By deleteBtn = By.xpath("//a[@href= '#' and contains (text(), 'Delete')]");
    private final By nameInputField = By.id("name");
    private final By countryInputField = By.id("country");
    private final By cityInputField = By.id("city");
    private final By creditCardInputField = By.id("card");
    private final By monthInputField = By.id("month");
    private final By yearInputField = By.id("year");
    private final By purchaseBtn = By.xpath("//button[@type = 'button' and contains (text(), 'Purchase')]");
    private final By closeBtn = By.xpath("(//button[@type='button' and contains (text(), 'Close')]) [2]");
    private final By successfulPurchaseMsg = By.xpath("/html/body/div[10]/h2");
    private final By okBtn = By.xpath("//button[@class= 'confirm btn btn-lg btn-primary']");



    //    Driver
private WebDriver driver;
    private WebDriverWait wait;

    //    Constructor
    public PG03_AddAnOrderToTheCart (WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }



//    Methods

    public PG03_AddAnOrderToTheCart clickOnNext () throws InterruptedException {
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(nextBtn)).click();
        return this;
    }

    public PG03_AddAnOrderToTheCart clickOnTheProduct (){
        wait.until(ExpectedConditions.visibilityOfElementLocated(dell2017)).click();
        return this;
    }

    public PG03_AddAnOrderToTheCart addTheProductToTheCart (){
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn)).click();
        return this;
    }
    public PG03_AddAnOrderToTheCart clickOnCartBtn (){
        UiUtilites.clickTheBtn(driver, cartBtn);
        return this;
    }

    public PG03_AddAnOrderToTheCart clickOnPlaceOrder (){
        UiUtilites.clickTheBtn(driver, placeTheOrderBtn);
        return this;
    }
    public PG03_AddAnOrderToTheCart clickOnDelete (){
        wait.until(ExpectedConditions.visibilityOfElementLocated(deleteBtn)).click();
        return this;
    }

    public PG03_AddAnOrderToTheCart enterName (String name){
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInputField)).sendKeys(name);
        return this;
    }
    public PG03_AddAnOrderToTheCart enterCountry (String country){
        UiUtilites.setText(driver, countryInputField, country);
        return this;
    }

    public PG03_AddAnOrderToTheCart enterCity (String city){
        UiUtilites.setText(driver, cityInputField, city);
        return this;
    }

    public PG03_AddAnOrderToTheCart enterCreditCardNumber (String creditCard){
        UiUtilites.setText(driver, creditCardInputField, creditCard);
        return this;
    }
    public PG03_AddAnOrderToTheCart enterMonth (String month){
        UiUtilites.setText(driver, monthInputField, month);
        return this;
    }

    public PG03_AddAnOrderToTheCart enterYear (String year){
        UiUtilites.setText(driver, yearInputField, year);
        return this;
    }

    public PG03_AddAnOrderToTheCart clickOnPurchase (){
        wait.until(ExpectedConditions.visibilityOfElementLocated(purchaseBtn)).click();
        return this;
    }

    public PG03_AddAnOrderToTheCart clickOnClose (){
        UiUtilites.clickTheBtn(driver, closeBtn);
        return this;
    }

    public PG03_AddAnOrderToTheCart clickOnOK (){
        UiUtilites.clickTheBtn(driver, okBtn);
        return this;
    }

    public PG03_AddAnOrderToTheCart acceptAlert (){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert =driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);
        alert.accept();
        return this;
    }
    public  String confirmThePurchaseMsg (){
        wait.until(ExpectedConditions.visibilityOfElementLocated(successfulPurchaseMsg));
        return driver.findElement(successfulPurchaseMsg).getText();
    }

}

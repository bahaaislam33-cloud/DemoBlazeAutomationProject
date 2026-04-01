package com.demoPlaze.pages;

import Utilites.UiUtilites;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PG01_RegisterationPage {

    private String homePageURL = "https://www.demoblaze.com/";

//Locators

private final By signUpBtn = By.id("signin2");
private final By userNameInputField = By.cssSelector("#sign-username");
private final By passwordInputFiled = By.id("sign-password");
private final By registerationBtn = By.xpath("//button[@onclick='register()']");

//drivers
    private WebDriver driver;
    private WebDriverWait wait;

    //Constructor
    public PG01_RegisterationPage (WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //Methods

    public PG01_RegisterationPage navigateToHomePage (){
        driver.get(homePageURL);
        return this;
    }

    public PG01_RegisterationPage ClickTheSignUpBtn (){
        UiUtilites.clickTheBtn(driver, signUpBtn);
        return this;
    }

    public PG01_RegisterationPage setUserName (String userName){
       wait.until(ExpectedConditions.visibilityOfElementLocated(userNameInputField)).sendKeys(userName);

        return this;
    }

    public PG01_RegisterationPage setPassword (String password){
        UiUtilites.setText(driver, passwordInputFiled, password);
        return this;
    }

    public PG01_RegisterationPage clickTheRegisterationBtn (){
        UiUtilites.clickTheBtn(driver, registerationBtn);
        return this;
    }

}

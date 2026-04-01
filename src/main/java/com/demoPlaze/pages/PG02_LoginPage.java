package com.demoPlaze.pages;

import Utilites.UiUtilites;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PG02_LoginPage {

    private String homePageURL = "https://www.demoblaze.com/";

//    Locators
    private final By homePageLoginBtn = By.id("login2");
    private final By userNameInputFiled = By.id("loginusername");
    private final By passwordInputField = By.id("loginpassword");
    private final By btnInLoginPage = By.xpath("//button[@type='button' and contains (text(), 'Log in')]");
    private final By loginWelcomeMsg = By.id("nameofuser");
    private final By logoutBtn = By.id("logout2");
//    Driver
    private WebDriver driver;
    private WebDriverWait wait;

//    Constructor
    public PG02_LoginPage (WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

//    Methods
public PG02_LoginPage enterLoginEmail (String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameInputFiled)).sendKeys(email);
        return this;
}
public PG02_LoginPage clickOnLogoutBtn (){
        UiUtilites.clickTheBtn(driver, logoutBtn);
        return this;
    }

public PG02_LoginPage clickOnHomepageLoginBtn (){
        UiUtilites.clickTheBtn(driver, homePageLoginBtn);
        return this;
}
public PG02_LoginPage enterPassword (String password){
        UiUtilites.setText(driver, passwordInputField, password);
        return this;
}
public PG02_LoginPage clickOnLoginBtn () {
    UiUtilites.clickTheBtn(driver, btnInLoginPage);
    return this;
}

public PG02_LoginPage assertWelcomeMsg () {
        driver.findElement(loginWelcomeMsg).isDisplayed();
        return this;
}

    public String getWelcomMsg() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginWelcomeMsg));
        return driver.findElement(loginWelcomeMsg).getText();
    }
}

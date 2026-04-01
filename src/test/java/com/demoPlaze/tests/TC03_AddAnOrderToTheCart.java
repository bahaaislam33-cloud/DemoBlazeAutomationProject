package com.demoPlaze.tests;

import com.demoPlaze.pages.PG03_AddAnOrderToTheCart;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC03_AddAnOrderToTheCart extends BaseTest{

    private PG03_AddAnOrderToTheCart addAnOrderToTheCartPage;
    String expectedPurchaseMsg = "Thank you for your purchase!";


    @BeforeClass
    public void setAddAnOrderToTheCartPage (){
        addAnOrderToTheCartPage = new PG03_AddAnOrderToTheCart(driver);
    }

    @BeforeMethod
    public void openThePage (){
        driver.get("https://www.demoblaze.com/");
    }

    @Test (priority = 1)
    public void verifyPurchasingAnOrder () throws InterruptedException {
        addAnOrderToTheCartPage
                .clickOnNext()
                .clickOnTheProduct()
                .addTheProductToTheCart()
                .acceptAlert()
                .clickOnCartBtn()
                .clickOnPlaceOrder()
                .enterName("Islam")
                .enterCountry("England")
                .enterCity("London")
                .enterCreditCardNumber("123456789")
                .enterMonth("january")
                .enterYear("2026")
                .clickOnPurchase();
        String acutualMsg = addAnOrderToTheCartPage.confirmThePurchaseMsg();
        Assert.assertEquals(acutualMsg, expectedPurchaseMsg);
        addAnOrderToTheCartPage
                .clickOnOK();
        System.out.println(acutualMsg + "\n" + expectedPurchaseMsg);
    }
    @Test (priority = 2)
    public void verifyPurchasingWithEmptyData () throws InterruptedException {
        addAnOrderToTheCartPage
                .clickOnNext()
                .clickOnTheProduct()
                .addTheProductToTheCart()
                .acceptAlert()
                .clickOnCartBtn()
                .clickOnPlaceOrder()
                .clickOnPurchase()
                .acceptAlert();
        //Invalid purchase
    }

    @Test (priority = 3)
    public void verifyTheDeleteBtn () throws InterruptedException {
        addAnOrderToTheCartPage
                .clickOnNext()
                .clickOnTheProduct()
                .addTheProductToTheCart()
                .acceptAlert()
                .clickOnCartBtn()
                .clickOnDelete();
        //Invalid Purchase
    }

}

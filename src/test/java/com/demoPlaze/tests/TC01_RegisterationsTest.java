package com.demoPlaze.tests;

import com.demoPlaze.pages.PG01_RegisterationPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC01_RegisterationsTest extends BaseTest{

    private PG01_RegisterationPage registerationPage;
    String email = "islam" + System.currentTimeMillis() + "@test.com";

    @BeforeClass
    public void setRegisterationPage (){
        registerationPage = new PG01_RegisterationPage(driver);
    }


    @Test (priority = 1)

    public void verfiyValidRegisteration () throws InterruptedException {
        registerationPage
                .ClickTheSignUpBtn()
                .setUserName(email)
                .setPassword("123456789")
                .clickTheRegisterationBtn();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert =driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);
        alert.accept();
        Assert.assertEquals(alertText, "Sign up successful.");


    }

    @Test (priority = 2)
    public void verifyInvalidRegisteration (){
        registerationPage
                .navigateToHomePage()
                .ClickTheSignUpBtn()
                .setUserName("islambahaa1@gmail.com")
                .setPassword("123456789")
                .clickTheRegisterationBtn();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert =driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);
        alert.accept();
        Assert.assertEquals(alertText, "This user already exist.");

    }


}

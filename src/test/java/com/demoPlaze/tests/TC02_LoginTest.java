package com.demoPlaze.tests;

import com.demoPlaze.pages.PG02_LoginPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC02_LoginTest extends BaseTest {

    String expectedMsg = "Welcome islambahaa22@gmail.com";
    private PG02_LoginPage loginPage;

    @BeforeClass
    public void setLoginPage(){
        loginPage = new PG02_LoginPage(driver);
    }

    @BeforeMethod
    public void openThePage (){
        driver.get("https://www.demoblaze.com/");
    }

    @Test (priority = 1)
    public void verifyValidLoginPage (){
        loginPage
                .clickOnHomepageLoginBtn()
                .enterLoginEmail("islambahaa22@gmail.com")
                .enterPassword("123456789")
                .clickOnLoginBtn();

        String actualMsg = loginPage.getWelcomMsg();
        Assert.assertEquals(actualMsg, expectedMsg);
        System.out.println(expectedMsg);
        System.out.println(actualMsg);

    }

    @Test (priority = 2)

    public void verifyInvalidLogin (){
        loginPage
                .clickOnHomepageLoginBtn()
                .enterLoginEmail("islambahaa77@gmail.com")
                .enterPassword("123456789")
                .clickOnLoginBtn();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert =driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);
        alert.accept();
        Assert.assertEquals(alertText, "User does not exist.");

    }
    @Test (priority = 3)

    public void verifyInvalidLogin2 (){
        loginPage.clickOnHomepageLoginBtn()
                .enterLoginEmail("islambahaa22@gmail.com")
                .enterPassword("1234567891000")
                .clickOnLoginBtn();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert =driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);
        alert.accept();
        Assert.assertEquals(alertText, "Wrong password.");

    }

}

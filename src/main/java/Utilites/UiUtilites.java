package Utilites;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UiUtilites {

    public static WebElement find (WebDriver driver, By locator){
        return driver.findElement(locator);
    }

    public static void clickTheBtn (WebDriver driver, By buttonLocator){
        driver.findElement(buttonLocator).click();
    }

    public static void setText (WebDriver driver, By locator, String text ){
        driver.findElement(locator).sendKeys(text);
    }

    public static String getText (WebDriver driver, By locator){
        return driver.findElement(locator).getText();
    }
    public boolean isDisplayed(WebDriver driver, By locator){
        return driver.findElement(locator).isDisplayed();
    }

}

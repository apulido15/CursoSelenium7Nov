package com.automatizacion.app;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public WebElement find(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator){
        //wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
        find(locator).click();
    }

    public void writeInput(By locator, String value){
        //wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
        find(locator).sendKeys(value);
    }
}

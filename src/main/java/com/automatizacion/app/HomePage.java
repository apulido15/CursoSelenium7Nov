package com.automatizacion.app;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

    private final By item = By.id("item_4_title_link");

    public HomePage(WebDriver driver){
        super(driver);
    }

    public String getTextItem(){
        return find(item).getText();
    }
}

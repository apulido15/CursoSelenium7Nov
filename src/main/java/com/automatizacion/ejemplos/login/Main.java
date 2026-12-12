package com.automatizacion.ejemplos.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //driver.get("https://www.saucedemo.com/");
        driver.navigate().to("https://www.saucedemo.com/");

        WebElement user = driver.findElement(By.id("user-name"));
        user.sendKeys("standard_user");

        WebElement pass = driver.findElement(By.id("password"));
        pass.sendKeys("secret_sauce");

        WebElement btn = driver.findElement(By.id("login-button"));
        btn.click();

        Thread.sleep(5000);

        driver.quit();
    }
}
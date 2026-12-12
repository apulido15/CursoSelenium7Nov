package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploIf {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var primerProducto = driver.findElement(By.className("inventory_item_name")).getText();

            if (primerProducto.equals("Sauce Labs Backpack")) {
                driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
                Logger.getAnonymousLogger().info("Mochila agregada al carrito.");
            }
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            driver.quit();
        }
    }
}
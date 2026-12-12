package com.automatizacion.ejemplos.ejemplos.ciclos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploForEach {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var nombres = driver.findElements(By.className("inventory_item_name"));

            for (WebElement nombre : nombres) {
                Logger.getAnonymousLogger().info("Producto disponible: " + nombre.getText());
            }
        } finally {
            driver.quit();
        }
    }
}
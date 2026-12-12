package com.automatizacion.ejemplos.ejemplos.ciclos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.logging.Logger;

public class EjemploBreak {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var productos = driver.findElements(By.className("inventory_item"));

            for (var item : productos) {
                var nombre = item.findElement(By.className("inventory_item_name")).getText();
                Logger.getAnonymousLogger().info("Revisando: " + nombre);

                if (nombre.equals("Sauce Labs Bike Light")) {
                    item.findElement(By.tagName("button")).click();
                    Logger.getAnonymousLogger().info("Producto encontrado y agregado. Deteniendo búsqueda.");
                    break;
                }
            }
        } finally {
            driver.quit();
        }
    }
}
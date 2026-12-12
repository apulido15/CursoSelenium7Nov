package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploIfElseIf {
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
                double precio = Double.parseDouble(
                        item.findElement(By.className("inventory_item_price")).getText().replace("$", "")
                );

                if (precio < 15.0) {
                    Logger.getAnonymousLogger().info(nombre + " -> Económico ($" + precio + ")");
                } else if (precio <= 30.0) {
                    Logger.getAnonymousLogger().info(nombre + " -> Intermedio ($" + precio + ")");
                } else {
                    Logger.getAnonymousLogger().info(nombre + " -> Caro ($" + precio + ")");
                }
            }
        } finally {
            driver.quit();
        }
    }
}
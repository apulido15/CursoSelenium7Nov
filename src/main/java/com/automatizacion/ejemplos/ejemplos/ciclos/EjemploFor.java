package com.automatizacion.ejemplos.ejemplos.ciclos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploFor {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var productos = driver.findElements(By.className("inventory_item"));

            for (int i = 0; i < productos.size(); i++) {
                var item = productos.get(i);
                var nombre = item.findElement(By.className("inventory_item_name")).getText();
                var precioTexto = item.findElement(By.className("inventory_item_price")).getText();
                double precio = Double.parseDouble(precioTexto.replace("$", ""));

                Logger.getAnonymousLogger().info((i + 1) + ". " + nombre + " - " + precioTexto);

                if (precio < 20.0) {
                    item.findElement(By.tagName("button")).click();
                    Logger.getAnonymousLogger().info("   -> Agregado al carrito.");
                }
            }
        } finally {
            driver.quit();
        }
    }
}
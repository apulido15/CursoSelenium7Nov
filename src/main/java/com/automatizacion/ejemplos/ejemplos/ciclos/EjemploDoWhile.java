package com.automatizacion.ejemplos.ejemplos.ciclos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploDoWhile {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var productos = driver.findElements(By.className("inventory_item"));
            int index = 0;

            if (!productos.isEmpty()) {
                do {
                    var item = productos.get(index);
                    var nombre = item.findElement(By.className("inventory_item_name")).getText();
                    var precio = item.findElement(By.className("inventory_item_price")).getText();

                    Logger.getAnonymousLogger().info((index + 1) + ". " + nombre + " - " + precio);
                    index++;
                } while (index < productos.size());
            }
        } finally {
            driver.quit();
        }
    }
}
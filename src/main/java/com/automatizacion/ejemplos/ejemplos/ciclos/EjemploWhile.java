package com.automatizacion.ejemplos.ejemplos.ciclos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploWhile {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var botonesAgregar = driver.findElements(By.cssSelector("button[id^='add-to-cart']"));
            int i = 0;

            while (i < 3 && i < botonesAgregar.size()) {
                botonesAgregar.get(i).click();
                Logger.getAnonymousLogger().info("Producto #" + (i + 1) + " agregado.");
                i++;
            }

            var totalCarrito = driver.findElement(By.className("shopping_cart_badge")).getText();
            Logger.getAnonymousLogger().info("Total en el carrito: " + totalCarrito);
        } finally {
            driver.quit();
        }
    }
}
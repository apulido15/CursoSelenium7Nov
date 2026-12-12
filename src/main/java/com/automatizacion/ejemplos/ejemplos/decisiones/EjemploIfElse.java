package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploIfElse {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var botonProducto = driver.findElement(By.cssSelector(".inventory_item button"));
            var textoBoton = botonProducto.getText();

            if (textoBoton.equalsIgnoreCase("Add to cart")) {
                botonProducto.click();
                Logger.getAnonymousLogger().info("Producto añadido al carrito.");
            } else {
                Logger.getAnonymousLogger().info("El producto ya estaba en el carrito. Texto actual: " + textoBoton);
            }
        } finally {
            driver.quit();
        }
    }
}
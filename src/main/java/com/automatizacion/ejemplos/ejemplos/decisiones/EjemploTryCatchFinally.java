package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Logger;

public class EjemploTryCatchFinally {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var cantidad = driver.findElement(By.className("shopping_cart_badge")).getText();
            Logger.getAnonymousLogger().info("Productos en el carrito: " + cantidad);
        } catch (NoSuchElementException e) {
            Logger.getAnonymousLogger().info("El carrito está vacío (no se encontró el badge).");
        } finally {
            driver.quit();
            Logger.getAnonymousLogger().info("Navegador cerrado correctamente.");
        }
    }
}
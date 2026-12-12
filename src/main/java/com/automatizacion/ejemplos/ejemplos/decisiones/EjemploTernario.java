package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Logger;

public class EjemploTernario {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //try {
            driver.get("https://www.saucedemo.com/");
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("user-name"))).sendKeys("performance_glitch_user");
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password"))).sendKeys("secret_sauce");driver.findElement(By.id("login-button")).click();

            //var badges = driver.findElements(By.className("shopping_cart_badge"));
            //String estadoCarrito = badges.isEmpty() ? "Carrito vacío" : "Productos en carrito: " + badges.getFirst().getText();

            Logger.getAnonymousLogger().info(driver.findElement(By.className("inventory_item_name")).getText());
        //} finally {
            driver.quit();
        //}
    }
}
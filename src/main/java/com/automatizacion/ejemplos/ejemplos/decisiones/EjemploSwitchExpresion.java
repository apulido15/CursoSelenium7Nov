package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.logging.Logger;

public class EjemploSwitchExpresion {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            String ordenDeseado = "MAYOR_PRECIO";

            String valorSelect = switch (ordenDeseado) {
                case "A_Z" -> "az";
                case "Z_A" -> "za";
                case "MENOR_PRECIO" -> "lohi";
                case "MAYOR_PRECIO" -> "hilo";
                default -> {
                    Logger.getAnonymousLogger().info("Opción no reconocida, usando orden por defecto.");
                    yield "az";
                }
            };

            var filtro = new Select(driver.findElement(By.className("product_sort_container")));
            filtro.selectByValue(valorSelect);

            Logger.getAnonymousLogger().info("Orden aplicado: " + filtro.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
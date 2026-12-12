package com.automatizacion.ejemplos.ejemplos.decisiones;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.logging.Logger;

public class EjemploSwitch {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            var filtroSelect = new Select(driver.findElement(By.className("product_sort_container")));
            String criterio = "PRECIO_MENOR";

            switch (criterio) {
                case "NOMBRE_AZ" -> filtroSelect.selectByValue("az");
                case "NOMBRE_ZA" -> filtroSelect.selectByValue("za");
                case "PRECIO_MENOR" -> filtroSelect.selectByValue("lohi");
                case "PRECIO_MAYOR" -> filtroSelect.selectByValue("hilo");
                default -> Logger.getAnonymousLogger().info("Criterio de ordenamiento no válido.");
            }

            var clasicacion = "Aprobado";

            switch (criterio){
                case "NOMBRE_AZ":
                    clasicacion = "denegado";
                    break;
                case "NOMBRE_ZA":
                    clasicacion = "en proceso";
                    break;
                case "PRECIO_MENOR":
                    clasicacion = "denegado";
                    break;
                case "PRECIO_MAYOR":
                    clasicacion = "denegado";
                    break;
                default:
                    clasicacion = "To Do";
                break;
            }

            Logger.getAnonymousLogger().info("Filtro aplicado: " + filtroSelect.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
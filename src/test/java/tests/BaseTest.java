package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.util.logging.Logger;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup(){
        Logger.getAnonymousLogger().info("Navegando a Saucelabs");
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        Logger.getAnonymousLogger().info("Ingresó a Saucelabs Demo");
    }

    @AfterMethod
    public void tearDown(){
        if (driver != null)
            driver.quit();
    }
}

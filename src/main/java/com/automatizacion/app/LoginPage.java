package com.automatizacion.app;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    private final By inputUsername = By.id("user-name");
    private final By inputPassword = By.id("password");
    private final By buttonLogin = By.id("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username){
        writeInput(inputUsername, username);
    }

    public void enterPassword(String password){
        writeInput(inputPassword, password);
    }

    public void clickButtonLogin(){
        click(buttonLogin);
    }

    public void loggin(String user, String pass){
        writeInput(inputUsername, user);
        writeInput(inputPassword, pass);
        click(buttonLogin);
    }
}

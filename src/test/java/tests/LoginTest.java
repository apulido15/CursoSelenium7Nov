package tests;

import com.automatizacion.app.HomePage;
import com.automatizacion.app.LoginPage;
import org.testng.annotations.Test;
import java.util.logging.Logger;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class LoginTest extends BaseTest {

    @Test
    public void liginExitoso(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickButtonLogin();

        HomePage homePage = new HomePage(driver);

        assertThat("Login exitoso", homePage.getTextItem(), equalTo("Sauce Labs Back"));

        Logger.getAnonymousLogger().info("Login Exitoso mensaje final");
    }

    @Test
    public void liginExitoso2(){
        Logger.getAnonymousLogger().info("");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickButtonLogin();
    }

    @Test
    public void liginExitoso3(){
        Logger.getAnonymousLogger().info("");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickButtonLogin();
    }
}

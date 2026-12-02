package zd.inventario.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import zd.inventario.tests.base.BasePage;

public class LoginPage extends BasePage {
    private final By inputUsername = By.id("input-username");
    private final By inputPassword = By.id("input-password");
    private final By btnLogin = By.id("btn-login");
    private final By loginError = By.id("login-error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void iniciarSesion(String user, String pass) {
        type(inputUsername, user);
        type(inputPassword, pass);
        click(btnLogin);
    }

    public boolean muestraErrorLogin() {
        return isDisplayed(loginError);
    }

    public boolean estaEnLogin() {
        return isDisplayed(btnLogin);
    }
}
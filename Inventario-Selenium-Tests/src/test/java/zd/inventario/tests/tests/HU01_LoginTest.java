package zd.inventario.tests.tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import zd.inventario.tests.base.BaseTest;
import zd.inventario.tests.pages.LoginPage;
import zd.inventario.tests.pages.ProductosPage;

import static org.junit.jupiter.api.Assertions.*;

public class HU01_LoginTest extends BaseTest {

    @Test
    @DisplayName("HU01 - Prueba Correcta: Login exitoso con credenciales válidas")
    void loginExitoso() {
        driver.get(BASE_URL + "/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.iniciarSesion("admin", "admin123");

        ProductosPage productosPage = new ProductosPage(driver);
        boolean cargado = productosPage.tablaEsVisible();
        capturarEvidencia("Login exitoso y redirección a /productos", cargado);
        assertTrue(cargado);
    }

    @Test
    @DisplayName("HU01 - Prueba Negativa: Login rechazado con contraseña incorrecta")
    void loginCredencialesInvalidas() {
        driver.get(BASE_URL + "/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.iniciarSesion("admin", "claveIncorrecta");

        boolean errorVisible = loginPage.muestraErrorLogin();
        capturarEvidencia("Alerta de error visible ante credenciales inválidas", errorVisible);
        assertTrue(errorVisible);
    }

    @Test
    @DisplayName("HU01 - Prueba Negativa: Acceso directo a /productos sin sesión")
    void accesoProtegidoSinSesion() {
        driver.get(BASE_URL + "/productos");
        LoginPage loginPage = new LoginPage(driver);

        boolean redirigido = loginPage.estaEnLogin();
        capturarEvidencia("AuthGuard redirige a /login sin token activo", redirigido);
        assertTrue(redirigido);
    }
}
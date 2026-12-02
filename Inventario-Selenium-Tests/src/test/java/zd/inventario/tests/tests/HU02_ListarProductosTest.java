package zd.inventario.tests.tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import zd.inventario.tests.base.BaseTest;
import zd.inventario.tests.pages.LoginPage;
import zd.inventario.tests.pages.ProductosPage;

import static org.junit.jupiter.api.Assertions.*;

public class HU02_ListarProductosTest extends BaseTest {

    @Test
    @DisplayName("HU02 - Prueba Correcta:  Visualización de tabla de inventario")
    void listarProductosAutenticado() {
        driver.get(BASE_URL + "/login");
        new LoginPage(driver).iniciarSesion("admin", "admin123");

        ProductosPage productosPage = new ProductosPage(driver);
        boolean visible = productosPage.tablaEsVisible();
        capturarEvidencia("Tabla #tabla-productos renderizada correctamente", visible);
        assertTrue(visible);
    }

    @Test
    @DisplayName("HU02 - Prueba Negativa: Token inválido en sessionStorage expulsa a /login")
    void tokenInvalidoRedirigeLogin() {
        driver.get(BASE_URL + "/login");
        new LoginPage(driver).iniciarSesion("admin", "admin123");
        new ProductosPage(driver).tablaEsVisible();

        ((JavascriptExecutor) driver).executeScript(
                "sessionStorage.setItem('auth_token', 'dG9rZW5JbnZhbGlkbzoxMjM=');"
        );
        driver.navigate().refresh();

        boolean enLogin = new LoginPage(driver).estaEnLogin();
        capturarEvidencia("Interceptor captura 401 y redirige a /login", enLogin);
        assertTrue(enLogin);
    }
}
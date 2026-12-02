package zd.inventario.tests.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import zd.inventario.tests.base.BaseTest;
import zd.inventario.tests.pages.LoginPage;
import zd.inventario.tests.pages.ProductoFormPage;
import zd.inventario.tests.pages.ProductosPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class HU05_EliminarYLogoutTest extends BaseTest {

    @Test
    @DisplayName("HU05 - Prueba Correcta: Eliminar producto del inventario")
    void eliminarProductoExitoso() {
        driver.get(BASE_URL + "/login");
        new LoginPage(driver).iniciarSesion("admin", "admin123");

        ProductosPage productosPage = new ProductosPage(driver);
        productosPage.irAAgregarProducto();
        String nombreEliminar = "Producto Temporal " + System.currentTimeMillis();
        ProductoFormPage form = new ProductoFormPage(driver);
        form.llenarFormulario(nombreEliminar, "Para eliminar", "10.00", "1");
        form.guardar();

        int id = productosPage.obtenerUltimoIdProducto();
        productosPage.eliminarProductoPorId(id);
        boolean eliminado = !productosPage.existeProductoEnTabla(nombreEliminar);
        capturarEvidencia("Producto eliminado correctamente de la tabla", eliminado);
        assertTrue(eliminado);
    }

    @Test
    @DisplayName("HU05 - Prueba Negativa: Acceso denegado a rutas protegidas tras expirar sesión")
    void accesoDenegadoSinSesionActiva() {
        driver.get(BASE_URL + "/login");
        new LoginPage(driver).iniciarSesion("admin", "admin123");

        ProductosPage productosPage = new ProductosPage(driver);
        productosPage.tablaEsVisible();
        productosPage.limpiarSesionYRecargar();

        boolean enLogin = new LoginPage(driver).estaEnLogin();
        capturarEvidencia("Sistema redirige a /login al no existir token en sessionStorage", enLogin);
        assertTrue(enLogin);
    }
}
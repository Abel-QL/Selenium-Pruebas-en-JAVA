package zd.inventario.tests.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import zd.inventario.tests.base.BaseTest;
import zd.inventario.tests.pages.LoginPage;
import zd.inventario.tests.pages.ProductoFormPage;
import zd.inventario.tests.pages.ProductosPage;

import static org.junit.jupiter.api.Assertions.*;

public class HU04_EditarProductoTest extends BaseTest {

    @BeforeEach
    void autenticarYCrearBase() {
        driver.get(BASE_URL + "/login");
        new LoginPage(driver).iniciarSesion("admin", "admin123");

        ProductosPage productosPage = new ProductosPage(driver);
        productosPage.irAAgregarProducto();
        ProductoFormPage form = new ProductoFormPage(driver);
        form.llenarFormulario("Producto Base Editar", "Descripción inicial", "50.00", "5");
        form.guardar();
    }

    @Test
    @DisplayName("HU04 - Prueba Correcta: Editar producto existente y reflejar cambios")
    void editarProductoExitoso() {
        ProductosPage productosPage = new ProductosPage(driver);
        int id = productosPage.obtenerUltimoIdProducto();
        productosPage.editarProductoPorId(id);
        ProductoFormPage form = new ProductoFormPage(driver);
        form.esperarDatosCargados();

        String nombreEditado = "Producto Editado " + System.currentTimeMillis();
        form.llenarFormulario(nombreEditado, "Descripción actualizada", "250.00", "15");
        form.guardar();

        org.openqa.selenium.support.ui.WebDriverWait wait =
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(6));
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/productos"));
        productosPage.tablaEsVisible();

        boolean actualizado;
        try {
            actualizado = wait.until(d -> productosPage.existeProductoEnTabla(nombreEditado));
        } catch (Exception e) {
            actualizado = false;
        }

        capturarEvidencia("Producto editado reflejado en la tabla", actualizado);
        assertTrue(actualizado);
    }

    @Test
    @DisplayName("HU04 - Prueba Negativa: Rechazar edición con stock negativo y precio cero")
    void editarProductoValoresInvalidos() {
        ProductosPage productosPage = new ProductosPage(driver);
        int id = productosPage.obtenerUltimoIdProducto();
        productosPage.editarProductoPorId(id);

        ProductoFormPage form = new ProductoFormPage(driver);
        form.llenarFormulario("Producto Inválido", "Descripción", "0", "-5");

        if (form.botonGuardarHabilitado()) {
            form.guardar();
        }

        boolean permaneceEnEdicion = driver.getCurrentUrl().contains("/edit-productos/");
        capturarEvidencia("Edición bloqueada ante precio 0 y stock negativo", permaneceEnEdicion);
        assertTrue(permaneceEnEdicion);
    }


}
package zd.inventario.tests.tests;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import zd.inventario.tests.base.BaseTest;
import zd.inventario.tests.pages.LoginPage;
import zd.inventario.tests.pages.ProductoFormPage;
import zd.inventario.tests.pages.ProductosPage;

import static org.junit.jupiter.api.Assertions.*;

public class HU03_CrearProductoTest extends BaseTest {

    @BeforeEach
    void autenticar() {
        driver.get(BASE_URL + "/login");
        new LoginPage(driver).iniciarSesion("admin", "admin123");
    }

    @Test
    @DisplayName("HU03 - Prueba Correcta:  Crear producto con datos válidos")
    void crearProductoValido() {
        ProductosPage productosPage = new ProductosPage(driver);
        productosPage.irAAgregarProducto();

        String nombre = "Monitor Dell 24 " + System.currentTimeMillis();
        ProductoFormPage form = new ProductoFormPage(driver);
        form.llenarFormulario(nombre, "Monitor IPS Full HD", "185.50", "10");
        capturarEvidencia("Formulario completado con datos válidos", true);
        form.guardar();

        boolean creado = productosPage.existeProductoEnTabla(nombre);
        capturarEvidencia("Producto visible en tabla tras creación", creado);
        assertTrue(creado);
    }

    @Test
    @DisplayName("HU03 - Prueba de Límites: Valores frontera válidos (50/70 chars, precio 0.01, stock 0)")
    void crearProductoEnLimitesValidos() {
        ProductosPage productosPage = new ProductosPage(driver);
        productosPage.irAAgregarProducto();

        String nombre50 = "A".repeat(50);
        String desc70 = "B".repeat(70);
        ProductoFormPage form = new ProductoFormPage(driver);
        form.llenarFormulario(nombre50, desc70, "0.01", "0");
        form.guardar();

        boolean creado = productosPage.existeProductoEnTabla(nombre50);
        capturarEvidencia("Producto aceptado en valores límite exactos", creado);
        assertTrue(creado);
    }

    @Test
    @DisplayName("HU03 - Prueba Negativa y Límites Inválidos: Precio 0, stock negativo y campos vacíos")
    void crearProductoInvalido() {
        new ProductosPage(driver).irAAgregarProducto();

        ProductoFormPage form = new ProductoFormPage(driver);
        form.llenarFormulario("", "", "0.00", "-1");
        form.guardar();

        boolean bloqueado = form.hayErrorNombre() || form.hayErrorPrecio() || form.hayErrorStock()
                                    || driver.getCurrentUrl().contains("/add-productos");
        capturarEvidencia("Validación rechaza campos vacíos y límites inferiores (0.00 / -1)", bloqueado);
        assertTrue(bloqueado);
    }
}
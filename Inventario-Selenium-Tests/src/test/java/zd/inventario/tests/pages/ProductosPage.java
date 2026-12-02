package zd.inventario.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import zd.inventario.tests.base.BasePage;

import java.util.List;

public class ProductosPage extends BasePage {
    private final By tablaProductos = By.id("tabla-productos");
    private final By btnLogout = By.xpath("//*[@id='btn-logout' or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'cerrar') or contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'salir')]");
    private final By linkAgregar = By.cssSelector("a[routerLink='add-productos']");

    public ProductosPage(WebDriver driver) {
        super(driver);
    }

    public boolean tablaEsVisible() {
        return isDisplayed(tablaProductos);
    }

    public void irAAgregarProducto() {
        click(linkAgregar);
    }

    public void editarProductoPorId(int id) {
        click(By.id("btn-editar-" + id));
    }

    public void eliminarProductoPorId(int id) {
        By fila = By.id("fila-producto-" + id);
        click(By.id("btn-eliminar-" + id));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(fila));
    }

    public int obtenerUltimoIdProducto() {
        waitVisible(tablaProductos);
        List<WebElement> filas = driver.findElements(By.cssSelector("#tabla-productos tbody tr"));
        WebElement ultimaFila = filas.get(filas.size() - 1);
        String rowId = ultimaFila.getAttribute("id");
        return Integer.parseInt(rowId.replace("fila-producto-", ""));
    }

    public boolean existeProductoEnTabla(String nombre) {
        waitVisible(tablaProductos);
        return driver.findElement(tablaProductos).getText().contains(nombre);
    }
    public void limpiarSesionYRecargar() {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("sessionStorage.clear();");
        driver.navigate().refresh();
    }
}
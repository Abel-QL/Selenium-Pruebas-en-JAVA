package zd.inventario.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import zd.inventario.tests.base.BasePage;

public class ProductoFormPage extends BasePage {

    private final By nameInput = By.id("name");
    private final By descripcionInput = By.id("descripcion");
    private final By priceInput = By.id("price");
    private final By stockInput = By.id("stock");
    private final By btnGuardar = By.cssSelector("button[type='submit']");

    private final By errorNombre = By.xpath("//*[@id='name']/following-sibling::div[contains(@class,'invalid-feedback')]");
    private final By errorPrecio = By.xpath("//*[@id='price']/following-sibling::div[contains(@class,'invalid-feedback')]");
    private final By errorStock = By.xpath("//*[@id='stock']/following-sibling::div[contains(@class,'invalid-feedback')]");

    public ProductoFormPage(WebDriver driver) {
        super(driver);
    }

    public void esperarDatosCargados() {
        wait.until(d -> {
            try {
                String valor = d.findElement(nameInput).getAttribute("value");
                return valor != null && !valor.trim().isEmpty();
            } catch (NoSuchElementException e) {
                return false;
            }
        });
    }

    public void llenarFormulario(String nombre, String descripcion, String precio, String stock) {
        type(nameInput, nombre);
        type(descripcionInput, descripcion);
        type(priceInput, precio);
        type(stockInput, stock);
    }

    public void guardar() {
        click(btnGuardar);
    }

    public boolean botonGuardarHabilitado() {
        return isEnabled(btnGuardar);
    }

    public boolean hayErrorNombre() {
        return isDisplayed(errorNombre);
    }

    public boolean hayErrorPrecio() {
        return isDisplayed(errorPrecio);
    }

    public boolean hayErrorStock() {
        return isDisplayed(errorStock);
    }
}
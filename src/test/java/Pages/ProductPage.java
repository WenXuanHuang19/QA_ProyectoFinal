package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By nombreProducto   = By.cssSelector("[data-test='product-name']");
    private By precioProducto   = By.cssSelector("[data-test='unit-price']");
    private By campoCantidad    = By.cssSelector("[data-test='quantity']");
    private By botonAumentar     = By.cssSelector("[data-test='increase-quantity']");
    private By botonAgregarCarrito = By.cssSelector("[data-test='add-to-cart']");
    private By mensajeExito     = By.cssSelector(".toast-message, [role='alert']");
    private By cantidadCarrito  = By.cssSelector("[data-test='cart-quantity']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    // Verificar que el detalle del producto es visible
    public boolean detalleVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nombreProducto)).isDisplayed();
    }

    // Obtener nombre del producto
    public String obtenerNombre() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nombreProducto)).getText();
    }

    // Obtener precio del producto
    public String obtenerPrecio() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(precioProducto)).getText();
    }

    // Aumentar la cantidad
    public void aumentarCantidad() {
        wait.until(ExpectedConditions.elementToBeClickable(botonAumentar)).click();
        System.out.println("Se aumento la cantidad");
    }

    // Agregar al carrito
    public void agregarAlCarrito() {
        wait.until(ExpectedConditions.elementToBeClickable(botonAgregarCarrito)).click();
        System.out.println("Se agrego el producto al carrito");
    }

    // Verificar que el carrito tiene la cantidad esperada
    public boolean carritoTiene(String cantidad) {
        WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(cantidadCarrito));
        String valor = badge.getText();
        System.out.println("Cantidad en el carrito: " + valor);
        return valor.equals(cantidad);
    }
}
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By iconoCarrito  = By.cssSelector("[data-test='nav-cart']");
    private By filaProducto  = By.cssSelector("tbody tr");
    private By botonEliminar = By.cssSelector(".btn.btn-danger");
    private By botonProceder = By.cssSelector("[data-test='proceed-1']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    public void abrirCarrito() {
        wait.until(ExpectedConditions.elementToBeClickable(iconoCarrito)).click();
        System.out.println("Se abrio el carrito");
    }

    public boolean carritoVisible() {
        wait.until(ExpectedConditions.urlContains("/checkout"));
        System.out.println("URL del carrito verificada: " + driver.getCurrentUrl());
        return driver.getCurrentUrl().contains("/checkout");
    }

    public int contarItems() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(filaProducto));
            List<WebElement> filas = driver.findElements(filaProducto);
            System.out.println("Items en el carrito: " + filas.size());
            return filas.size();
        } catch (Exception e) {
            System.out.println("No se encontraron items en el carrito");
            return 0;
        }
    }

    public void eliminarPrimerProducto() {
        wait.until(ExpectedConditions.elementToBeClickable(botonEliminar)).click();
        System.out.println("Se elimino un producto del carrito");
    }

    public void clickProceder() {
        wait.until(ExpectedConditions.elementToBeClickable(botonProceder)).click();
        System.out.println("Se hizo click en proceder");
    }
}
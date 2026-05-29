package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By campoBusqueda    = By.cssSelector("[data-test='search-query']");
    private By botonBuscar      = By.cssSelector("[data-test='search-submit']");
    private By botonReset       = By.cssSelector("[data-test='search-reset']");
    private By tarjetasProducto = By.cssSelector("[data-test^='product-']");
    private By nombreProducto   = By.cssSelector("[data-test='product-name']");
    private By ordenarPor       = By.cssSelector("[data-test='sort']");
    private By sinResultados    = By.xpath("//*[contains(text(),'No results') or contains(text(),'There are no products')]");
    private By navSignIn        = By.cssSelector("[data-test='nav-sign-in']");
    private By navContacto      = By.cssSelector("[data-test='nav-contact']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    public boolean catalogoVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tarjetasProducto)).isDisplayed();
    }

    public void escribirBusqueda(String texto) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoBusqueda));
        campo.clear();
        campo.sendKeys(texto);
        System.out.println("Se escribio en la busqueda: " + texto);
    }

    public void clickBuscar() {
        wait.until(ExpectedConditions.elementToBeClickable(botonBuscar)).click();
        System.out.println("Se hizo click en buscar");
    }

    public void buscarProducto(String texto) {
        escribirBusqueda(texto);
        clickBuscar();
    }

    public void clickReset() {
        wait.until(ExpectedConditions.elementToBeClickable(botonReset)).click();
        System.out.println("Se reinicio la busqueda");
    }

    public int contarProductos() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(tarjetasProducto));
        } catch (Exception e) {
            return 0;
        }
        List<WebElement> productos = driver.findElements(tarjetasProducto);
        System.out.println("Productos encontrados: " + productos.size());
        return productos.size();
    }

    // Verifica si aparece el mensaje de sin resultados (para TC03)
    public boolean sinResultadosVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(sinResultados));
            System.out.println("Mensaje de sin resultados visible");
            return true;
        } catch (Exception e) {
            // Si no aparece el mensaje, verificar que el conteo sea 0
            List<WebElement> productos = driver.findElements(tarjetasProducto);
            System.out.println("Sin mensaje, productos en pantalla: " + productos.size());
            return productos.isEmpty();
        }
    }

    public boolean primerProductoContiene(String texto) {
        WebElement primero = wait.until(ExpectedConditions.visibilityOfElementLocated(nombreProducto));
        String nombre = primero.getText();
        System.out.println("Primer producto: " + nombre);
        return nombre.toLowerCase().contains(texto.toLowerCase());
    }

    public void abrirPrimerProducto() {
        wait.until(ExpectedConditions.elementToBeClickable(nombreProducto)).click();
        System.out.println("Se abrio el primer producto");
    }

    // Navegar a categoria por URL directa (el nav de categorias no tiene data-test clickeable)
    public void irAHandTools() {
        driver.get("https://practicesoftwaretesting.com/category/hand-tools");
        System.out.println("Se navego a Hand Tools por URL");
    }

    public void irAContacto() {
        wait.until(ExpectedConditions.elementToBeClickable(navContacto)).click();
        System.out.println("Se navego a Contacto");
    }

    public void irASignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(navSignIn)).click();
        System.out.println("Se navego a Sign In");
    }

    public boolean ordenarVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ordenarPor)).isDisplayed();
    }
}
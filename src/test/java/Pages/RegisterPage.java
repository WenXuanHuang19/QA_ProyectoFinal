package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By campoNombre    = By.cssSelector("[data-test='first-name']");
    private By campoApellido  = By.cssSelector("[data-test='last-name']");
    private By campoFecha     = By.cssSelector("[data-test='dob']");
    private By campoCalle      = By.cssSelector("[data-test='street']");
    private By campoCiudad     = By.cssSelector("[data-test='city']");
    private By campoEstado     = By.cssSelector("[data-test='state']");
    private By campoCodigoPostal = By.cssSelector("[data-test='postal_code']");
    private By campoPais       = By.cssSelector("[data-test='country']");
    private By campoTelefono   = By.cssSelector("[data-test='phone']");
    private By campoEmail      = By.cssSelector("[data-test='email']");
    private By campoPassword   = By.cssSelector("[data-test='password']");
    private By botonRegistrar  = By.cssSelector("[data-test='register-submit']");
    private By mensajeError    = By.cssSelector(".alert, .invalid-feedback");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    private void escribir(By locator, String texto) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        campo.clear();
        campo.sendKeys(texto);
    }

    // Verificar que la pagina de registro es visible
    public boolean registroVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(campoNombre)).isDisplayed();
    }

    // Llenar el formulario completo de registro
    public void llenarFormulario(String nombre, String apellido, String fecha, String calle,
                                 String ciudad, String estado, String codigoPostal, String pais,
                                 String telefono, String email, String password) {
        escribir(campoNombre, nombre);
        escribir(campoApellido, apellido);
        escribir(campoFecha, fecha);
        escribir(campoCalle, calle);
        escribir(campoCiudad, ciudad);
        escribir(campoEstado, estado);
        escribir(campoCodigoPostal, codigoPostal);
        escribir(campoTelefono, telefono);
        escribir(campoEmail, email);
        escribir(campoPassword, password);
        System.out.println("Se lleno el formulario de registro");
    }

    // Click en boton registrar
    public void clickRegistrar() {
        wait.until(ExpectedConditions.elementToBeClickable(botonRegistrar)).click();
        System.out.println("Se hizo click en registrar");
    }

    // Verificar mensaje de error visible (validaciones)
    public boolean errorVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).isDisplayed();
    }
}
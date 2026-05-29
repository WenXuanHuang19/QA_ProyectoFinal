package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By campoNombre   = By.cssSelector("[data-test='first-name']");
    private By campoApellido = By.cssSelector("[data-test='last-name']");
    private By campoEmail    = By.cssSelector("[data-test='email']");
    private By campoAsunto   = By.cssSelector("[data-test='subject']");
    private By campoMensaje  = By.cssSelector("[data-test='message']");
    private By botonEnviar   = By.cssSelector("[data-test='contact-submit']");
    private By mensajeExito  = By.cssSelector("[data-test='contact-success'], .alert-success");
    private By mensajeError  = By.cssSelector(".alert-danger, .invalid-feedback");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Metodos

    private void escribir(By locator, String texto) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        campo.clear();
        campo.sendKeys(texto);
    }

    // Verificar que el formulario de contacto es visible
    public boolean contactoVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(campoNombre)).isDisplayed();
    }

    // Llenar el formulario de contacto
    public void llenarFormulario(String nombre, String apellido, String email, String asunto, String mensaje) {
        escribir(campoNombre, nombre);
        escribir(campoApellido, apellido);
        escribir(campoEmail, email);
        seleccionarAsunto(asunto);
        escribir(campoMensaje, mensaje);
        System.out.println("Se lleno el formulario de contacto");
    }

    // Seleccionar el asunto (es un select)
    public void seleccionarAsunto(String valorVisible) {
        WebElement select = wait.until(ExpectedConditions.visibilityOfElementLocated(campoAsunto));
        new org.openqa.selenium.support.ui.Select(select).selectByVisibleText(valorVisible);
    }

    // Enviar el formulario
    public void clickEnviar() {
        wait.until(ExpectedConditions.elementToBeClickable(botonEnviar)).click();
        System.out.println("Se envio el formulario de contacto");
    }

    // Verificar mensaje de exito
    public boolean exitoVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeExito)).isDisplayed();
    }

    // Verificar mensaje de error (validaciones)
    public boolean errorVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).isDisplayed();
    }
}